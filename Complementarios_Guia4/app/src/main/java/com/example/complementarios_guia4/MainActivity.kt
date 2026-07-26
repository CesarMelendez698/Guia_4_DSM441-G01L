package com.example.complementarios_guia4

import com.example.complementarios_guia4.R
import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private lateinit var btnIniciarGrabacion: Button
    private lateinit var tvEstado: TextView
    private val REQUEST_RECORD_AUDIO_PERMISSION = 200

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnIniciarGrabacion = findViewById(R.id.btnIniciarGrabacion)
        tvEstado = findViewById(R.id.tvEstado)

        // Condición 1: Al iniciar la aplicación compruebe el estado del permiso RECORD_AUDIO
        comprobarPermisoInicial()

        // Condición 2: Cuando el usuario presione el botón Iniciar Grabación
        btnIniciarGrabacion.setOnClickListener {
            verificarYAccionarGrabacion()
        }
    }

    private fun comprobarPermisoInicial() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
            // Permiso concedido de entrada
            btnIniciarGrabacion.visibility = Button.VISIBLE
            tvEstado.text = "Esperando permiso"
        } else {
            // Si no está concedido, solicítelo al usuario
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.RECORD_AUDIO), REQUEST_RECORD_AUDIO_PERMISSION)
        }
    }

    private fun verificarYAccionarGrabacion() {
        when {
            ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED -> {
                // Condición 2.a: Si el permiso está concedido cambie el TextView al estado Grabando
                tvEstado.text = "Grabando"
            }
            else -> {
                // Condición 2.b: Si el permiso no está concedido, realice la solicitud
                ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.RECORD_AUDIO), REQUEST_RECORD_AUDIO_PERMISSION)
            }
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray)  {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_RECORD_AUDIO_PERMISSION) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // El usuario aceptó el permiso
                tvEstado.text = "Esperando permiso"
                btnIniciarGrabacion.isEnabled = true
            } else {
                // Condición 3: Si el usuario deniega el permiso, muestre el estado y bloquee el botón
                tvEstado.text = "Permiso denegado"
                btnIniciarGrabacion.isEnabled = false
            }
        }
    }
}