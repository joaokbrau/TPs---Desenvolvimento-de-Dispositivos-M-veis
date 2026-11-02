package br.unisanta.projeto

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.firebase.ui.auth.AuthUI
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

/**
 * Tela principal (acessada após o login).
 * Possui o botão "Sair" que faz logout e retorna para a tela de login.
 */
class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val txtBemVindo = findViewById<TextView>(R.id.txtBemVindo)
        val btnSair = findViewById<Button>(R.id.btnSair)

        val usuario = Firebase.auth.currentUser
        if (usuario == null) {
            voltarParaLogin()
            return
        }

        val nome = usuario.displayName?.takeIf { it.isNotBlank() } ?: usuario.email ?: "usuário"
        txtBemVindo.text = "Bem-vindo(a),\n$nome"

        btnSair.setOnClickListener {
            AuthUI.getInstance()
                .signOut(this)
                .addOnCompleteListener { voltarParaLogin() }
        }
    }

    private fun voltarParaLogin() {
        val intent = Intent(this, LoginActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        finish()
    }
}
