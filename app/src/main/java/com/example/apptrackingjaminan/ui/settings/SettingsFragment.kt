package com.example.apptrackingjaminan.ui.settings

import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import com.example.apptrackingjaminan.R
import com.example.apptrackingjaminan.ui.login.LoginActivity
import com.example.apptrackingjaminan.utils.sessionManager
import kotlin.jvm.java

class SettingsFragment : Fragment() {

    private lateinit var menuEditProfil: LinearLayout
    private lateinit var menuNotif: LinearLayout
    private lateinit var menuHelp: LinearLayout
    private lateinit var menuLogout: LinearLayout

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_settings, container, false)

        // Inisialisasi menu
        menuEditProfil = view.findViewById(R.id.menuEditProfil)
        menuNotif = view.findViewById(R.id.menuNotif)
        menuHelp = view.findViewById(R.id.menuHelp)
        menuLogout = view.findViewById(R.id.menuLogout)

        setupListeners()
        return view
    }

    private fun setupListeners() {
        menuEditProfil.setOnClickListener {
            startActivity(Intent(requireContext(), ProfilActivity::class.java))
        }

        menuNotif.setOnClickListener {
            startActivity(Intent(requireContext(), NotifSetActivity::class.java))
        }

        menuHelp.setOnClickListener {
            val url = "https://www.bankbsi.co.id/"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }

        menuLogout.setOnClickListener {
            showLogoutDialog()
        }
    }

    private fun showLogoutDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("Keluar Akun")
            .setMessage("Apakah kamu yakin ingin keluar akun?")
            .setPositiveButton("Ya") { _, _ ->
                val sessionManager = sessionManager(requireContext())
                sessionManager.logout()

                val intent = Intent(requireContext(), LoginActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            }
            .setNegativeButton("Tidak", null)
            .show()
    }
}
