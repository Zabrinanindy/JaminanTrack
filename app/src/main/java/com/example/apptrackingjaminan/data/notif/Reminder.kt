package com.example.apptrackingjaminan.data.notif

data class Reminder(
    val namaNasabah: String,
    val tanggal: Long, // waktu notifikasi dalam millis
    val keterangan: String
)