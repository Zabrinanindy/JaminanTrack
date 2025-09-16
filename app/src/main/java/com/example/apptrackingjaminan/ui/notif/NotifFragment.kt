package com.example.apptrackingjaminan.ui.notif

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.apptrackingjaminan.R
import com.example.apptrackingjaminan.data.notif.DummydataNotifikasi
import com.example.apptrackingjaminan.data.jaminan.JaminanRepo
import com.example.apptrackingjaminan.data.notif.Notifikasi
import com.example.apptrackingjaminan.data.notif.Reminder
import com.example.apptrackingjaminan.data.adapter.ReminderScheduler
import com.example.apptrackingjaminan.data.adapter.notifikasiAdapter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

class NotifFragment : Fragment() {

    private lateinit var rvNotif: RecyclerView
    private lateinit var adapter: notifikasiAdapter
    private val daftarNotif = mutableListOf<Notifikasi>()
    private val repo = JaminanRepo

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_notif, container, false)

        rvNotif = view.findViewById(R.id.rv_dataNotif)
        rvNotif.layoutManager = LinearLayoutManager(requireContext())
        adapter = notifikasiAdapter(daftarNotif)
        rvNotif.adapter = adapter

        tampilkanNotifikasi()

        return view
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun tampilkanNotifikasi() {
        CoroutineScope(Dispatchers.IO).launch {
            val now = System.currentTimeMillis()
            val listJaminan = repo.getAll()
            val listNotifikasi = mutableListOf<Notifikasi>()
            listNotifikasi.addAll(DummydataNotifikasi.dataNotifikasi)

            // 🔹 Cek setiap jaminan untuk status notifikasi
            listJaminan.forEach { jaminan ->
                val diff = jaminan.tanggalPelunasan - now
                val days = TimeUnit.MILLISECONDS.toDays(diff)

                when {
                    days == 3L -> {
                        val pesan = "Jaminan atas nama ${jaminan.userNasabah} akan jatuh tempo dalam 3 hari."
                        listNotifikasi.add(
                            Notifikasi(
                                tanggal = getFormattedDate(jaminan.tanggalPelunasan),
                                status = "Akan Jatuh Tempo",
                                deskripsi = pesan
                            )
                        )

                        ReminderScheduler.scheduleReminder(
                            context = requireContext(),
                            reminder = Reminder(
                                namaNasabah = jaminan.userNasabah,
                                tanggal = jaminan.tanggalPelunasan - TimeUnit.DAYS.toMillis(3),
                                keterangan = pesan
                            )
                        )
                    }

                    days == 0L -> {
                        val pesan = "Jaminan atas nama ${jaminan.userNasabah} jatuh tempo hari ini. Harap ditindaklanjuti."
                        listNotifikasi.add(
                            Notifikasi(
                                tanggal = getFormattedDate(jaminan.tanggalPelunasan),
                                status = "Jatuh Tempo",
                                deskripsi = pesan
                            )
                        )

                        ReminderScheduler.scheduleReminder(
                            context = requireContext(),
                            reminder = Reminder(
                                namaNasabah = jaminan.userNasabah,
                                tanggal = jaminan.tanggalPelunasan,
                                keterangan = pesan
                            )
                        )
                    }
                }
            }

            // 🔹 Update UI di thread utama
            withContext(Dispatchers.Main) {
                daftarNotif.clear()
                daftarNotif.addAll(listNotifikasi)
                adapter.notifyDataSetChanged()
            }
        }
    }

    private fun getFormattedDate(millis: Long): String {
        val sdf = SimpleDateFormat("dd MMM yyyy", Locale("id"))
        return sdf.format(Date(millis))
    }


}
