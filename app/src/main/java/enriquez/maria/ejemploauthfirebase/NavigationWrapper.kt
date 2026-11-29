package enriquez.maria.ejemploauthfirebase

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import enriquez.maria.ejemploauthfirebase.presentation.home.HomeScreen
import enriquez.maria.ejemploauthfirebase.presentation.initial.InitialScreen
import enriquez.maria.ejemploauthfirebase.presentation.login.LoginScreen
import enriquez.maria.ejemploauthfirebase.presentation.signup.SignUpScreen

@Composable
fun NavigationWrapper(
    navHostController: NavHostController,
    auth: FirebaseAuth
) {
    NavHost(navHostController, startDestination = "home") {
        composable("initial") {
            InitialScreen(
                navigateToLogin = {navHostController.navigate("logIn")},
                navigateToSignUp = {navHostController.navigate("signUp")}
            )
        }
        composable("logIn") {
            LoginScreen(auth) { navHostController.navigate("home") }
        }
        composable("signUp") {
            SignUpScreen(auth)
        }
        composable("home") {
            HomeScreen()
        }
    }
}