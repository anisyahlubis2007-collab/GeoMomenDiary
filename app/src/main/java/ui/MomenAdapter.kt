package com.example.geomomentdiary.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.geomomentdiary.R
import com.example.geomomentdiary.data.Momen
import java.text.SimpleDateFormat
import java.util.Locale

class MomenAdapter(private val onItemClick: (Momen) -> Unit) :
    ListAdapter<Momen, MomenAdapter.MomenViewHolder>(MomenDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MomenViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_momen, parent, false)
        return MomenViewHolder(view)
    }

    override fun onBindViewHolder(holder: MomenViewHolder, position: Int) {
        val momen = getItem(position)
        holder.bind(momen)
        holder.itemView.setOnClickListener { onItemClick(momen) }
    }

    class MomenViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imgFoto: ImageView = itemView.findViewById(R.id.imgItemFoto)
        private val tvJudul: TextView = itemView.findViewById(R.id.tvItemJudul)
        private val tvTanggal: TextView = itemView.findViewById(R.id.tvItemTanggal)
        private val tvLokasi: TextView = itemView.findViewById(R.id.tvItemLokasi)

        fun bind(momen: Momen) {
            tvJudul.text = momen.judul
            val sdf = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale("id", "ID"))
            tvTanggal.text = sdf.format(momen.tanggal)
            tvLokasi.text = String.format(Locale.US, "%.5f, %.5f", momen.latitude, momen.longitude)
            Glide.with(itemView.context)
                .load(momen.fotoPath)
                .centerCrop()
                .into(imgFoto)
        }
    }

    class MomenDiffCallback : DiffUtil.ItemCallback<Momen>() {
        override fun areItemsTheSame(oldItem: Momen, newItem: Momen) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Momen, newItem: Momen) = oldItem == newItem
    }
}