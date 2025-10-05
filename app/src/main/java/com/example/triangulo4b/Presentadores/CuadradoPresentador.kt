package com.example.triangulo4b.Presentadores

import com.example.triangulo4b.Contratos.ContratoCuadrado
import com.example.triangulo4b.Modelos.CuadradoModelo

class CuadradoPresentador(private val vista: ContratoCuadrado.Vista) : ContratoCuadrado.Presentador
{
    private val modelo = CuadradoModelo()

    override fun area(lado: Float) {
        if (lado > 0) vista.showArea(modelo.area(lado))
        else vista.showError("Lado inválido")
    }

    override fun perimetro(lado: Float) {
        if (lado > 0) vista.showPerimetro(modelo.perimetro(lado))
        else vista.showError("Lado inválido")
    }
}