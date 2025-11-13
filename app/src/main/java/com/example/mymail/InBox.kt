package com.example.mymail

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import java.util.zip.Inflater

class InBox : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_in_box, container, false)
        return view
    }

    override fun onResume() {
        super.onResume()

        // Acceder al toolbar de la Activity
        val toolbar = activity?.findViewById<MaterialToolbar>(R.id.toolbar)
        val titulo = toolbar?.findViewById<TextView>(R.id.TituloToolBar)

        // Cambiar el texto
        titulo?.text = "Inbox"
    }

}