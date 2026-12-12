package id.ac.polbeng.gentaindianaluthfi.onlineservice.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import id.ac.polbeng.gentaindianaluthfi.onlineservice.databinding.ActivityDetailJasaBinding
import id.ac.polbeng.gentaindianaluthfi.onlineservice.helpers.Config
import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.Jasa

class DetailJasaActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailJasaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailJasaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val receiveJasa = intent.getSerializableExtra(Config.EXTRA_JASA) as? Jasa
        if (receiveJasa != null) {
            binding.tvNamaJasa.text = receiveJasa.namaJasa
            binding.tvPenyedia.text = receiveJasa.namaPenyedia ?: "-"
            binding.tvKontak.text = receiveJasa.nomorHP ?: "-"
            binding.tvRating.text = receiveJasa.rating.toString()
            binding.tvDeskripsiSingkat.text = receiveJasa.deskripsiSingkat
            binding.tvUraianDeskripsi.text = receiveJasa.uraianDeskripsi

            if (!receiveJasa.gambar.isNullOrEmpty()) {
                val url = Config.IMAGE_URL + receiveJasa.gambar
                Glide.with(this)
                    .load(url)
                    .into(binding.imgJasa)
            }
        }
    }
}
