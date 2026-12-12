package id.ac.polbeng.gentaindianaluthfi.onlineservice.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import id.ac.polbeng.gentaindianaluthfi.onlineservice.activities.EditProfileActivity
import id.ac.polbeng.gentaindianaluthfi.onlineservice.activities.LoginActivity
import id.ac.polbeng.gentaindianaluthfi.onlineservice.databinding.FragmentProfileBinding
import id.ac.polbeng.gentaindianaluthfi.onlineservice.helpers.Config
import id.ac.polbeng.gentaindianaluthfi.onlineservice.helpers.SessionHandler
import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.DefaultResponse
import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.User
import id.ac.polbeng.gentaindianaluthfi.onlineservice.services.ServiceBuilder
import id.ac.polbeng.gentaindianaluthfi.onlineservice.services.UserService
import retrofit2.Call
import retrofit2.Response

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private lateinit var session: SessionHandler
    private var user: User? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        val root: View = binding.root

        session = SessionHandler(requireContext())
        user = session.getUser()

        if (user != null) {
            binding.tvNama.text = user?.nama
            binding.tvTanggalLahir.text = user?.tanggalLahir
            binding.tvJenisKelamin.text = user?.jenisKelamin
            binding.tvNomorHP.text = user?.nomorHP
            binding.tvAlamat.text = user?.alamat
            binding.tvEmail.text = user?.email

            if (!user?.gambar.isNullOrEmpty()) {
                val url = Config.PROFILE_IMAGE_URL + user?.gambar
                Glide.with(requireContext())
                    .load(url)
                    .into(binding.imgLogo)
            }
        }

        binding.btnUbahProfile.setOnClickListener {
            val intent = Intent(context, EditProfileActivity::class.java)
            startActivity(intent)
        }

        binding.btnHapusUser.setOnClickListener {
            val alertDialogBuilder = AlertDialog.Builder(requireContext())
            alertDialogBuilder.setTitle("Hapus Akun")
            alertDialogBuilder.setMessage("Apakah anda yakin ingin menghapus akun ${user?.nama}?")
                .setCancelable(false)
                .setPositiveButton("Ya") { dialog, id ->
                    val userService: UserService = ServiceBuilder.buildService(UserService::class.java)
                    val requestCall: Call<DefaultResponse> = userService.deleteUser(user?.id!!)

                    requestCall.enqueue(object : retrofit2.Callback<DefaultResponse> {
                        override fun onFailure(call: Call<DefaultResponse>, t: Throwable) {
                            Toast.makeText(context, "Error terjadi ketika sedang menghapus akun: $t", Toast.LENGTH_LONG).show()
                        }

                        override fun onResponse(call: Call<DefaultResponse>, response: Response<DefaultResponse>) {
                            if (response.isSuccessful) {
                                val defaultResponse = response.body()
                                if (defaultResponse != null && !defaultResponse.error) {
                                    Toast.makeText(context, defaultResponse.message, Toast.LENGTH_LONG).show()
                                    session.removeUser()
                                    val intent = Intent(context, LoginActivity::class.java)
                                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                                    startActivity(intent)
                                    activity?.finish()
                                } else {
                                    Toast.makeText(context, "Gagal menghapus akun: ${defaultResponse?.message}", Toast.LENGTH_LONG).show()
                                }
                            } else {
                                Toast.makeText(context, "Gagal menghapus akun: ${response.message()}", Toast.LENGTH_LONG).show()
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

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
