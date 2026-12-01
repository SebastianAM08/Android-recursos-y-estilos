package com.example.android3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.android3.databinding.ActivityEj12Binding

class Ej12Activity : AppCompatActivity() {

    private lateinit var binding: ActivityEj12Binding
    private var operando1: Double? = null
    private var operador: String? = null
    private var nuevoNumero = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEj12Binding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Ej 12: Calculadora básica"

        val botonesDigitos = listOf(
            binding.btn0 to "0", binding.btn1 to "1", binding.btn2 to "2",
            binding.btn3 to "3", binding.btn4 to "4", binding.btn5 to "5",
            binding.btn6 to "6", binding.btn7 to "7", binding.btn8 to "8",
            binding.btn9 to "9"
        )
        botonesDigitos.forEach { (btn, digito) ->
            btn.setOnClickListener { agregarDigito(digito) }
        }

        binding.btnAdd.setOnClickListener { seleccionarOperador("+") }
        binding.btnSub.setOnClickListener { seleccionarOperador("-") }
        binding.btnMul.setOnClickListener { seleccionarOperador("*") }
        binding.btnDiv.setOnClickListener { seleccionarOperador("/") }
        binding.btnIgual.setOnClickListener { calcularResultado() }
        binding.btnClear.setOnClickListener {
            operando1 = null
            operador = null
            nuevoNumero = true
            binding.tvPantalla.text = "0"
        }
    }

    private fun agregarDigito(digito: String) {
        if (nuevoNumero || binding.tvPantalla.text == "0") {
            binding.tvPantalla.text = digito
            nuevoNumero = false
        } else {
            binding.tvPantalla.append(digito)
        }
    }

    private fun seleccionarOperador(op: String) {
        operando1 = binding.tvPantalla.text.toString().toDoubleOrNull()
        operador = op
        nuevoNumero = true
    }

    private fun calcularResultado() {
        val op1 = operando1 ?: return
        val op2 = binding.tvPantalla.text.toString().toDoubleOrNull() ?: return
        val resultado = when (operador) {
            "+" -> op1 + op2
            "-" -> op1 - op2
            "*" -> op1 * op2
            "/" -> if (op2 != 0.0) op1 / op2 else {
                binding.tvPantalla.text = "Error"
                nuevoNumero = true
                return
            }
            else -> return
        }
        binding.tvPantalla.text = if (resultado % 1.0 == 0.0) resultado.toLong().toString() else resultado.toString()
        operando1 = null
        operador = null
        nuevoNumero = true
    }
}
