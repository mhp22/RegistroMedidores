package com.example.registromedidores.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.LocalGasStation
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.registromedidores.viewmodel.MedicionViewModel

@Composable
fun ListaScreen(
    navController: NavController,
    viewModel: MedicionViewModel
) {

    val lista =
        viewModel.listaMediciones.collectAsState()

    Scaffold(

        floatingActionButton = {

            FloatingActionButton(

                onClick = {
                    navController.navigate(
                        "formulario"
                    )
                }

            ) {

                Icon(
                    Icons.Default.Add,
                    contentDescription = null
                )
            }
        }

    ) { padding ->

        LazyColumn(

            modifier = Modifier
                .padding(padding)
                .padding(10.dp)

        ) {

            items(lista.value) { item ->

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(5.dp)

                ) {

                    Row(

                        modifier =
                            Modifier.padding(10.dp)

                    ) {

                        when(item.tipo) {

                            "Agua" -> {

                                Icon(
                                    Icons.Default.WaterDrop,
                                    contentDescription = null
                                )
                            }

                            "Luz" -> {

                                Icon(
                                    Icons.Default.Bolt,
                                    contentDescription = null
                                )
                            }

                            "Gas" -> {

                                Icon(
                                    Icons.Default.LocalGasStation,
                                    contentDescription = null
                                )
                            }
                        }

                        Spacer(
                            modifier =
                                Modifier.width(10.dp)
                        )

                        Column {

                            Text(item.tipo)

                            Text(item.valor)

                            Text(item.fecha)
                        }
                    }
                }
            }
        }
    }
}