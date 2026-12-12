package id.ac.polbeng.gentaindianaluthfi.onlineservice.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import id.ac.polbeng.gentaindianaluthfi.onlineservice.activities.DetailJasaActivity
import id.ac.polbeng.gentaindianaluthfi.onlineservice.adapters.JasaAdapter
import id.ac.polbeng.gentaindianaluthfi.onlineservice.databinding.FragmentHomeBinding
import id.ac.polbeng.gentaindianaluthfi.onlineservice.helpers.Config
import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.Jasa
import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.JasaResponse
import id.ac.polbeng.gentaindianaluthfi.onlineservice.services.JasaService
import id.ac.polbeng.gentaindianaluthfi.onlineservice.services.ServiceBuilder
import retrofit2.Call
import retrofit2.Response

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var jasaAdapter: JasaAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        jasaAdapter = JasaAdapter()
        binding.rvServices.adapter = jasaAdapter

        loadService()

        return root
    }

    private fun loadService() {
        val jasaService: JasaService = ServiceBuilder.buildService(JasaService::class.java)
        val requestCall: Call<JasaResponse> = jasaService.getJasa()

        showLoading(true)

        requestCall.enqueue(object : retrofit2.Callback<JasaResponse> {
            override fun onFailure(call: Call<JasaResponse>, t: Throwable) {
                showLoading(false)
                Toast.makeText(context, "Error terjadi ketika sedang mengambil data jasa: $t", Toast.LENGTH_LONG).show()
            }

            override fun onResponse(call: Call<JasaResponse>, response: Response<JasaResponse>) {
                showLoading(false)
                if (response.isSuccessful) {
                    val jasaResponse = response.body()
                    if (jasaResponse != null && !jasaResponse.error) {
                        val daftarJasa: ArrayList<Jasa> = jasaResponse.data
                        jasaAdapter.setData(daftarJasa)
                        jasaAdapter.setOnItemClickCallback(object : JasaAdapter.OnItemClickCallback {
                            override fun onItemClicked(data: Jasa) {
                                val intent = Intent(context, DetailJasaActivity::class.java)
                                intent.putExtra(Config.EXTRA_JASA, data)
                                startActivity(intent)
                            }
                        })
                    } else {
                        Toast.makeText(context, "Gagal menampilkan data jasa: ${jasaResponse?.message}", Toast.LENGTH_LONG).show()
                    }
                } else {
                    Toast.makeText(context, "Gagal menampilkan data jasa: ${response.message()}", Toast.LENGTH_LONG).show()
                }
            }
        })
    }

    private fun showLoading(isLoading: Boolean) {
        _binding?.progressBar?.visibility = if (isLoading) View.VISIBLE else View.GONE
    }

    override fun onResume() {
        super.onResume()
        loadService()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
