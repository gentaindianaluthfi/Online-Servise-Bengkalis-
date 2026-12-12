package id.ac.polbeng.gentaindianaluthfi.onlineservice.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.github.dhaval2404.imagepicker.ImagePicker
import id.ac.polbeng.gentaindianaluthfi.onlineservice.databinding.ActivityAddJasaBinding
import id.ac.polbeng.gentaindianaluthfi.onlineservice.helpers.SessionHandler
import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.DefaultResponse
import id.ac.polbeng.gentaindianaluthfi.onlineservice.services.JasaService
import id.ac.polbeng.gentaindianaluthfi.onlineservice.services.ServiceBuilder
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.Call
import retrofit2.Response
import java.io.File

class AddJasaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddJasaBinding
    private lateinit var imageFile: MultipartBody.Part
    private var hasImage = false
    private val PICK_IMAGE_REQ = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddJasaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val session = SessionHandler(applicationContext)

        binding.btnCari.setOnClickListener {
            ImagePicker.with(this)
                .compress(1024)
                .maxResultSize(1080, 1080)
                .start(PICK_IMAGE_REQ)
        }

        binding.btnAddJasa.setOnClickListener {
            val namaJasa = binding.etNamaJasa.text.toString()
            val deskripsiSingkat = binding.etDeskripsiSingkat.text.toString()
            val uraianDeskripsi = binding.etUraianDeskripsi.text.toString()
            val hargaStr = binding.etHarga.text.toString()

            if (TextUtils.isEmpty(namaJasa)) {
                binding.etNamaJasa.error = "Nama jasa tidak boleh kosong!"
                binding.etNamaJasa.requestFocus()
                return@setOnClickListener
            }

            if (TextUtils.isEmpty(deskripsiSingkat)) {
                binding.etDeskripsiSingkat.error = "Deskripsi singkat tidak boleh kosong!"
                binding.etDeskripsiSingkat.requestFocus()
                return@setOnClickListener
            }

            if (TextUtils.isEmpty(uraianDeskripsi)) {
                binding.etUraianDeskripsi.error = "Uraian deskripsi tidak boleh kosong!"
                binding.etUraianDeskripsi.requestFocus()
                return@setOnClickListener
            }

            if (TextUtils.isEmpty(hargaStr)) {
                binding.etHarga.error = "Harga tidak boleh kosong!"
                binding.etHarga.requestFocus()
                return@setOnClickListener
            }

            if (!hasImage) {
                Toast.makeText(this, "Silahkan pilih gambar jasa terlebih dahulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val reqIdUser = session.getUserId().toString().toRequestBody("multipart/form-data".toMediaTypeOrNull())
            val reqNamaJasa = namaJasa.toRequestBody("multipart/form-data".toMediaTypeOrNull())
            val reqDeskripsiSingkat = deskripsiSingkat.toRequestBody("multipart/form-data".toMediaTypeOrNull())
            val reqUraianDeskripsi = uraianDeskripsi.toRequestBody("multipart/form-data".toMediaTypeOrNull())
            val reqRating = "0.0".toRequestBody("multipart/form-data".toMediaTypeOrNull())
            val reqGambar = binding.tvImage.text.toString().toRequestBody("multipart/form-data".toMediaTypeOrNull())

            val jasaService: JasaService = ServiceBuilder.buildService(JasaService::class.java)
            val requestCall: Call<DefaultResponse> = jasaService.addJasa(
                imageFile, reqIdUser, reqNamaJasa, reqDeskripsiSingkat, reqUraianDeskripsi, reqRating, reqGambar
            )

            showLoading(true)

            requestCall.enqueue(object : retrofit2.Callback<DefaultResponse> {
                override fun onFailure(call: Call<DefaultResponse>, t: Throwable) {
                    showLoading(false)
                    Toast.makeText(this@AddJasaActivity, "Error terjadi ketika menambahkan jasa: $t", Toast.LENGTH_LONG).show()
                }

                override fun onResponse(call: Call<DefaultResponse>, response: Response<DefaultResponse>) {
                    showLoading(false)
                    if (response.isSuccessful) {
                        val defaultResponse = response.body()
                        if (defaultResponse != null && !defaultResponse.error) {
                            Toast.makeText(this@AddJasaActivity, defaultResponse.message, Toast.LENGTH_LONG).show()
                            finish()
                        } else {
                            Toast.makeText(this@AddJasaActivity, "Gagal menambahkan jasa: ${defaultResponse?.message}", Toast.LENGTH_LONG).show()
                        }
                    } else {
                        Toast.makeText(this@AddJasaActivity, "Gagal menambahkan jasa: ${response.message()}", Toast.LENGTH_LONG).show()
                    }
                }
            })
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE_REQ && resultCode == RESULT_OK && data != null) {
            val imageUri: Uri? = data.data
            if (imageUri != null) {
                Glide.with(this)
                    .load(imageUri)
                    .into(binding.imgJasa)
                binding.tvImage.text = imageUri.lastPathSegment ?: "image.jpg"

                try {
                    val inputStream = contentResolver.openInputStream(imageUri)
                    val file = File(cacheDir, "jasa_image.jpg")
                    file.outputStream().use { output ->
                        inputStream?.copyTo(output)
                    }

                    val requestBody = file.asRequestBody("multipart/form-data".toMediaTypeOrNull())
                    imageFile = MultipartBody.Part.createFormData("file", file.name, requestBody)
                    hasImage = true
                } catch (e: Exception) {
                    Toast.makeText(this, "Gagal memproses gambar: $e", Toast.LENGTH_SHORT).show()
                }
            }
        } else if (resultCode == ImagePicker.RESULT_ERROR) {
            Toast.makeText(this, ImagePicker.getError(data), Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Task Cancelled", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }
}
