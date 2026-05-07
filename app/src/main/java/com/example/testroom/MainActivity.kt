package com.example.testroom

import Data.AppDatabase
import Data.Usuario
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Referências da UI
        val etId = findViewById<EditText>(R.id.etDigiteId)
        val etNome = findViewById<EditText>(R.id.etDigiteNome)
        val btnSalvar = findViewById<Button>(R.id.btnSalvar)
        val btnBuscar = findViewById<Button>(R.id.btnBuscar)
        val btnAtualizar = findViewById<Button>(R.id.btnAtualizar)
        val btnExcluir = findViewById<Button>(R.id.btnExcluir)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        // 2. Instância única do banco Room
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "database-name"
        ).build()

        val usuarioDao = db.usuarioDao()

        btnSalvar.setOnClickListener {
            val texto = etNome.text.toString()
            lifecycleScope.launch {
                usuarioDao.salvar(Usuario(texto = texto))
                tvResultado.text = "Usuário salvo com sucesso!"
                etNome.text.clear() // Limpa o campo após salvar
            }
        }

        btnBuscar.setOnClickListener {
            val idDigitado = etId.text.toString().toIntOrNull()
            if (idDigitado != null) {
                lifecycleScope.launch {
                    val usuario = usuarioDao.buscarPorId(idDigitado)
                    if (usuario != null) {
                        tvResultado.text = "ID: ${usuario.id}, Nome: ${usuario.texto}"
                        etNome.setText(usuario.texto)
                    } else {
                        tvResultado.text = "Nenhum usuário encontrado!"
                    }
                }
            }
        }

        btnAtualizar.setOnClickListener {
            val idDigitado = etId.text.toString().toIntOrNull()
            val novoNome = etNome.text.toString()

            if (idDigitado != null) {
                lifecycleScope.launch {
                    // O Room usa o ID para saber QUAL linha do SQLite deve ser alterada
                    val usuarioEditado = Usuario(id = idDigitado, texto = novoNome)
                    usuarioDao.atualizar(usuarioEditado)
                    tvResultado.text = "ID $idDigitado atualizado!"
                }
            }
        }

        btnExcluir.setOnClickListener {
            val idDigitado = etId.text.toString().toIntOrNull()
            if (idDigitado != null) {
                lifecycleScope.launch {
                    // Criamos um objeto com o ID alvo para o SQLite deletar
                    val usuarioParaRemover = Usuario(id = idDigitado, texto = "")
                    usuarioDao.deletar(usuarioParaRemover)
                    tvResultado.text = "ID $idDigitado excluído!"
                    etId.text.clear()
                    etNome.text.clear()
                }
            }
        }
    }
}