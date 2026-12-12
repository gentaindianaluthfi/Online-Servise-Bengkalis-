package id.ac.polbeng.gentaindianaluthfi.onlineservice.models

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class Jasa(
    @SerializedName("id_jasa")
    var idJasa: Int = 0,
    @SerializedName("id_user")
    var idUser: Int = 0,
    @SerializedName("nama_jasa")
    var namaJasa: String? = null,
    @SerializedName("deskripsi_singkat")
    var deskripsiSingkat: String? = null,
    @SerializedName("uraian_deskripsi")
    var uraianDeskripsi: String? = null,
    @SerializedName("harga")
    var harga: Double = 0.0,
    @SerializedName("rating")
    var rating: Double = 0.0,
    @SerializedName("gambar")
    var gambar: String? = null,
    @SerializedName("nama")
    var namaPenyedia: String? = null,
    @SerializedName("nomor_hp")
    var nomorHP: String? = null
) : Serializable
