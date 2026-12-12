package id.ac.polbeng.gentaindianaluthfi.onlineservice.services

import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.DefaultResponse
import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.JasaResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.*

interface JasaService {
    @GET("services")
    fun getJasa(): Call<JasaResponse>

    @GET("userServices/{id}")
    fun getJasaUser(
        @Path("id") id: Int
    ): Call<JasaResponse>

    @Multipart
    @POST("services")
    fun addJasa(
        @Part image: MultipartBody.Part,
        @Part("id_user") idUser: RequestBody,
        @Part("nama_jasa") namaJasa: RequestBody,
        @Part("deskripsi_singkat") deskripsiSingkat: RequestBody,
        @Part("uraian_deskripsi") uraianDeskripsi: RequestBody,
        @Part("rating") rating: RequestBody,
        @Part("file") gambar: RequestBody
    ): Call<DefaultResponse>

    @PUT("services")
    fun editJasa(
        @Query("id_jasa") idJasa: Int,
        @Query("nama_jasa") namaJasa: String,
        @Query("deskripsi_singkat") deskripsiSingkat: String,
        @Query("uraian_deskripsi") uraianDeskripsi: String,
        @Query("harga") harga: Double
    ): Call<DefaultResponse>

    @DELETE("services/{id}")
    fun deleteJasa(
        @Path("id") idJasa: Int
    ): Call<DefaultResponse>
}
