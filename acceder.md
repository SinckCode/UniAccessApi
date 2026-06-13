 Exacto. El flujo queda así:

  # 1. Crear infra (genera hosts.ini automaticamente)
  cd terraform && terraform apply -auto-approve

  # 2. Copiar key a WSL (solo la primera vez)
  wsl -d Ubuntu-22.04 -- bash -c "cp
  /mnt/e/Universidad/SEMESTRE6/DESARROLLO_MOVIL_IOS/PARCIAL3/terraform/keys/uniaccess_key ~/.uniaccess_key && chmod 600
  ~/.uniaccess_key"

  # 3. Esperar ~2-3 min (cloud-init instala Docker)

  # 4. Desplegar
  wsl -d Ubuntu-22.04 -- bash -c "cd /mnt/e/Universidad/SEMESTRE6/DESARROLLO_MOVIL_IOS/PARCIAL3/ansible &&
  ansible-playbook deploy.yml -i inventory/hosts.ini"

  No tienes que editar nada manualmente. Terraform escribe la IP nueva en ansible/inventory/hosts.ini cada vez que haces
   apply.

  Y para destruir: terraform destroy -auto-approve y ya. Cuando vuelvas a hacer apply, genera IP nueva y actualiza el
  inventory solo.
