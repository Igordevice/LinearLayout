package com.example.projeto2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var btnLogar = findViewById<Button>(R.id.buttonLogar)
        btnLogar.setOnClickListener {

            var email = findViewById<EditText>(R.id.editTextEmail).text.toString()
            var senha = findViewById<EditText>(R.id.editTextSenha).text.toString()
            if (email.equals("teste@gmail.com") && senha.equals(("123456"))){
                var intent = Intent(this,seguroActivity::class.java)
                startActivity(intent)
            }else{
                Toast.makeText(this, "Usuario ou senha invalida", Toast.LENGTH_LONG).show()
            }


        }
        var btnCadastroactivity = findViewById<Button>(R.id.buttonCadastrar)
        btnCadastroactivity.setOnClickListener {
            var intent = Intent(this,Cadastroactivity::class.java)
            startActivity(intent)
        }


        }

        }
