package com.bothostingvpn

import android.content.Intent
import android.net.VpnService
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat

class MainActivity : AppCompatActivity() {
    private var logged = false
    private val VPN_REQ = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etPhone = findViewById<EditText>(R.id.etPhone)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnConnect = findViewById<Button>(R.id.btnConnect)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)

        ActivityCompat.requestPermissions(this, arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 1)

        btnLogin.setOnClickListener {
            val phone = etPhone.text.toString().trim()
            if (phone.length < 8) {
                Toast.makeText(this, "Pon un número válido", Toast.LENGTH_SHORT).show()
            } else {
                logged = true
                btnConnect.isEnabled = true
                tvStatus.text = "Estado: Logueado como $phone"
                Toast.makeText(this, "¡Bienvenido!", Toast.LENGTH_SHORT).show()
            }
        }

        btnConnect.setOnClickListener {
            if (!logged) return@setOnClickListener
            val intent = VpnService.prepare(this)
            if (intent != null) {
                startActivityForResult(intent, VPN_REQ)
            } else {
                startVpn()
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == VPN_REQ && resultCode == RESULT_OK) startVpn()
    }

    private fun startVpn() {
        startService(Intent(this, VpnService::class.java))
        findViewById<TextView>(R.id.tvStatus).text = "Estado: Conectado ✅"
        Toast.makeText(this, "VPN Conectada", Toast.LENGTH_SHORT).show()
    }
}
