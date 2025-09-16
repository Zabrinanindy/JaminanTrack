package com.example.apptrackingjaminan.ui.home

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.apptrackingjaminan.R
import com.example.apptrackingjaminan.databinding.FragmentHomeBinding
import com.example.apptrackingjaminan.ui.detail.DetailActivity
import com.example.apptrackingjaminan.ui.login.LoginActivity
import com.example.apptrackingjaminan.utils.sessionManager

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val toolbar = view.findViewById<Toolbar>(R.id.header)
        (requireActivity() as AppCompatActivity).setSupportActionBar(toolbar)

        // Optional: set judul dan navigasi
        (requireActivity() as AppCompatActivity).supportActionBar?.apply {
            title = "Beranda"
            setDisplayHomeAsUpEnabled(false) // kalau ingin tanpa tombol back
        }

        binding.profilBtn.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_settingsFragment)
        }

        binding.logout.setOnClickListener {
            showLogoutDialog()
        }

        binding.reminderCard.setOnClickListener {
            val intent = Intent(requireContext(), DetailActivity::class.java)
            intent.putExtra("nama", "Andika Pratama")
            intent.putExtra("jenis", "Murabahah")
            intent.putExtra("tanggal", "15 Juli 2025")
            startActivity(intent)
        }
    }

    private fun showLogoutDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("Keluar Akun")
            .setMessage("Apakah kamu yakin ingin keluar akun?")
            .setPositiveButton("Ya") { _, _ ->
                // Tambahkan baris ini:
                val sessionManager = sessionManager(requireContext())
                sessionManager.logout()

                // Lanjut ke LoginActivity
                val intent = Intent(requireContext(), LoginActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            }
            .setNegativeButton("Tidak", null)
            .show()
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
