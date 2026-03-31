package com.abapp.futurecode

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.abapp.futurecode.viewmodel.UserViewModel
import com.abapp.futurecode.ui.screens.SplashScreen
import com.abapp.futurecode.ui.screens.UserListScreen
import com.abapp.futurecode.ui.theme.FutureCodeTheme
import dagger.hilt.android.AndroidEntryPoint




// app starts
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FutureCodeTheme {
                AppRoot()
            }
        }
    }
}




object Routes {
    const val SPLASH = "splash"
    const val USERS = "users"
}




@Composable
private fun AppRoot() {


    //nav controller
    val navController = rememberNavController()


    //view model
    val userViewModel: UserViewModel = hiltViewModel()


    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {


        //Splash
        composable(Routes.SPLASH) {
            SplashScreen(
                time = 1200,
                onTimeout = {
                    navController.navigate(Routes.USERS) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }


        //user list
        composable(Routes.USERS) {
            UserListScreen(
                viewModel = userViewModel,
            )
        }

    }

}