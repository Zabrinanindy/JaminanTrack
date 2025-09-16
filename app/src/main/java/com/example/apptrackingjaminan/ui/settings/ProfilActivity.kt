package com.example.apptrackingjaminan.ui.settings

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apptrackingjaminan.databinding.ActivityProfilBinding
import com.example.apptrackingjaminan.utils.sessionManager

class ProfilActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfilBinding
    private lateinit var session: sessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfilBinding.inflate(layoutInflater)
        setContentView(binding.root)

        session = sessionManager(this)

        // Tampilkan nama & email dari session (jika ada)
        binding.etNama.setText(session.getNama())
        binding.etEmail.setText(session.getEmail())

        // Tombol Simpan Edit Profil
        binding.btnSimpanEdit.setOnClickListener {
            val namaBaru = binding.etNama.text.toString().trim()
            val emailBaru = binding.etEmail.text.toString().trim()

            if (namaBaru.isNotEmpty() && emailBaru.isNotEmpty()) {
                session.setNama(namaBaru)
                session.setEmail(emailBaru)
                Toast.makeText(this, "Profil berhasil diperbarui", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Nama dan email tidak boleh kosong", Toast.LENGTH_SHORT).show()
            }
        }

        // Tombol Batal Edit Profil
        binding.btnBatalEdit.setOnClickListener {
            finish() // kembali ke halaman sebelumnya
        }

        // Tombol Simpan Password
        binding.btnSimpanPassword.setOnClickListener {
            val oldPass = binding.etOldPassword.text.toString().trim()
            val newPass = binding.etNewPassword.text.toString().trim()

            if (oldPass.isEmpty() || newPass.isEmpty()) {
                Toast.makeText(this, "Isi semua kolom password", Toast.LENGTH_SHORT).show()
            } else if (oldPass != session.getPassword()) {
                Toast.makeText(this, "Password lama salah", Toast.LENGTH_SHORT).show()
            } else {
                session.setPassword(newPass)
                Toast.makeText(this, "Password berhasil diperbarui", Toast.LENGTH_SHORT).show()
            }
        }

        // Tombol Batal Password
        binding.btnBatalPassword.setOnClickListener {
            binding.etOldPassword.setText("")
            binding.etNewPassword.setText("")
        }
    }
}
