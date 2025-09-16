package com.example.apptrackingjaminan.data.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.apptrackingjaminan.R
import com.example.apptrackingjaminan.data.notif.Notifikasi

class notifikasiAdapter(private val list: List<Notifikasi>) :
    RecyclerView.Adapter<notifikasiAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tanggal: TextView = view.findViewById(R.id.tvTanggal)
        val status: TextView = view.findViewById(R.id.status)
        val deskripsi: TextView = view.findViewById(R.id.deskNotif)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_notif, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val notif = list[position]
        holder.tanggal.text = notif.tanggal
        holder.status.text = notif.status
        holder.deskripsi.text = notif.deskripsi
    }

    override fun getItemCount(): Int = list.size
}