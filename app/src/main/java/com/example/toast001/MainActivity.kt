package com.example.toast001

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // 1. Declaramos las variables para todos los componentes interactivos.
    private lateinit var usernameInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var loginBtn: Button
    // --- NUEVO: Se declaran las variables para los botones de redes sociales (que son ImageView) ---
    private lateinit var facebookBtn: ImageView
    private lateinit var linkedinBtn: ImageView
    private lateinit var googleBtn: ImageView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // 2. Enlazamos las variables con los componentes del XML usando sus IDs.
        usernameInput = findViewById(R.id.username_input)
        passwordInput = findViewById(R.id.password_input)
        loginBtn = findViewById(R.id.login_btn)
        // --- CORREGIDO: Se enlazan las variables de los ImageView con los nuevos IDs ---
        facebookBtn = findViewById(R.id.facebook_btn)
        linkedinBtn = findViewById(R.id.linkedin_btn)
        googleBtn = findViewById(R.id.google_btn)


        // 3. Configuramos el listener para el botón de Login.
        loginBtn.setOnClickListener {
            val username = usernameInput.text.toString()
            val password = passwordInput.text.toString()

            if (username.isNotEmpty() && password.isNotEmpty()) {
                val mensaje = "¡Login exitoso! Bienvenido, $username."
                Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        // --- NUEVO: Se configuran los listeners para cada ícono de red social ---

        // Listener para el ícono de Facebook
        facebookBtn.setOnClickListener {
            Toast.makeText(this, "Ingresando con Facebook...", Toast.LENGTH_SHORT).show()
        }

        // Listener para el ícono de LinkedIn
        linkedinBtn.setOnClickListener {
            Toast.makeText(this, "Ingresando con LinkedIn...", Toast.LENGTH_SHORT).show()
        }

        // Listener para el ícono de Google
        googleBtn.setOnClickListener {
            Toast.makeText(this, "Ingresando con Google...", Toast.LENGTH_SHORT).show()
        }


        // Código del template para manejar los bordes de la pantalla.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
// Este es un comentario de prueba

