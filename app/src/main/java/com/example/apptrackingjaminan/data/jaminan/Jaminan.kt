package com.example.apptrackingjaminan.data.jaminan

import android.os.Parcel
import android.os.Parcelable

data class Jaminan (
    val userNasabah : String,
    val jenisAkad : String,
    val jangkaWaktu : String,
    val jenisJaminan: String,
    val status : String,
    val tanggalPencairan :Long,
    val tanggalPelunasan : Long
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readLong(),
        parcel.readLong()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(userNasabah)
        parcel.writeString(jenisAkad)
        parcel.writeString(jangkaWaktu)
        parcel.writeString(jenisJaminan)
        parcel.writeString(status)
        parcel.writeLong(tanggalPencairan)
        parcel.writeLong(tanggalPelunasan)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Jaminan> {
        override fun createFromParcel(parcel: Parcel): Jaminan {
            return Jaminan(parcel)
        }

        override fun newArray(size: Int): Array<Jaminan?> {
            return arrayOfNulls(size)
        }
    }
}