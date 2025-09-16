package com.example.apptrackingjaminan.data.adapter

import android.annotation.SuppressLint
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.example.apptrackingjaminan.data.notif.Reminder
import com.example.apptrackingjaminan.data.notif.ReminderReceiver

object ReminderScheduler {

    @SuppressLint("ScheduleExactAlarm")
    fun scheduleReminder(context: Context, reminder: Reminder) {
        val intent = Intent(context, ReminderReceiver::class.java).apply {
            putExtra("nama", reminder.namaNasabah)
            putExtra("keterangan", reminder.keterangan)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            reminder.namaNasabah.hashCode(), // atau ID unik lain
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            reminder.tanggal,
            pendingIntent
        )
    }
}