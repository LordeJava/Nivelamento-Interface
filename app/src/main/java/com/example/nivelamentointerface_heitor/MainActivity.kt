package com.example.nivelamentointerface_heitor

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    var cliente: Cliente? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()

        setContentView(R.layout.activity_main)

        cliente = Cliente()
        cliente!!.setNome("teste")
        cliente!!.setEmail("teste@gmail.com")
        cliente!!.incluir()
    }
}