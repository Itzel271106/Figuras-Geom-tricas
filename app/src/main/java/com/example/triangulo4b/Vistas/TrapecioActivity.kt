package com.example.triangulo4b.Vistas

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.triangulo4b.R
import com.example.triangulo4b.Contratos.ContratoTrapecio
import com.example.triangulo4b.Presentadores.TrapecioPresentador

class TrapecioActivity:AppCompatActivity(), ContratoTrapecio.Vista
{
    private lateinit var presentador: ContratoTrapecio.Presentador
    private lateinit var txvRes: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_trapecio)

        val txtBaseMayor = findViewById<EditText>(R.id.edtBaseMayor)
        val txtBaseMenor = findViewById<EditText>(R.id.edtBaseMenor)
        val txtAltura = findViewById<EditText>(R.id.edtAltura)
        val txtLado1 = findViewById<EditText>(R.id.edtLado1)
        val txtLado2 = findViewById<EditText>(R.id.edtLado2)
        val btnArea = findViewById<Button>(R.id.btnArea)
        val btnPerimetro = findViewById<Button>(R.id.btnPerimetro)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        btnRegresar.setOnClickListener {
            finish()
        }
        txvRes = findViewById(R.id.txvRes)

        presentador = TrapecioPresentador(this)

        btnArea.setOnClickListener {
            val a = txtBaseMayor.text.toString().toFloatOrNull()
            val b = txtBaseMenor.text.toString().toFloatOrNull()
            val h = txtAltura.text.toString().toFloatOrNull()
            if (a != null && b != null && h != null)
                presentador.area(a, b, h)
            else showError("Datos inválidos")
        }

        btnPerimetro.setOnClickListener {
            val l1 = txtLado1.text.toString().toFloatOrNull()
            val l2 = txtLado2.text.toString().toFloatOrNull()
            val a = txtBaseMayor.text.toString().toFloatOrNull()
            val b = txtBaseMenor.text.toString().toFloatOrNull()
            if (l1 != null && l2 != null && a != null && b != null)
                presentador.perimetro(l1, l2, a, b)
            else showError("Datos inválidos")
        }
    }

    override fun showArea(area: Float) { txvRes.text = "Área: $area" }
    override fun showPerimetro(perimetro: Float) { txvRes.text = "Perímetro: $perimetro" }
    override fun showError(msg: String) { txvRes.text = msg }
}