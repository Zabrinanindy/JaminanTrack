package com.example.apptrackingjaminan.ui.settings

import android.annotation.SuppressLint
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apptrackingjaminan.R
import com.google.android.material.textfield.TextInputEditText

class NotifSetActivity : AppCompatActivity() {

    @SuppressLint("UseSwitchCompatOrMaterialCode")
    private lateinit var switchNotifikasi: Switch
    private lateinit var etWaktuPengingat: TextInputEditText
    private lateinit var checkAkanJatuh: CheckBox
    private lateinit var checkJatuh: CheckBox
    private lateinit var btnSimpan: Button
    private lateinit var btnBatal: Button

    private var selectedHour = 9
    private var selectedMinute = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notif_set)

        // Inisialisasi view
        switchNotifikasi = findViewById(R.id.switch_notifikasi)
        etWaktuPengingat = findViewById(R.id.et_waktu_pengingat)
        checkAkanJatuh = findViewById(R.id.check_akan_jatuh)
        checkJatuh = findViewById(R.id.check_jatuh)
        btnSimpan = findViewById(R.id.btn_simpan_notif)
        btnBatal = findViewById(R.id.btn_batal_notif)

        loadPreferences()

        // Tampilkan TimePicker saat edittext diklik
        etWaktuPengingat.setOnClickListener {
            showTimePicker()
        }

        btnSimpan.setOnClickListener {
            savePreferences()
        }

        btnBatal.setOnClickListener {
            finish()
        }
    }

    @SuppressLint("DefaultLocale")
    private fun showTimePicker() {
        val timePicker = TimePickerDialog(
            this,
            { _, hour, minute ->
                selectedHour = hour
                selectedMinute = minute
                etWaktuPengingat.setText(String.format("%02d:%02d", hour, minute))
            },
            selectedHour,
            selectedMinute,
            true
        )
        timePicker.show()
    }

    private fun savePreferences() {
        val sharedPref = getSharedPreferences("notif_prefs", MODE_PRIVATE)
        sharedPref.edit().apply {
            putBoolean("notif_aktif", switchNotifikasi.isChecked)
            putInt("jam_pengingat", selectedHour)
            putInt("menit_pengingat", selectedMinute)
            putBoolean("notif_akan_jatuh", checkAkanJatuh.isChecked)
            putBoolean("notif_jatuh", checkJatuh.isChecked)
            apply()
        }
        Toast.makeText(this, "Pengaturan notifikasi disimpan", Toast.LENGTH_SHORT).show()
        finish()
    }

    @SuppressLint("DefaultLocale")
    private fun loadPreferences() {
        val sharedPref = getSharedPreferences("notif_prefs", MODE_PRIVATE)
        val aktif = sharedPref.getBoolean("notif_aktif", false)
        selectedHour = sharedPref.getInt("jam_pengingat", 9)
        selectedMinute = sharedPref.getInt("menit_pengingat", 0)

        switchNotifikasi.isChecked = aktif
        etWaktuPengingat.setText(String.format("%02d:%02d", selectedHour, selectedMinute))
        checkAkanJatuh.isChecked = sharedPref.getBoolean("notif_akan_jatuh", false)
        checkJatuh.isChecked = sharedPref.getBoolean("notif_jatuh", false)
    }
}
