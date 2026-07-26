package com.example.guia4

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private val TAG = "Guia4-Permisos"
    private val CODIGO_SOLICITUD_GRABAR = 101
    private lateinit var btnCamera: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Comprobación de permisos
        configurarPermiso()

        // Configuración del botón de cámara
        btnCamera = findViewById(R.id.btnCamara)
        btnCamera.setOnClickListener {
            val intent = Intent(this, CamaraActivity::class.java)
            startActivity(intent)
        }
    }

    private fun comprobarEstadoPermiso(): Int {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
    }

    private fun configurarPermiso() {
        if (comprobarEstadoPermiso() != PackageManager.PERMISSION_GRANTED) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.RECORD_AUDIO)) {
                val builder = AlertDialog.Builder(this)
                builder.setMessage(getString(R.string.permiso_audio_requerido))
                    .setTitle("Permiso requerido")
                    .setPositiveButton("OK") { _, _ -> solicitudPermiso() }
                    .setNegativeButton("Cancelar", null)
                builder.create().show()
            } else {
                solicitudPermiso()
            }
        }
    }

    private fun solicitudPermiso() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.RECORD_AUDIO),
            CODIGO_SOLICITUD_GRABAR
        )
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == CODIGO_SOLICITUD_GRABAR) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Log.i(TAG, getString(R.string.permiso_audio_concedido_usuario))
                Toast.makeText(this, getString(R.string.permiso_audio_concedido_usuario), Toast.LENGTH_SHORT).show()
            } else {
                Log.i(TAG, getString(R.string.permiso_audio_denegado_usuario))
                Toast.makeText(this, getString(R.string.permiso_audio_denegado_usuario), Toast.LENGTH_SHORT).show()
            }
        }
    }
}