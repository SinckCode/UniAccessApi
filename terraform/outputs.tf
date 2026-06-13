output "ip" {
  value = azurerm_linux_virtual_machine.uniaccess_vm.public_ip_address
}

resource "local_file" "ansible_inventory" {
  content  = <<-EOF
    [servers]
    dev ansible_host=${azurerm_linux_virtual_machine.uniaccess_vm.public_ip_address} ansible_user=adminuser ansible_ssh_private_key_file=~/.uniaccess_key
    EOF
  filename = "../ansible/inventory/hosts.ini"
}
