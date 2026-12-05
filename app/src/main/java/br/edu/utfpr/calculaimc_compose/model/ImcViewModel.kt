package br.edu.utfpr.calculaimc_compose.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ImcViewModel: ViewModel() {
    var peso by mutableStateOf("")
        private set
    var altura by mutableStateOf("")
        private set
    var resultado by mutableStateOf("0")
        private set

    fun calcularImc() {
        val pesoValue = peso.toDoubleOrNull()
        val alturaValue = altura.toDoubleOrNull()

        if ( pesoValue != null && alturaValue != null) {
            val imc = pesoValue / (alturaValue * alturaValue)
            resultado = "%.2f".format(imc)
        }
    }

    fun limparTela() {
        peso = ""
        altura = ""
        resultado = "0.0"
    }

    fun onPesoChange(novoPeso: String ) {
        peso = novoPeso
    }

    fun onAlturaChange(novaAltura: String ) {
        altura = novaAltura
    }




}