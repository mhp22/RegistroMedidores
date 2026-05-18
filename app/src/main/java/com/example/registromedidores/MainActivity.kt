package com.example.registromedidores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.registromedidores.ui.FormularioScreen
import com.example.registromedidores.ui.ListaScreen
import com.example.registromedidores.viewmodel.MedicionViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        setContent {

            val navController =
                rememberNavController()

            val viewModel:
                    MedicionViewModel =
                viewModel()

            NavHost(

                navController = navController,

                startDestination = "lista"

            ) {

                composable("lista") {

                    ListaScreen(
                        navController,
                        viewModel
                    )
                }

                composable("formulario") {

                    FormularioScreen(
                        navController,
                        viewModel
                    )
                }
            }
        }
    }
}