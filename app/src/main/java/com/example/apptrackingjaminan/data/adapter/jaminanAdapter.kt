package com.example.apptrackingjaminan.data.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.apptrackingjaminan.R
import com.example.apptrackingjaminan.data.jaminan.Jaminan

class jaminanAdapter(
    private var listJaminan: List<Jaminan>,
    private val onClick: (Jaminan) -> Unit
) : RecyclerView.Adapter<jaminanAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nama = itemView.findViewById<TextView>(R.id.userNasabah)
        private val akad = itemView.findViewById<TextView>(R.id.jenisAkad)
        private val jaminan = itemView.findViewById<TextView>(R.id.jenisJaminan)
        private val status = itemView.findViewById<TextView>(R.id.status)
        private val waktu = itemView.findViewById<TextView>(R.id.jangkaWaktu)

        fun bind(data: Jaminan) {
            nama.text = data.userNasabah
            akad.text = data.jenisAkad
            jaminan.text = data.jenisJaminan
            status.text = data.status
            waktu.text = data.jangkaWaktu

            itemView.setOnClickListener { onClick(data) } 
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_nasabah, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = listJaminan.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(listJaminan[position])
    }

    fun updateData(newData: List<Jaminan>) {
        listJaminan = newData
        notifyDataSetChanged()
    }
}