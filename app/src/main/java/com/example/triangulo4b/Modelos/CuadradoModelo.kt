package com.example.triangulo4b.Modelos

import com.example.triangulo4b.Contratos.ContratoCuadrado

class CuadradoModelo: ContratoCuadrado.Modelo
{
    override fun area(lado: Float) = lado * lado
    override fun perimetro(lado: Float) = 4 * lado
}