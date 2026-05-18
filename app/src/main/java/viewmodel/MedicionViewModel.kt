package com.example.registromedidores.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

data class MedicionItem(

    val tipo: String,
    val valor: String,
    val fecha: String
)

class MedicionViewModel : ViewModel() {

    private val _lista = MutableStateFlow(
        emptyList<MedicionItem>()
    )

    val listaMediciones =
        _lista.asStateFlow()

    fun guardar(
        tipo: String,
        valor: String,
        fecha: String
    ) {

        val nueva =
            MedicionItem(
                tipo,
                valor,
                fecha
            )

        _lista.value =
            _lista.value + nueva
    }
}