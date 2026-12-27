package com.bothostingvpn

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Intent
import android.net.VpnService
import android.os.ParcelFileDescriptor
import androidx.core.app.NotificationCompat

class VpnService : VpnService() {
    private var vpnInterface: ParcelFileDescriptor? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForegroundNotification()
        try {
            val builder = Builder()
            builder.addAddress("10.8.0.2", 32)
            builder.addRoute("0.0.0.0", 0)
            builder.addDnsServer("8.8.8.8")
            builder.setSession("Bot Hosting VPN")
            vpnInterface = builder.establish()
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return START_STICKY
    }

    private fun startForegroundNotification() {
        val channelId = "vpn_channel"
        val nm = getSystemService(NotificationManager::class.java)
        val channel = NotificationChannel(channelId, "VPN", NotificationManager.IMPORTANCE_LOW)
        nm.createNotificationChannel(channel)
        val notif: Notification = NotificationCompat.Builder(this, channelId)
            .setContentTitle("Bot Hosting VPN")
            .setContentText("VPN Activa")
            .setSmallIcon(android.R.drawable.ic_lock_lock)
            .build()
        startForeground(1, notif)
    }

    override fun onDestroy() {
        vpnInterface?.close()
        super.onDestroy()
    }
}
