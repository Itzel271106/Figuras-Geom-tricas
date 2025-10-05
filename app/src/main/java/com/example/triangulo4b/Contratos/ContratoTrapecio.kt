package com.example.triangulo4b.Contratos

interface ContratoTrapecio
{
    interface Modelo {
        fun area(baseMayor: Float, baseMenor: Float, altura: Float): Float
        fun perimetro(l1: Float, l2: Float, baseMayor: Float, baseMenor: Float): Float
    }

    interface Vista {
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showError(msg: String)
    }

    interface Presentador {
        fun area(baseMayor: Float, baseMenor: Float, altura: Float)
        fun perimetro(l1: Float, l2: Float, baseMayor: Float, baseMenor: Float)
    }
}