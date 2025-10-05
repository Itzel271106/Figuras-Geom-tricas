package com.example.triangulo4b.Contratos

interface ContratoCuadrado
{
    interface Modelo {
        fun area(lado: Float): Float
        fun perimetro(lado: Float): Float
    }

    interface Vista {
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showError(msg: String)
    }

    interface Presentador {
        fun area(lado: Float)
        fun perimetro(lado: Float)
    }
}