package com.example.triangulo4b.Vistas
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.triangulo4b.R
import com.example.triangulo4b.Contratos.ContratoRectangulo
import com.example.triangulo4b.Presentadores.RectanguloPresentador

class MainActivityRectangulo: AppCompatActivity(), ContratoRectangulo.Vista
{
    private lateinit var presentador: ContratoRectangulo.Presentador
    private lateinit var txvRes: TextView

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rectangulo)

        val txtBase = findViewById<EditText>(R.id.edtBase)
        val txtAltura = findViewById<EditText>(R.id.edtAltura)
        val btnArea = findViewById<Button>(R.id.btnArea)
        val btnPerimetro = findViewById<Button>(R.id.btnPerimetro)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        btnRegresar.setOnClickListener {
            finish()
        }
        txvRes = findViewById(R.id.txvRes)


        presentador = RectanguloPresentador(this)

        btnArea.setOnClickListener {
            val base = txtBase.text.toString().toFloatOrNull()
            val altura = txtAltura.text.toString().toFloatOrNull()
            if (base != null && altura != null)
                presentador.area(base, altura)
            else
                showError("Ingresa valores válidos")
        }

        btnPerimetro.setOnClickListener {
            val base = txtBase.text.toString().toFloatOrNull()
            val altura = txtAltura.text.toString().toFloatOrNull()
            if (base != null && altura != null)
                presentador.perimetro(base, altura)
            else
                showError("Ingresa valores válidos")
        }
    }

    override fun showArea(area: Float) {
        txvRes.text = "Área: $area"
    }

    override fun showPerimetro(perimetro: Float) {
        txvRes.text = "Perímetro: $perimetro"
    }

    override fun showError(msg: String) {
        txvRes.text = msg
    }
}