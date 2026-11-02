package br.unisanta.projeto

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.appcompat.app.AppCompatActivity
import com.firebase.ui.auth.AuthUI
import com.firebase.ui.auth.FirebaseAuthUIActivityResultContract
import com.firebase.ui.auth.data.model.FirebaseAuthUIAuthenticationResult
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

/**
 * Tela de Login baseada no FirebaseUI.
 * O fluxo "Sign in with email" já inclui a opção de CADASTRAR novos usuários:
 * se o e-mail informado não existir, o FirebaseUI abre a tela de criação de conta.
 */
class LoginActivity : AppCompatActivity() {

    private val signInLauncher: ActivityResultLauncher<Intent> =
        registerForActivityResult(FirebaseAuthUIActivityResultContract()) { result ->
            onSignInResult(result)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Se já estiver logado, vai direto para a tela principal
        if (Firebase.auth.currentUser != null) {
            irParaHome()
            return
        }
        iniciarLogin()
    }

    private fun iniciarLogin() {
        val providers = arrayListOf(
            AuthUI.IdpConfig.EmailBuilder().build(),   // e-mail/senha + cadastro
            AuthUI.IdpConfig.GoogleBuilder().build()   // requer SHA-1 cadastrado no Firebase
            // AuthUI.IdpConfig.PhoneBuilder().build(),
            // AuthUI.IdpConfig.FacebookBuilder().build(),
            // AuthUI.IdpConfig.TwitterBuilder().build(),
        )

        val signInIntent = AuthUI.getInstance()
            .createSignInIntentBuilder()
            .setAvailableProviders(providers)
            .setIsSmartLockEnabled(false)
            .build()

        signInLauncher.launch(signInIntent)
    }

    private fun onSignInResult(result: FirebaseAuthUIAuthenticationResult) {
        if (result.resultCode == RESULT_OK) {
            Log.d("LOGIN", "signIn:success")
            irParaHome()
        } else {
            val erro = result.idpResponse?.error
            Log.w("LOGIN", "signIn:failure", erro)
            if (result.idpResponse == null) {
                // Usuário apertou "voltar": fecha o app
                finish()
            } else {
                Toast.makeText(this, "Falha na autenticação.", Toast.LENGTH_SHORT).show()
                iniciarLogin()
            }
        }
    }

    private fun irParaHome() {
        startActivity(Intent(this, HomeActivity::class.java))
        finish()
    }
}
