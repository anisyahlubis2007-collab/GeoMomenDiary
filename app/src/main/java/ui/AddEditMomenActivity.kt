package com.example.geomomentdiary.ui

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.bumptech.glide.Glide
import com.example.geomomentdiary.R
import com.example.geomomentdiary.data.AppDatabase
import com.example.geomomentdiary.data.Momen
import com.example.geomomentdiary.data.MomenRepository
import com.example.geomomentdiary.utils.FileUtils
import com.example.geomomentdiary.utils.LocationHelper
import java.io.File

class AddEditMomenActivity : AppCompatActivity() {

    private lateinit var viewModel: MomenViewModel
    private lateinit var locationHelper: LocationHelper

    private lateinit var imgPreview: ImageView
    private lateinit var etJudul: EditText
    private lateinit var etCatatan: EditText
    private lateinit var tvLokasi: TextView
    private lateinit var btnAmbilFoto: Button
    private lateinit var btnSimpan: Button

    private var currentPhotoFile: File? = null
    private var currentPhotoUri: Uri? = null
    private var latitude: Double = 0.0
    private var longitude: Double = 0.0
    private var lokasiSudahDidapat = false

    private var editMomenId: Int = 0
    private var momenLama: Momen? = null

    private val takePictureLauncher = registerForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && currentPhotoUri != null) {
            Glide.with(this).load(currentPhotoUri).into(imgPreview)
        } else {
            Toast.makeText(this, "Pengambilan foto dibatalkan", Toast.LENGTH_SHORT).show()
        }
    }

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val cameraGranted = permissions[Manifest.permission.CAMERA] ?: false
        val locationGranted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] ?: false
        if (cameraGranted) launchCamera()
        if (locationGranted) {
            ambilLokasiOtomatis()
        } else if (!cameraGranted) {
            Toast.makeText(this, "Izin kamera & lokasi dibutuhkan untuk fitur ini", Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_momen)

        val dao = AppDatabase.getDatabase(application).momenDao()
        val repository = MomenRepository(dao)
        val factory = MomenViewModelFactory(repository)
        viewModel = androidx.lifecycle.ViewModelProvider(this, factory)[MomenViewModel::class.java]
        locationHelper = LocationHelper(this)

        imgPreview = findViewById(R.id.imgPreviewFoto)
        etJudul = findViewById(R.id.etJudul)
        etCatatan = findViewById(R.id.etCatatan)
        tvLokasi = findViewById(R.id.tvLokasiOtomatis)
        btnAmbilFoto = findViewById(R.id.btnAmbilFoto)
        btnSimpan = findViewById(R.id.btnSimpanMomen)

        editMomenId = intent.getIntExtra("momen_id", 0)
        if (editMomenId > 0) {
            supportActionBar?.title = "Edit Momen"
            btnSimpan.text = "Update Momen"
            viewModel.getMomenById(editMomenId).observe(this) { momen ->
                if (momen != null) {
                    momenLama = momen
                    etJudul.setText(momen.judul)
                    etCatatan.setText(momen.isiCatatan)
                    latitude = momen.latitude
                    longitude = momen.longitude
                    lokasiSudahDidapat = true
                    tvLokasi.text = "Lokasi: ${momen.latitude}, ${momen.longitude}"
                    currentPhotoUri = Uri.parse(momen.fotoPath)
                    Glide.with(this).load(currentPhotoUri).into(imgPreview)
                }
            }
        } else {
            supportActionBar?.title = "Tambah Momen"
            cekPermissionDanAmbilLokasi()
        }

        btnAmbilFoto.setOnClickListener { cekPermissionDanAmbilFoto() }
        btnSimpan.setOnClickListener { simpanMomen() }
    }

    private fun cekPermissionDanAmbilLokasi() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            == PackageManager.PERMISSION_GRANTED
        ) {
            ambilLokasiOtomatis()
        } else {
            permissionLauncher.launch(
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)
            )
        }
    }

    private fun ambilLokasiOtomatis() {
        tvLokasi.text = "Mengambil lokasi..."
        locationHelper.getCurrentLocation(
            onSuccess = { lat, lng ->
                latitude = lat
                longitude = lng
                lokasiSudahDidapat = true
                tvLokasi.text = "Lokasi: $lat, $lng"
            },
            onFailure = { tvLokasi.text = "Gagal mengambil lokasi. Pastikan GPS aktif." }
        )
    }

    private fun cekPermissionDanAmbilFoto() {
        val cameraGranted = ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED
        if (cameraGranted) launchCamera() else permissionLauncher.launch(arrayOf(Manifest.permission.CAMERA))
    }

    private fun launchCamera() {
        val photoFile = FileUtils.createImageFile(this)
        currentPhotoFile = photoFile
        currentPhotoUri = FileProvider.getUriForFile(this, "${packageName}.fileprovider", photoFile)
        currentPhotoUri?.let { uri -> takePictureLauncher.launch(uri) }
    }

    private fun simpanMomen() {
        val judul = etJudul.text.toString().trim()
        val catatan = etCatatan.text.toString().trim()

        if (judul.isEmpty()) { etJudul.error = "Judul wajib diisi"; return }
        if (currentPhotoUri == null) {
            Toast.makeText(this, "Silakan ambil foto terlebih dahulu", Toast.LENGTH_SHORT).show(); return
        }
        if (!lokasiSudahDidapat) {
            Toast.makeText(this, "Lokasi belum didapat, tunggu sebentar atau cek GPS", Toast.LENGTH_SHORT).show(); return
        }

        if (editMomenId > 0 && momenLama != null) {
            val updated = momenLama!!.copy(
                judul = judul, isiCatatan = catatan,
                fotoPath = currentPhotoUri.toString(),
                latitude = latitude, longitude = longitude
            )
            viewModel.update(updated)
        } else {
            val momenBaru = Momen(
                judul = judul, isiCatatan = catatan,
                tanggal = System.currentTimeMillis(),
                fotoPath = currentPhotoUri.toString(),
                latitude = latitude, longitude = longitude
            )
            viewModel.insert(momenBaru)
        }
        Toast.makeText(this, "Momen berhasil disimpan", Toast.LENGTH_SHORT).show()
        finish()
    }
}