package com.example.apptrackingjaminan.ui.detail

import android.content.Intent
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import com.example.apptrackingjaminan.data.jaminan.Jaminan
import com.example.apptrackingjaminan.data.jaminan.JaminanRepo
import com.example.apptrackingjaminan.databinding.ActivityDetailBinding
import com.example.apptrackingjaminan.ui.edit.EditActivity
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Suppress("DEPRECATION")
class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var currentData: Jaminan

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil objek Jaminan dari intent
        currentData = intent.getParcelableExtra("jaminan") ?: return

        showData(currentData)

        binding.btnEdit.setOnClickListener {
            val intent = Intent(this, EditActivity::class.java)
            intent.putExtra("jaminan", currentData)
            startActivity(intent)
        }

        binding.btnExport.setOnClickListener {
            exportToPDF(currentData)
        }
    }

    override fun onResume() {
        super.onResume()
        // Ambil data terbaru dari repo berdasarkan matching objek lama
        val updated = JaminanRepo.getAll().find {
            it.userNasabah == currentData.userNasabah &&
                    it.jenisAkad == currentData.jenisAkad &&
                    it.jenisJaminan == currentData.jenisJaminan &&
                    it.tanggalPencairan == currentData.tanggalPencairan
        }

        if (updated != null) {
            currentData = updated
            showData(currentData)
        }
    }

    private fun showData(data: Jaminan) {
        binding.userNasabah.text = data.userNasabah
        binding.jenisAkad.text = data.jenisAkad
        binding.jangkaWaktu.text = data.jangkaWaktu
        binding.jenisJaminan.text = data.jenisJaminan
        binding.datePencairan.text = formatTanggal(data.tanggalPencairan)
        binding.datePelunasan.text = formatTanggal(data.tanggalPelunasan)
        binding.status.text = data.status
    }

    private fun formatTanggal(tanggalMillis: Long): String {
        val date = Date(tanggalMillis)
        val format = SimpleDateFormat("d MMMM yyyy", Locale("id", "ID"))
        return format.format(date)
    }

    private fun exportToPDF(data: Jaminan) {
        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(300, 600, 1).create()
        val page = pdfDocument.startPage(pageInfo)
        val canvas = page.canvas
        val paint = Paint().apply { textSize = 12f }

        var y = 25
        val lineHeight = 20

        fun drawLine(label: String, value: String) {
            canvas.drawText("$label: $value", 10f, y.toFloat(), paint)
            y += lineHeight
        }

        drawLine("Nama Nasabah", data.userNasabah)
        drawLine("Jenis Akad", data.jenisAkad)
        drawLine("Jangka Waktu", data.jangkaWaktu)
        drawLine("Jenis Jaminan", data.jenisJaminan)
        drawLine("Tanggal Pencairan", formatTanggal(data.tanggalPencairan))
        drawLine("Tanggal Pelunasan", formatTanggal(data.tanggalPelunasan))
        drawLine("Status", data.status)

        pdfDocument.finishPage(page)

        val file = File(getExternalFilesDir(null), "LaporanJaminan-${data.userNasabah}.pdf")
        pdfDocument.writeTo(FileOutputStream(file))
        pdfDocument.close()

        val uri = FileProvider.getUriForFile(this, "${packageName}.provider", file)

        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/pdf")
            flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
        }

        startActivity(intent)
    }
}
