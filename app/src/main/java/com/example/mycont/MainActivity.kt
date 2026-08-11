package com.example.mycont

import android.app.AlertDialog
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var textViewContador: TextView
    private lateinit var btnAumentar: Button
    private lateinit var btnDiminuir: Button
    private lateinit var btnResetar: Button

    private var contador = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        textViewContador = findViewById(R.id.textViewContador)
        btnAumentar = findViewById(R.id.btnAumentar)
        btnDiminuir = findViewById(R.id.btnDiminuir)
        btnResetar = findViewById(R.id.btnResetar)

        atualizarUI()

        btnAumentar.setOnClickListener {
            contador++
            atualizarUI()

            // Desafio 2: aviso simples ao atingir múltiplos de 5
            if (contador % 5 == 0) {
                Toast.makeText(this, "Você chegou a $contador!", Toast.LENGTH_SHORT).show()
            }
        }

        btnDiminuir.setOnClickListener {
            if (contador > 0) {
                contador--
                atualizarUI()
            }
        }

        btnResetar.setOnClickListener {
            mostrarDialogoConfirmacao()
        }
    }

    // Desafio 1: confirmação antes de zerar
    private fun mostrarDialogoConfirmacao() {
        AlertDialog.Builder(this)
            .setTitle("Confirmar reset")
            .setMessage("Tem certeza que deseja zerar o contador?")
            .setPositiveButton("Sim") { dialog, _ ->
                contador = 0
                atualizarUI()
                dialog.dismiss()
            }
            .setNegativeButton("Cancelar") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    // Atualiza texto, cor e habilita/desabilita o botão Diminuir
    private fun atualizarUI() {
        textViewContador.text = contador.toString()
        btnDiminuir.isEnabled = contador > 0

        // Desafio 2: cor muda conforme o valor
        textViewContador.setTextColor(
            if (contador == 0) Color.RED else Color.parseColor("#2E7D32") // verde escuro
        )
    }
}