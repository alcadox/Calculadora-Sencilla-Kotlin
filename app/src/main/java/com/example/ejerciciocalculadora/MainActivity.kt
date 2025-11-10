package com.example.ejerciciocalculadora

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ejerciciocalculadora.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val botones = listOf(
            binding.btn0, binding.btn1, binding.btn2,
            binding.btn3, binding.btn4, binding.btn5,
            binding.btn6, binding.btn7, binding.btn8,
            binding.btn9, binding.btnDividir, binding.btnMultiplicar,
            binding.btnSumar, binding.btnRestar, binding.btnTotal
        )

        for (boton in botones){
            boton.setOnClickListener {
                val textoBoton = boton.text.toString()
                val textoActual = StringBuilder(binding.textViewResultado.text.toString())

                // Si ya hay un operador y se pulsa otro número u operador, bloquear
                if (textoActual.comprobarNumeros() && textoBoton in listOf("+","-","*","/")) return@setOnClickListener

                // Limpiar el 0 inicial
                if (textoActual.toString() == "0") textoActual.clear()

                when (textoBoton) {
                    in "0".."9", "+", "-", "*", "/" -> {
                        textoActual.append(textoBoton)
                        binding.textViewResultado.text = textoActual
                    }
                    "=" -> binding.textViewResultado.text = textoActual.realizarCalculo()
                }
            }

        }

        binding.textViewResultado.setOnClickListener {
            binding.textViewResultado.text = "0"
        }

    }

    fun StringBuilder.comprobarNumeros(): Boolean{

        val chars = charArrayOf('+', '-', '*', '/')
        val partes = this.toString().split(*chars) // El * antes de chars “desempaqueta” el array para pasarlo como múltiples argumentos a split().

        return partes.size > 1
    }

    fun StringBuilder.realizarCalculo(): String {
        val chars = charArrayOf('+', '-', '*', '/')
        val partes = this.toString().split(*chars)

        return when {
            this.contains("+") -> (partes[0].toInt() + partes[1].toInt()).toString()
            this.contains("*") -> (partes[0].toInt() * partes[1].toInt()).toString()
            this.contains("-") -> (partes[0].toInt() - partes[1].toInt()).toString()
            this.contains("/") -> {
                if (partes[1] == "0") "No se puede dividir entre 0."
                else (partes[0].toInt() / partes[1].toInt()).toString()
            }
            else -> this.toString()
        }
    }

}