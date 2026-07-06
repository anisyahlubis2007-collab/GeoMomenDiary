package com.example.geomomentdiary.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.geomomentdiary.R
import com.example.geomomentdiary.data.AppDatabase
import com.example.geomomentdiary.data.MomenRepository
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: MomenViewModel
    private lateinit var adapter: MomenAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        supportActionBar?.title = "Geo Moment Diary"

        val dao = AppDatabase.getDatabase(application).momenDao()
        val repository = MomenRepository(dao)
        val factory = MomenViewModelFactory(repository)
        viewModel = androidx.lifecycle.ViewModelProvider(this, factory)[MomenViewModel::class.java]

        val recyclerView: RecyclerView = findViewById(R.id.recyclerViewMomen)
        adapter = MomenAdapter { momen ->
            val intent = Intent(this, DetailMomenActivity::class.java)
            intent.putExtra("momen_id", momen.id)
            startActivity(intent)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        viewModel.allMomen.observe(this) { list ->
            adapter.submitList(list)
            findViewById<android.widget.TextView>(R.id.tvEmptyState).visibility =
                if (list.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
        }

        val fabAdd: FloatingActionButton = findViewById(R.id.fabAddMomen)
        fabAdd.setOnClickListener {
            startActivity(Intent(this, AddEditMomenActivity::class.java))
        }
    }
}