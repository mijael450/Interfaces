package com.example.interfaces

import android.content.ClipData
import android.content.ClipboardManager
import android.os.Build
import android.os.Bundle
import android.view.ContextMenu
import android.view.MenuItem
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FirstActivity : AppCompatActivity() {
    private val correo by lazy { intent.getStringExtra(EXTRA_EMAIL).orEmpty() }
    private val telefono by lazy { intent.getStringExtra(EXTRA_PHONE).orEmpty() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_first)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        findViewById<TextView>(R.id.txt_mensaje).text =
            correo.ifBlank { getString(R.string.missing_value) }
        findViewById<TextView>(R.id.txt_telefono).text =
            telefono.ifBlank { getString(R.string.missing_value) }

        registerForContextMenu(findViewById(R.id.contact_card))
        findViewById<View>(R.id.btn_back).setOnClickListener { finish() }
    }

    override fun onCreateContextMenu(menu: ContextMenu, view: View, info: ContextMenu.ContextMenuInfo?) {
        super.onCreateContextMenu(menu, view, info)
        if (view.id != R.id.contact_card) return

        menu.setHeaderTitle(R.string.contact_actions)
        menuInflater.inflate(R.menu.menu_contacto, menu)
        menu.findItem(R.id.action_copy_email).isEnabled = correo.isNotBlank()
        menu.findItem(R.id.action_copy_phone).isEnabled = telefono.isNotBlank()
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        val (label, value) = when (item.itemId) {
            R.id.action_copy_email -> R.string.label_email to correo
            R.id.action_copy_phone -> R.string.label_phone to telefono
            else -> return super.onContextItemSelected(item)
        }

        if (value.isNotBlank()) {
            val clipboard = getSystemService(ClipboardManager::class.java)
            clipboard.setPrimaryClip(ClipData.newPlainText(getString(label), value))
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
                Toast.makeText(this, R.string.copied, Toast.LENGTH_SHORT).show()
            }
        }
        return true
    }

    companion object {
        const val EXTRA_EMAIL = "clave"
        const val EXTRA_PHONE = "telefono"
    }
}
