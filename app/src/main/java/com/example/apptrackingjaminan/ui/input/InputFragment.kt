package com.example.apptrackingjaminan.ui.input

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.apptrackingjaminan.data.jaminan.Jaminan
import com.example.apptrackingjaminan.data.jaminan.JaminanRepo
import com.example.apptrackingjaminan.databinding.FragmentInputBinding
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Suppress("DEPRECATION")
class InputFragment : Fragment() {

    private var _binding: FragmentInputBinding? = null
    private val binding get() = _binding!!

    private val listAkad = listOf("Murabahah", "Musyarakah", "Ijarah")
    private val listJaminan = listOf("BPKB Kendaraan", "SHM Rumah/Tanah", "SK Kepegawaian", "Data Diri (KTP,KK,NPWP)")
    private val listStatus = listOf("Aktif", "Akan Jatuh Tempo", "Jatuh Tempo", "Selesai")

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInputBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupDropdowns()
        setupDatePickers()
        setupButtons()
    }

    private fun setupDropdowns() {
        val akadAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, listAkad)
        val jaminanAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, listJaminan)
        val statusAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, listStatus)

        binding.dropdownAkad.setAdapter(akadAdapter)
        binding.dropdownJaminan.setAdapter(jaminanAdapter)
        binding.dropdownStatus.setAdapter(statusAdapter)

        binding.dropdownAkad.setOnClickListener { binding.dropdownAkad.showDropDown() }
        binding.dropdownJaminan.setOnClickListener { binding.dropdownJaminan.showDropDown() }
        binding.dropdownStatus.setOnClickListener { binding.dropdownStatus.showDropDown() }
    }

    private fun setupDatePickers() {
        binding.etPencairan.setOnClickListener {
            showDatePicker(binding.etPencairan)
        }
        binding.etPelunasan.setOnClickListener {
            showDatePicker(binding.etPelunasan)
        }
    }

    private fun setupButtons() {
        binding.btnSimpan.setOnClickListener {
            val nama = binding.etNama.text.toString()
            val akad = binding.dropdownAkad.text.toString()
            val jangka = binding.etJangka.text.toString()
            val jaminan = binding.dropdownJaminan.text.toString()
            val pencairan = binding.etPencairan.text.toString()
            val pelunasan = binding.etPelunasan.text.toString()
            val status = binding.dropdownStatus.text.toString()

            if (nama.isBlank() || akad.isBlank() || jangka.isBlank() ||
                jaminan.isBlank() || pencairan.isBlank() || pelunasan.isBlank() || status.isBlank()) {
                Toast.makeText(requireContext(), "Harap lengkapi semua data", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ✅ Format tanggal ke Long
            val pencairanMillis = parseTanggal(pencairan)
            val pelunasanMillis = parseTanggal(pelunasan)

            val newData = Jaminan(
                userNasabah = nama,
                jenisAkad = akad,
                jangkaWaktu = "$jangka Tahun",
                jenisJaminan = jaminan,
                tanggalPencairan = pencairanMillis,
                tanggalPelunasan = pelunasanMillis,
                status = status
            )

            JaminanRepo.add(newData)

            Toast.makeText(requireContext(), "Data berhasil ditambahkan", Toast.LENGTH_SHORT).show()
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        binding.btnBatal.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun showDatePicker(target: TextInputEditText) {
        val calendar = Calendar.getInstance()
        val datePicker = DatePickerDialog(requireContext(), { _, year, month, day ->
            val selectedDate = Calendar.getInstance().apply {
                set(year, month, day)
            }
            val format = SimpleDateFormat("d MMMM yyyy", Locale("id", "ID"))
            target.setText(format.format(selectedDate.time))
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH))
        datePicker.show()
    }

    // ✅ Convert tanggal dari teks ke Long
    private fun parseTanggal(tanggal: String): Long {
        val inputFormat = SimpleDateFormat("d MMMM yyyy", Locale("id", "ID"))
        return inputFormat.parse(tanggal)!!.time
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
