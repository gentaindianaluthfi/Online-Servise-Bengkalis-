package id.ac.polbeng.gentaindianaluthfi.onlineservice.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import id.ac.polbeng.gentaindianaluthfi.onlineservice.databinding.JasaListBinding
import id.ac.polbeng.gentaindianaluthfi.onlineservice.helpers.Config
import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.Jasa

class JasaAdapter : RecyclerView.Adapter<JasaAdapter.JasaViewHolder>() {
    private val listJasa = ArrayList<Jasa>()
    private var onItemClickCallback: OnItemClickCallback? = null

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    fun setData(list: ArrayList<Jasa>) {
        listJasa.clear()
        listJasa.addAll(list)
        notifyDataSetChanged()
    }

    inner class JasaViewHolder(val binding: JasaListBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JasaViewHolder {
        val binding = JasaListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return JasaViewHolder(binding)
    }

    override fun getItemCount(): Int = listJasa.size

    override fun onBindViewHolder(holder: JasaViewHolder, position: Int) {
        val jasa = listJasa[position]
        holder.binding.tvNamaJasa.text = jasa.namaJasa
        holder.binding.tvDeskripsiSingkat.text = jasa.deskripsiSingkat
        holder.binding.tvHarga.text = "Rp. ${jasa.harga}"

        if (!jasa.gambar.isNullOrEmpty()) {
            val url = Config.PROFILE_IMAGE_URL + jasa.gambar
            Glide.with(holder.itemView.context)
                .load(url)
                .into(holder.binding.imgJasa)
        }

        holder.itemView.setOnClickListener {
            onItemClickCallback?.onItemClicked(jasa)
        }
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: Jasa)
    }
}
