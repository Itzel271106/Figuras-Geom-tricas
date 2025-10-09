package com.example.triangulo4b.Vistas
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.triangulo4b.R
import com.example.triangulo4b.Contratos.ContratoCuadrado
import com.example.triangulo4b.Presentadores.CuadradoPresentador

class CuadradoActivity : AppCompatActivity(), ContratoCuadrado.Vista {

    private lateinit var presentador: ContratoCuadrado.Presentador
    private lateinit var txvRes: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cuadrado)

        val txtLado = findViewById<EditText>(R.id.edtLado)
        val btnArea = findViewById<Button>(R.id.btnArea)
        val btnPerimetro = findViewById<Button>(R.id.btnPerimetro)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        btnRegresar.setOnClickListener {
            finish()
        }
        txvRes = findViewById(R.id.txvRes)

        presentador = CuadradoPresentador(this)

        btnArea.setOnClickListener {
            val lado = txtLado.text.toString().toFloatOrNull()
            if (lado != null) presentador.area(lado)
            else showError("Ingresa un número válido")
        }

        btnPerimetro.setOnClickListener {
            val lado = txtLado.text.toString().toFloatOrNull()
            if (lado != null) presentador.perimetro(lado)
            else showError("Ingresa un número válido")
        }
    }

    override fun showArea(area: Float) { txvRes.text = "Área: $area" }
    override fun showPerimetro(perimetro: Float) { txvRes.text = "Perímetro: $perimetro" }
    override fun showError(msg: String) { txvRes.text = msg }
}