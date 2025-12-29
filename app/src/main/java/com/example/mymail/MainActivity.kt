package com.example.mymail

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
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
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        val drawerLayout: DrawerLayout = findViewById(R.id.main)
        val navView: NavigationView = findViewById(R.id.nav_view)
        val header = navView.getHeaderView(0)
        val botonMenu: ImageView = findViewById(R.id.AbrirMenu)
        val spiner : Spinner =  header.findViewById(R.id.spinerCorreo)

        // Lista de opciones
        val opciones = listOf("carladom@gmail.com", "alu123@ieselcaminas.org", "correocarla@gmail.es")

        // Crear adapter
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, opciones)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        // Asignar adapter al spinner
        spiner.adapter = adapter


        //Poner pantalla default
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, InBox())
            .commit()

        botonMenu.setOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START) // abre el menú lateral
        }

        navView.setNavigationItemSelectedListener { item ->
            item.isChecked = true

            drawerLayout.closeDrawer(GravityCompat.START)

            when (item.itemId) {
                R.id.Inbox -> {
                    cambiarFragment(InBox())
                }
                R.id.OutBox -> {
                    cambiarFragment(OutBox())
                }
                R.id.Trash -> {
                    cambiarFragment(Trash())
                }
                R.id.Spam -> {
                    cambiarFragment(Spam())
                }
                R.id.JetPack -> {
                    cambiarFragment(ComposeFragment())
                }
            }
            true  // importante, indica que el click fue manejado
        }
    }

    // Función para cambiar fragment desde Activity
    fun cambiarFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

}