package id.ac.polbeng.gentaindianaluthfi.onlineservice.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import id.ac.polbeng.gentaindianaluthfi.onlineservice.activities.AddJasaActivity
import id.ac.polbeng.gentaindianaluthfi.onlineservice.activities.EditJasaActivity
import id.ac.polbeng.gentaindianaluthfi.onlineservice.adapters.JasaAdapter
import id.ac.polbeng.gentaindianaluthfi.onlineservice.databinding.FragmentServiceBinding
import id.ac.polbeng.gentaindianaluthfi.onlineservice.helpers.Config
import id.ac.polbeng.gentaindianaluthfi.onlineservice.helpers.SessionHandler
import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.Jasa
import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.JasaResponse
import id.ac.polbeng.gentaindianaluthfi.onlineservice.services.JasaService
import id.ac.polbeng.gentaindianaluthfi.onlineservice.services.ServiceBuilder
import retrofit2.Call
import retrofit2.Response

class ServiceFragment : Fragment() {
    private var _binding: FragmentServiceBinding? = null
    private val binding get() = _binding!!
    private lateinit var jasaAdapter: JasaAdapter
    private lateinit var session: SessionHandler

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentServiceBinding.inflate(inflater, container, false)
        val root: View = binding.root

        session = SessionHandler(requireContext())
        jasaAdapter = JasaAdapter()
        binding.rvServices.adapter = jasaAdapter

        loadService()

        binding.fabAddJasa.setOnClickListener {
            val intent = Intent(context, AddJasaActivity::class.java)
            startActivity(intent)
        }

        return root
    }

    private fun loadService() {
        val jasaService: JasaService = ServiceBuilder.buildService(JasaService::class.java)
        val requestCall: Call<JasaResponse> = jasaService.getJasaUser(session.getUserId())

        requestCall.enqueue(object : retrofit2.Callback<JasaResponse> {
            override fun onFailure(call: Call<JasaResponse>, t: Throwable) {
                Toast.makeText(context, "Gagal mengambil data jasa: $t", Toast.LENGTH_LONG).show()
            }

            override fun onResponse(call: Call<JasaResponse>, response: Response<JasaResponse>) {
                if (response.isSuccessful) {
                    val servicesResponse = response.body()
                    if (servicesResponse != null && !servicesResponse.error) {
                        val daftarJasa: ArrayList<Jasa> = servicesResponse.data
                        jasaAdapter.setData(daftarJasa)
                        jasaAdapter.setOnItemClickCallback(object : JasaAdapter.OnItemClickCallback {
                            override fun onItemClicked(data: Jasa) {
                                val intent = Intent(context, EditJasaActivity::class.java)
                                intent.putExtra(Config.EXTRA_JASA, data)
                                startActivity(intent)
                            }
                        })
                    } else {
                        Toast.makeText(context, "Gagal menampilkan data jasa: ${servicesResponse?.message}", Toast.LENGTH_LONG).show()
                    }
                } else {
                    Toast.makeText(context, "Gagal menampilkan data jasa: ${response.message()}", Toast.LENGTH_LONG).show()
                }
            }
        })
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
