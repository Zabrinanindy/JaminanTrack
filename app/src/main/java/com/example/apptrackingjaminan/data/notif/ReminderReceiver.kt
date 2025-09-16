package com.example.apptrackingjaminan.data.notif

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.apptrackingjaminan.R
import kotlin.random.Random

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val nama = intent.getStringExtra("nama") ?: "Nasabah"
        val keterangan = intent.getStringExtra("keterangan") ?: ""

        val builder = NotificationCompat.Builder(context, "jaminan_channel")
            .setSmallIcon(R.drawable.baseline_notifications_24)
            .setContentTitle("Pengingat: $nama")
            .setContentText(keterangan)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        val manager = NotificationManagerCompat.from(context)

        if (ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            manager.notify(Random.Default.nextInt(), builder.build())
        } else {
            Log.w("ReminderReceiver", "POST_NOTIFICATIONS permission not granted.")
        }
    }
}