terraform {
  required_providers {
    azurerm = {
      source  = "hashicorp/azurerm"
      version = "4.70.0"
    }
  }
}

provider "azurerm" {
  subscription_id = "874e92ec-5b5a-41ec-a527-3f07919d17da"
  features {}
}
