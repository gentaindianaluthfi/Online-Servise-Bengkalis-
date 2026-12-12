package id.ac.polbeng.gentaindianaluthfi.onlineservice.activities

import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import id.ac.polbeng.gentaindianaluthfi.onlineservice.databinding.ActivityEditProfileBinding
import id.ac.polbeng.gentaindianaluthfi.onlineservice.helpers.Config
import id.ac.polbeng.gentaindianaluthfi.onlineservice.helpers.SessionHandler
import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.DefaultResponse
import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.User
import id.ac.polbeng.gentaindianaluthfi.onlineservice.services.ServiceBuilder
import id.ac.polbeng.gentaindianaluthfi.onlineservice.services.UserService
import retrofit2.Call
import retrofit2.Response

class EditProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEditProfileBinding
    private lateinit var session: SessionHandler
    private var user: User? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        session = SessionHandler(applicationContext)
        user = session.getUser()

        if (user != null) {
            binding.etNama.setText(user?.nama)
            binding.etTanggalLahir.setText(user?.tanggalLahir)
            val jenisKelaminAdapter = binding.spJenisKelamin.adapter
            for (i in 0 until jenisKelaminAdapter.count) {
                if (jenisKelaminAdapter.getItem(i).toString().equals(user?.jenisKelamin, ignoreCase = true)) {
                    binding.spJenisKelamin.setSelection(i)
                    break
                }
            }
            binding.etNomorHP.setText(user?.nomorHP)
            binding.etAlamat.setText(user?.alamat)
            binding.etEmail.setText(user?.email)
            binding.etPassword.setText(user?.password)

            if (!user?.gambar.isNullOrEmpty()) {
                val url = Config.PROFILE_IMAGE_URL + user?.gambar
                Glide.with(applicationContext)
                    .load(url)
                    .into(binding.imgLogo)
            }
        }

        binding.btnSubmit.setOnClickListener {
            val nama = binding.etNama.text.toString()
            val tanggalLahir = binding.etTanggalLahir.text.toString()
            val jenisKelamin = binding.spJenisKelamin.selectedItem.toString()
            val nomorHP = binding.etNomorHP.text.toString()
            val alamat = binding.etAlamat.text.toString()
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()

            if (TextUtils.isEmpty(nama)) {
                binding.etNama.error = "Nama tidak boleh kosong!"
                binding.etNama.requestFocus()
                return@setOnClickListener
            }

            if (TextUtils.isEmpty(tanggalLahir)) {
                binding.etTanggalLahir.error = "Tanggal lahir tidak boleh kosong!"
                binding.etTanggalLahir.requestFocus()
                return@setOnClickListener
            }

            if (jenisKelamin.equals("Jenis Kelamin")) {
                Toast.makeText(applicationContext, "Silahkan pilih jenis kelamin!", Toast.LENGTH_SHORT).show()
                binding.spJenisKelamin.requestFocus()
                return@setOnClickListener
            }

            if (TextUtils.isEmpty(nomorHP)) {
                binding.etNomorHP.error = "Nomor HP tidak boleh kosong!"
                binding.etNomorHP.requestFocus()
                return@setOnClickListener
            }

            if (TextUtils.isEmpty(alamat)) {
                binding.etAlamat.error = "Alamat tidak boleh kosong!"
                binding.etAlamat.requestFocus()
                return@setOnClickListener
            }

            if (TextUtils.isEmpty(email)) {
                binding.etEmail.error = "Email tidak boleh kosong!"
                binding.etEmail.requestFocus()
                return@setOnClickListener
            }

            if (TextUtils.isEmpty(password)) {
                binding.etPassword.error = "Password tidak boleh kosong!"
                binding.etPassword.requestFocus()
                return@setOnClickListener
            }

            val updatedUser = User(
                id = user?.id ?: 0,
                nama = nama,
                tanggalLahir = tanggalLahir,
                jenisKelamin = jenisKelamin,
                nomorHP = nomorHP,
                alamat = alamat,
                email = email,
                password = password,
                gambar = user?.gambar ?: ""
            )

            val userService: UserService = ServiceBuilder.buildService(UserService::class.java)
            val requestCall: Call<DefaultResponse> = userService.updateUser(updatedUser)

            showLoading(true)

            requestCall.enqueue(object : retrofit2.Callback<DefaultResponse> {
                override fun onFailure(call: Call<DefaultResponse>, t: Throwable) {
                    showLoading(false)
                    Toast.makeText(this@EditProfileActivity, "Error terjadi ketika mengupdate profile: $t", Toast.LENGTH_LONG).show()
                }

                override fun onResponse(call: Call<DefaultResponse>, response: Response<DefaultResponse>) {
                    showLoading(false)
                    if (response.isSuccessful) {
                        val defaultResponse = response.body()
                        if (defaultResponse != null && !defaultResponse.error) {
                            Toast.makeText(this@EditProfileActivity, defaultResponse.message, Toast.LENGTH_LONG).show()
                            session.saveUser(updatedUser)
                            finish()
                        } else {
                            Toast.makeText(this@EditProfileActivity, "Gagal mengupdate profile: ${defaultResponse?.message}", Toast.LENGTH_LONG).show()
                        }
                    } else {
                        Toast.makeText(this@EditProfileActivity, "Gagal mengupdate profile: ${response.message()}", Toast.LENGTH_LONG).show()
                    }
                }
            })
        }
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }
}
