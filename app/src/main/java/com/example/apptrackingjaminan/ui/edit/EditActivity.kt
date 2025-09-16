package com.example.apptrackingjaminan.ui.edit

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.apptrackingjaminan.data.jaminan.Jaminan
import com.example.apptrackingjaminan.data.jaminan.JaminanRepo
import com.example.apptrackingjaminan.databinding.ActivityEditBinding
import com.example.apptrackingjaminan.ui.detail.DetailActivity
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Suppress("DEPRECATION")
class EditActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditBinding
    private lateinit var originalData: Jaminan

    private val listAkad = listOf("Murabahah", "Musyarakah", "Ijarah")
    private val listJaminan = listOf("BPKB Kendaraan", "SHM Rumah/Tanah", "SK Kepegawaian", "Data Diri (KTP,KK,NPWP)")
    private val listStatus = listOf("Aktif", "Akan Jatuh Tempo", "Jatuh Tempo", "Selesai")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ✅ Ambil data dari intent (objek Jaminan, bukan index)
        originalData = intent.getParcelableExtra("jaminan")!!

        setupDropdowns()
        prefillForm(originalData)

        binding.etPencairan.setOnClickListener {
            showDatePicker(binding.etPencairan)
        }

        binding.etPelunasan.setOnClickListener {
            showDatePicker(binding.etPelunasan)
        }

        binding.btnSimpan.setOnClickListener {
            val updatedData = Jaminan(
                userNasabah = binding.etNama.text.toString(),
                jenisAkad = binding.dropdownAkad.text.toString(),
                jangkaWaktu = "${binding.etJangka.text} Tahun",
                jenisJaminan = binding.dropdownJaminan.text.toString(),
                tanggalPencairan = parseTanggal(binding.etPencairan.text.toString()),
                tanggalPelunasan = parseTanggal(binding.etPelunasan.text.toString()),
                status = binding.dropdownStatus.text.toString()
            )

            // ✅ Update berdasarkan object yang sama
            JaminanRepo.updateByObject(originalData, updatedData)

            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("jaminan", updatedData)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        binding.btnBatal.setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("jaminan", originalData)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }

    private fun setupDropdowns() {
        val akadAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, listAkad)
        val jaminanAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, listJaminan)
        val statusAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, listStatus)

        binding.dropdownAkad.setAdapter(akadAdapter)
        binding.dropdownJaminan.setAdapter(jaminanAdapter)
        binding.dropdownStatus.setAdapter(statusAdapter)

        binding.dropdownAkad.setOnClickListener { binding.dropdownAkad.showDropDown() }
        binding.dropdownJaminan.setOnClickListener { binding.dropdownJaminan.showDropDown() }
        binding.dropdownStatus.setOnClickListener { binding.dropdownStatus.showDropDown() }
    }

    private fun prefillForm(data: Jaminan) {
        binding.etNama.setText(data.userNasabah)
        binding.dropdownAkad.setText(data.jenisAkad, false)
        binding.etJangka.setText(data.jangkaWaktu.filter { it.isDigit() })
        binding.dropdownJaminan.setText(data.jenisJaminan, false)
        binding.etPencairan.setText(formatTanggal(data.tanggalPencairan))
        binding.etPelunasan.setText(formatTanggal(data.tanggalPelunasan))
        binding.dropdownStatus.setText(data.status.trim(), false)
    }

    private fun formatTanggal(tanggalMillis: Long): String {
        val sdf = SimpleDateFormat("d MMMM yyyy", Locale("id", "ID"))
        return sdf.format(Date(tanggalMillis))
    }

    private fun parseTanggal(tanggalString: String): Long {
        val sdf = SimpleDateFormat("d MMMM yyyy", Locale("id", "ID"))
        return sdf.parse(tanggalString)!!.time
    }

    private fun showDatePicker(target: TextInputEditText) {
        val calendar = Calendar.getInstance()
        val datePicker = DatePickerDialog(this, { _, year, month, day ->
            val selectedDate = Calendar.getInstance().apply {
                set(year, month, day)
            }
            val sdf = SimpleDateFormat("d MMMM yyyy", Locale("id", "ID"))
            target.setText(sdf.format(selectedDate.time))
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH))

        datePicker.show()
    }
}
