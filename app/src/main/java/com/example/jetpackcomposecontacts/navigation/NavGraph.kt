package com.example.jetpackcomposecontacts.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.jetpackcomposecontacts.ui.screens.AddEditContactScreen
import com.example.jetpackcomposecontacts.ui.screens.ContactListScreen
import com.example.jetpackcomposecontacts.ui.screens.ProfileScreen
import com.example.jetpackcomposecontacts.viewmodel.ContactViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: ContactViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.ContactsList.route
    ) {
        composable(Screen.ContactsList.route) {
            ContactListScreen(
                viewModel = viewModel,
                onAddContact = {
                    navController.navigate(Screen.AddContact.route)
                },
                onContactClick = { contactId ->
                    navController.navigate(Screen.ContactProfile.createRoute(contactId))
                },
                onEditContact = { contactId ->
                    navController.navigate(Screen.EditContact.createRoute(contactId))
                }
            )
        }
        
        composable(Screen.AddContact.route) {
            AddEditContactScreen(
                viewModel = viewModel,
                contactId = null,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(
            route = Screen.EditContact.route,
            arguments = listOf(
                navArgument("contactId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getLong("contactId") ?: return@composable
            AddEditContactScreen(
                viewModel = viewModel,
                contactId = contactId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(
            route = Screen.ContactProfile.route,
            arguments = listOf(
                navArgument("contactId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getLong("contactId") ?: return@composable
            ProfileScreen(
                viewModel = viewModel,
                contactId = contactId,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onEditContact = {
                    navController.navigate(Screen.EditContact.createRoute(contactId))
                },
                onDeleteContact = {
                    navController.popBackStack()
                }
            )
        }
    }
}
