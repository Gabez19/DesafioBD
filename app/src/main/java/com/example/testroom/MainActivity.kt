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

        val nome = findViewById<EditText>(R.id.etDigiteNome)
        val salvar = findViewById<Button>(R.id.btnSalvar)
        val buscar = findViewById<Button>(R.id.btnBuscar)
        val atualizar = findViewById<Button>(R.id.btnAtualizar)
        val excluir = findViewById<Button>(R.id.btnExcluir)
        val resultado = findViewById<TextView>(R.id.tvResultado)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "database-name"
        ).build()

        val usuarioDao = db.usuarioDao() // representa o banco

        salvar.setOnClickListener {
            val texto = nome.text.toString() // pegar o que foi digitado (texto)
            lifecycleScope.launch { // coroutines
                usuarioDao.salvar(Usuario(texto = texto)) // salvar o usuário no banco de dados
                resultado.text = "Usuário salvo com sucesso!"
            }
        }

        buscar.setOnClickListener {
            lifecycleScope.launch {
                val usuario = usuarioDao.buscarUltimo()

                if (usuario != null) {
                    resultado.text = usuario.texto
                } else {
                    resultado.text = "Nenhum usuário encontrado!"
                }
             }
        }

        atualizar.setOnClickListener {
            val novoNome = nome.text.toString()

            lifecycleScope.launch {
                val usuario = usuarioDao.buscarUltimo()

                if (usuario != null) {
                    val usuarioAtualizado = Usuario(
                        id = usuario.id,
                        texto = novoNome
                    )
                    usuarioDao.atualizar(usuarioAtualizado)
                    resultado.text = "Usuário atualizado com sucesso!"
                }
            }
        }

        excluir.setOnClickListener {
            lifecycleScope.launch {
                val usuario = usuarioDao.buscarUltimo()

                if (usuario != null) {
                    usuarioDao.deletar(usuario)
                    resultado.text = "Usuário excluído com sucesso!"
                }
            }
        }
    }
}