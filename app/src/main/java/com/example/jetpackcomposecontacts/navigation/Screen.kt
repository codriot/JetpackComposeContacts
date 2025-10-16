package com.example.jetpackcomposecontacts.navigation

sealed class Screen(val route: String) {
    object ContactsList : Screen("contacts_list")
    object AddContact : Screen("add_contact")
    object EditContact : Screen("edit_contact/{contactId}") {
        fun createRoute(contactId: Long) = "edit_contact/$contactId"
    }
    object ContactProfile : Screen("contact_profile/{contactId}") {
        fun createRoute(contactId: Long) = "contact_profile/$contactId"
    }
}
