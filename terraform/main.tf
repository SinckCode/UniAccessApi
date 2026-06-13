resource "azurerm_resource_group" "uniaccess_rg" {
  name     = "612-uniaccess-rg-${var.ENVIRONMENT}"
  location = var.LOCATION
}
