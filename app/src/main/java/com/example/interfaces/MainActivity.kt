package com.example.interfaces

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        val correo = findViewById<EditText>(R.id.txt_email)
        val telefono = findViewById<EditText>(R.id.txt_phone)
        val clave = findViewById<EditText>(R.id.txt_pass)

        findViewById<Button>(R.id.btn_form_menu).setOnClickListener { anchor ->
            PopupMenu(this, anchor).apply {
                inflate(R.menu.menu_formulario)
                setOnMenuItemClickListener { item ->
                    when (item.itemId) {
                        R.id.action_demo -> {
                            correo.setText(R.string.demo_email)
                            telefono.setText(R.string.demo_phone)
                            clave.text.clear()
                            true
                        }
                        R.id.action_clear -> {
                            correo.text.clear()
                            telefono.text.clear()
                            clave.text.clear()
                            true
                        }
                        else -> false
                    }
                }
                show()
            }
        }

        findViewById<Button>(R.id.btn_login).setOnClickListener {
            startActivity(Intent(this, FirstActivity::class.java).apply {
                putExtra(FirstActivity.EXTRA_EMAIL, correo.text.toString().trim())
                putExtra(FirstActivity.EXTRA_PHONE, telefono.text.toString().trim())
            })
        }
    }
}
