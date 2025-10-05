package com.example.triangulo4b.Presentadores

import com.example.triangulo4b.Contratos.ContratoRectangulo
import com.example.triangulo4b.Modelos.RectanguloModelo

class RectanguloPresentador(private val vista: ContratoRectangulo.Vista): ContratoRectangulo.Presentador
{
    private val modelo: ContratoRectangulo.Modelo = RectanguloModelo()

    override fun area(base: Float, altura: Float) {
        if (base > 0 && altura > 0) {
            val a = modelo.area(base, altura)
            vista.showArea(a)
        } else {
            vista.showError("Valores inválidos")
        }
    }

    override fun perimetro(base: Float, altura: Float) {
        if (base > 0 && altura > 0) {
            val p = modelo.perimetro(base, altura)
            vista.showPerimetro(p)
        } else {
            vista.showError("Valores inválidos")
        }
    }
}