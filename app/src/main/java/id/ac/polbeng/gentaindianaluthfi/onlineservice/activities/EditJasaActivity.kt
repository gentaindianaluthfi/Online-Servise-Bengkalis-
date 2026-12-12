package id.ac.polbeng.gentaindianaluthfi.onlineservice.activities

import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import id.ac.polbeng.gentaindianaluthfi.onlineservice.databinding.ActivityEditJasaBinding
import id.ac.polbeng.gentaindianaluthfi.onlineservice.helpers.Config
import id.ac.polbeng.gentaindianaluthfi.onlineservice.helpers.Config.Companion.EXTRA_JASA
import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.DefaultResponse
import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.Jasa
import id.ac.polbeng.gentaindianaluthfi.onlineservice.services.JasaService
import id.ac.polbeng.gentaindianaluthfi.onlineservice.services.ServiceBuilder
import retrofit2.Call
import retrofit2.Response

class EditJasaActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEditJasaBinding
    private var receiveJasa: Jasa? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditJasaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        receiveJasa = intent.getSerializableExtra(EXTRA_JASA) as? Jasa

        if (receiveJasa != null) {
            binding.etNamaJasa.setText(receiveJasa?.namaJasa)
            binding.etDeskripsiSingkat.setText(receiveJasa?.deskripsiSingkat)
            binding.etUraianDeskripsi.setText(receiveJasa?.uraianDeskripsi)
            binding.etHarga.setText(receiveJasa?.harga.toString())

            if (!receiveJasa?.gambar.isNullOrEmpty()) {
                val url = Config.PROFILE_IMAGE_URL + receiveJasa?.gambar
                Glide.with(applicationContext)
                    .load(url)
                    .into(binding.imgJasa)
            }
        }

        binding.btnEditJasa.setOnClickListener {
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

            val harga = hargaStr.toDouble()
            val jasaService: JasaService = ServiceBuilder.buildService(JasaService::class.java)
            val requestCall: Call<DefaultResponse> = jasaService.editJasa(
                receiveJasa?.idJasa ?: 0,
                namaJasa,
                deskripsiSingkat,
                uraianDeskripsi,
                harga
            )

            showLoading(true)

            requestCall.enqueue(object : retrofit2.Callback<DefaultResponse> {
                override fun onFailure(call: Call<DefaultResponse>, t: Throwable) {
                    showLoading(false)
                    Toast.makeText(this@EditJasaActivity, "Error terjadi ketika mengedit jasa: $t", Toast.LENGTH_LONG).show()
                }

                override fun onResponse(call: Call<DefaultResponse>, response: Response<DefaultResponse>) {
                    showLoading(false)
                    if (response.isSuccessful) {
                        val defaultResponse = response.body()
                        if (defaultResponse != null && !defaultResponse.error) {
                            Toast.makeText(this@EditJasaActivity, defaultResponse.message, Toast.LENGTH_LONG).show()
                            finish()
                        } else {
                            Toast.makeText(this@EditJasaActivity, "Gagal mengedit jasa: ${defaultResponse?.message}", Toast.LENGTH_LONG).show()
                        }
                    } else {
                        Toast.makeText(this@EditJasaActivity, "Gagal mengedit jasa: ${response.message()}", Toast.LENGTH_LONG).show()
                    }
                }
            })
        }

        binding.btnHapusJasa.setOnClickListener {
            val alertDialogBuilder = AlertDialog.Builder(this)
            alertDialogBuilder.setTitle("Hapus Jasa")
            alertDialogBuilder.setMessage("Apakah anda yakin ingin menghapus jasa ${receiveJasa?.namaJasa}?")
                .setCancelable(false)
                .setPositiveButton("Ya") { dialog, id ->
                    val jasaService: JasaService = ServiceBuilder.buildService(JasaService::class.java)
                    val requestCall: Call<DefaultResponse> = jasaService.deleteJasa(receiveJasa?.idJasa ?: 0)

                    showLoading(true)

                    requestCall.enqueue(object : retrofit2.Callback<DefaultResponse> {
                        override fun onFailure(call: Call<DefaultResponse>, t: Throwable) {
                            showLoading(false)
                            Toast.makeText(this@EditJasaActivity, "Error terjadi ketika menghapus jasa: $t", Toast.LENGTH_LONG).show()
                        }

                        override fun onResponse(call: Call<DefaultResponse>, response: Response<DefaultResponse>) {
                            showLoading(false)
                            if (response.isSuccessful) {
                                val defaultResponse = response.body()
                                if (defaultResponse != null && !defaultResponse.error) {
                                    Toast.makeText(this@EditJasaActivity, defaultResponse.message, Toast.LENGTH_LONG).show()
                                    finish()
                                } else {
                                    Toast.makeText(this@EditJasaActivity, "Gagal menghapus jasa: ${defaultResponse?.message}", Toast.LENGTH_LONG).show()
                                }
                            } else {
                                Toast.makeText(this@EditJasaActivity, "Gagal menghapus jasa: ${response.message()}", Toast.LENGTH_LONG).show()
                            }
                        }
                    })
                }
                .setNegativeButton("Tidak") { dialog, id ->
                    dialog.cancel()
                }
            val alertDialog = alertDialogBuilder.create()
            alertDialog.show()
        }
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }
}
