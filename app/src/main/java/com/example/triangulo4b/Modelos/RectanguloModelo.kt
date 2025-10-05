package com.example.triangulo4b.Modelos

import com.example.triangulo4b.Contratos.ContratoRectangulo

class RectanguloModelo: ContratoRectangulo.Modelo
{
    override fun area(base: Float, altura: Float): Float {
        return base * altura
    }

    override fun perimetro(base: Float, altura: Float): Float {
        return 2 * (base + altura)
    }
}