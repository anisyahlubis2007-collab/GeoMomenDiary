package com.example.geomomentdiary.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.geomomentdiary.R
import com.example.geomomentdiary.data.AppDatabase
import com.example.geomomentdiary.data.Momen
import com.example.geomomentdiary.data.MomenRepository
import java.text.SimpleDateFormat
import java.util.Locale

class DetailMomenActivity : AppCompatActivity() {

    private lateinit var viewModel: MomenViewModel
    private var momenSaatIni: Momen? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_momen)
        supportActionBar?.title = "Detail Momen"

        val dao = AppDatabase.getDatabase(application).momenDao()
        val repository = MomenRepository(dao)
        val factory = MomenViewModelFactory(repository)
        viewModel = androidx.lifecycle.ViewModelProvider(this, factory)[MomenViewModel::class.java]

        val imgFoto: ImageView = findViewById(R.id.imgDetailFoto)
        val tvJudul: TextView = findViewById(R.id.tvDetailJudul)
        val tvCatatan: TextView = findViewById(R.id.tvDetailCatatan)
        val tvTanggal: TextView = findViewById(R.id.tvDetailTanggal)
        val tvLokasi: TextView = findViewById(R.id.tvDetailLokasi)
        val btnEdit: Button = findViewById(R.id.btnEditMomen)
        val btnHapus: Button = findViewById(R.id.btnHapusMomen)
        val btnLihatPeta: Button = findViewById(R.id.btnLihatPeta)

        val momenId = intent.getIntExtra("momen_id", 0)

        viewModel.getMomenById(momenId).observe(this) { momen ->
            if (momen != null) {
                momenSaatIni = momen
                tvJudul.text = momen.judul
                tvCatatan.text = momen.isiCatatan
                val sdf = SimpleDateFormat("dd MMMM yyyy, HH:mm", Locale("id", "ID"))
                tvTanggal.text = sdf.format(momen.tanggal)
                tvLokasi.text = String.format(Locale.US, "%.6f, %.6f", momen.latitude, momen.longitude)
                Glide.with(this).load(Uri.parse(momen.fotoPath)).into(imgFoto)
            }
        }

        btnEdit.setOnClickListener {
            val intent = Intent(this, AddEditMomenActivity::class.java)
            intent.putExtra("momen_id", momenId)
            startActivity(intent)
        }

        btnHapus.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Hapus Momen")
                .setMessage("Yakin mau hapus momen ini?")
                .setPositiveButton("Hapus") { _, _ ->
                    momenSaatIni?.let { viewModel.delete(it) }
                    finish()
                }
                .setNegativeButton("Batal", null)
                .show()
        }

        btnLihatPeta.setOnClickListener {
            momenSaatIni?.let {
                val gmmIntentUri = Uri.parse("geo:${it.latitude},${it.longitude}?q=${it.latitude},${it.longitude}(${Uri.encode(it.judul)})")
                val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                mapIntent.setPackage("com.google.android.apps.maps")
                if (mapIntent.resolveActivity(packageManager) != null) {
                    startActivity(mapIntent)
                } else {
                    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://maps.google.com/?q=${it.latitude},${it.longitude}")))
                }
            }
        }
    }
}