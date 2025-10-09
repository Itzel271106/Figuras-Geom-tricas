package com.example.triangulo4b.Vistas


import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.triangulo4b.Contratos.ContratoTriangulo
import com.example.triangulo4b.Presentadores.TrianguloPresentador
import com.example.triangulo4b.R
import kotlin.math.sqrt
import android.content.Intent
class MainActivity : AppCompatActivity(), ContratoTriangulo.Vista
{
    //declara a txvRes
    private lateinit var txvRes: TextView;
    //declaramos al presentador que se ocupara en la vista
    private lateinit var  presentador: ContratoTriangulo.Presentador;

    fun setpresentador(presentador: ContratoTriangulo.Presentador)
    {
        this.presentador=presentador
    }
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //inicializamos los componentes a utilizar
        val txtl1=findViewById<EditText>(R.id.edt11)
        val txtl2=findViewById<EditText>( R.id.edt22)
        val txtl3=findViewById<EditText>( R.id.edt33)
        val btnarea=findViewById<Button>(R.id.btnArea)
        val btnperimentro=findViewById<Button>(R.id.btnPerimetro)
        val btntipo=findViewById<Button>(R.id.btnTipo)
        val txvRes=findViewById<TextView>( R.id.txvRes)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        btnRegresar.setOnClickListener {
            finish()
        }

        //incializamos el presentador
        presentador= TrianguloPresentador(vista=this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnperimentro.setOnClickListener{
            val l1=txtl1.text.toString().toFloat()
            val l2=txtl1.text.toString().toFloat()
            val l3=txtl1.text.toString().toFloat()
            val p= l1+l2+l3
            txvRes.text="El perimetro es: ${p}"
        }

        btnarea.setOnClickListener{
            val l1=txtl1.text.toString().toFloat()
            val l2=txtl1.text.toString().toFloat()
            val l3=txtl1.text.toString().toFloat()
            val s= (l1+l2+l3)/2;
            val a= sqrt(x = s * (s - l1) * (s - l2) * (s - l3));
            txvRes.text="El are es: ${a}"
        }

        btntipo.setOnClickListener{
            val l1=txtl1.text.toString().toFloat()
            val l2=txtl1.text.toString().toFloat()
            val l3=txtl1.text.toString().toFloat()
            var tipo ="";
            if(l1==l2 && l2!=l3 && l3!=l1)
                tipo = "El triangulo es Equilatero"
            else if(l1==l2 && l2!=l3 && l3!=l1)
                tipo = "El tipo es Escaleno"
            else
                tipo= "El triangulo es Isoceles"
            txvRes.text=tipo;

        }

        btnRegresar.setOnClickListener {
            val intent = Intent(this, MenuFiguras::class.java)
            startActivity(intent)
            finish()
        }


    }

    override fun showArea(area: Float) {
        txvRes.text="El area es: ${area}"
    }

    override fun showPerimetro(perimetro: Float) {
        txvRes.text="El perimetro es: ${perimetro}"
    }

    override fun showTipo(tipo: String) {
        txvRes.text="El tringulo es: ${tipo}"
    }

    override fun showError(msg: String) {
        txvRes.text=msg
    }


}