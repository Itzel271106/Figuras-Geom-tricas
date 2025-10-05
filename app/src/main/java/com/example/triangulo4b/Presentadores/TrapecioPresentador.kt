package com.example.triangulo4b.Presentadores

import com.example.triangulo4b.Contratos.ContratoTrapecio
import com.example.triangulo4b.Modelos.TrapecioModelo

class TrapecioPresentador(private val vista: ContratoTrapecio.Vista) : ContratoTrapecio.Presentador
{
    private val modelo = TrapecioModelo()

    override fun area(baseMayor: Float, baseMenor: Float, altura: Float) {
        if (baseMayor > 0 && baseMenor > 0 && altura > 0) {
            vista.showArea(modelo.area(baseMayor, baseMenor, altura))
        } else vista.showError("Valores inválidos")
    }

    override fun perimetro(l1: Float, l2: Float, baseMayor: Float, baseMenor: Float) {
        if (l1 > 0 && l2 > 0 && baseMayor > 0 && baseMenor > 0) {
            vista.showPerimetro(modelo.perimetro(l1, l2, baseMayor, baseMenor))
        } else vista.showError("Valores inválidos")
    }
}