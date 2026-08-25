package com.ifpr.wearostemplate.presentation.baseclasses

data class Corrida(
    //adicione aqui os atributos da classe
    val distanciaKm: Double = 0.0,
    val tempoSegundos: Long = 0,
    val ritmoMedio: String = "",
    val dataHora: String ="",
    var id: String = "",
    var velocidadeMedia: Double = 0.0,
    var calorias: Double = 0.0,
    var data: Long = 0L
)