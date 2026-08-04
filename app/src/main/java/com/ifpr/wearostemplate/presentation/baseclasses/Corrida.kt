package com.ifpr.wearostemplate.presentation.baseclasses

data class Corrida(
    //adicione aqui os atributos da classe
    val distanciaKm: Double = 0.0,
    val tempoSegundos: Long = 0,
    val ritmoMedio: String = "",
    val dataHora: String =""
)