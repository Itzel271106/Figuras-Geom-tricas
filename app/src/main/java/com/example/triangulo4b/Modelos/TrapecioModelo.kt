package com.example.triangulo4b.Modelos

import com.example.triangulo4b.Contratos.ContratoTrapecio

class TrapecioModelo: ContratoTrapecio.Modelo
{
    override fun area(baseMayor: Float, baseMenor: Float, altura: Float): Float {
        return ((baseMayor + baseMenor) * altura) / 2
    }

    override fun perimetro(l1: Float, l2: Float, baseMayor: Float, baseMenor: Float): Float {
        return l1 + l2 + baseMayor + baseMenor
    }
}