package com.example.apptrackingjaminan.data.jaminan

import android.annotation.SuppressLint
import com.example.apptrackingjaminan.data.jaminan.Jaminan
import java.text.SimpleDateFormat
import java.util.Locale

object JaminanRepo {

    @SuppressLint("ConstantLocale")
    private val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    private val dataList = mutableListOf(
        Jaminan(
            userNasabah = "Andika Pratama",
            jenisAkad = "Murabahah",
            jangkaWaktu = "5 Tahun",
            jenisJaminan = "BPKB Kendaraan",
            status = "Aktif",
            tanggalPencairan = sdf.parse("2025-06-06")!!.time,
            tanggalPelunasan = sdf.parse("2030-06-06")!!.time
        ),
        Jaminan(
            userNasabah = "Pitri Rahma",
            jenisAkad = "Murabahah",
            jangkaWaktu = "2 Tahun",
            jenisJaminan = "SHM Rumah/Tanah",
            status = "Akan Jatuh Tempo",
            tanggalPencairan = sdf.parse("2023-07-01")!!.time,
            tanggalPelunasan = sdf.parse("2025-07-01")!!.time
        ),
        Jaminan(
            userNasabah = "Faranissa Nisa",
            jenisAkad = "Musyarakah",
            jangkaWaktu = "6 Tahun",
            jenisJaminan = "SK Kepegawaian",
            status = "Jatuh Tempo",
            tanggalPencairan = sdf.parse("2023-08-11")!!.time,
            tanggalPelunasan = sdf.parse("2029-08-11")!!.time
        ),
        Jaminan(
            userNasabah = "Anton",
            jenisAkad = "Ijarah",
            jangkaWaktu = "1 Tahun",
            jenisJaminan = "Data Diri (KTP, KK, NPWP)",
            status = "Selesai",
            tanggalPencairan = sdf.parse("2024-05-21")!!.time,
            tanggalPelunasan = sdf.parse("2025-05-21")!!.time
        )
    )

    fun getAll(): List<Jaminan> = dataList

    fun add(item: Jaminan) {
        dataList.add(item)
    }

    /**
     * Cari dan update data berdasarkan object yang lama
     */
    fun updateByObject(oldData: Jaminan, newData: Jaminan) {
        val index = dataList.indexOfFirst {
            it.userNasabah == oldData.userNasabah &&
                    it.jenisAkad == oldData.jenisAkad &&
                    it.jenisJaminan == oldData.jenisJaminan &&
                    it.tanggalPencairan == oldData.tanggalPencairan &&
                    it.tanggalPelunasan == oldData.tanggalPelunasan
        }
        if (index != -1) {
            dataList[index] = newData
        }
    }
}