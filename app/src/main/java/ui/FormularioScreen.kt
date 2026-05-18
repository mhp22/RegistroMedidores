package com.example.registromedidores.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.registromedidores.viewmodel.MedicionViewModel

@Composable
fun FormularioScreen(
    navController: NavController,
    viewModel: MedicionViewModel
) {

    var valor by remember {
        mutableStateOf("")
    }

    var fecha by remember {
        mutableStateOf("")
    }

    var tipo by remember {
        mutableStateOf("Agua")
    }

    Column(

        modifier = Modifier
            .padding(20.dp)

    ) {

        OutlinedTextField(

            value = valor,

            onValueChange = {
                valor = it
            },

            label = {
                Text("Valor")
            }
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        OutlinedTextField(

            value = fecha,

            onValueChange = {
                fecha = it
            },

            label = {
                Text("Fecha")
            }
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        Text("Tipo")

        Row {

            RadioButton(

                selected =
                    tipo == "Agua",

                onClick = {
                    tipo = "Agua"
                }
            )

            Text("Agua")
        }

        Row {

            RadioButton(

                selected =
                    tipo == "Luz",

                onClick = {
                    tipo = "Luz"
                }
            )

            Text("Luz")
        }

        Row {

            RadioButton(

                selected =
                    tipo == "Gas",

                onClick = {
                    tipo = "Gas"
                }
            )

            Text("Gas")
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Button(

            onClick = {

                viewModel.guardar(
                    tipo,
                    valor,
                    fecha
                )

                navController.popBackStack()
            }

        ) {

            Text("Guardar")
        }
    }
}