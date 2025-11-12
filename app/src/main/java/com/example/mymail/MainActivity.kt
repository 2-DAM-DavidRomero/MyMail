package com.example.mymail

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val drawerLayout: DrawerLayout = findViewById(R.id.main)
        val navView: NavigationView = findViewById(R.id.nav_view)
        val header = navView.getHeaderView(0)
        val botonMenu: ImageView = findViewById(R.id.AbrirMenu)
        val texto: TextView = findViewById(R.id.TituloToolBar)
        val textSec : TextView = findViewById(R.id.TextoSec)
        val spiner : Spinner =  header.findViewById(R.id.spinerCorreo)

        // Lista de opciones
        val opciones = listOf("carladom@gmail.com", "alu123@ieselcaminas.org", "correocarla@gmail.es")

        // Crear adapter
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, opciones)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        // Asignar adapter al spinner
        spiner.adapter = adapter


        //Poner pantalla default
        texto.text = "Inbox"
        textSec.text = "Inbox"

        botonMenu.setOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START) // abre el menú lateral
        }

        navView.setNavigationItemSelectedListener { item ->
            item.isChecked = true

            drawerLayout.closeDrawer(GravityCompat.START)

            when (item.itemId) {
                R.id.Inbox -> {
                    texto.text = "Inbox"
                    textSec.text = "Inbox"
                }
                R.id.OutBox -> {
                    texto.text = "OutBox"
                    textSec.text = "OutBox"
                }
                R.id.Trash -> {
                    texto.text = "Trash"
                    textSec.text = "Trash"
                }
                R.id.Spam -> {
                    texto.text = "Spam"
                    textSec.text = "Spam"
                }
            }
            true  // importante, indica que el click fue manejado
        }
    }

}