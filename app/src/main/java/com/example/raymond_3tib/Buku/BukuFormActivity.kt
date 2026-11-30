package com.example.raymond_3tib.Buku

import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.raymond_3tib.R
import com.example.raymond_3tib.data.api.RetrofitClient
import com.example.raymond_3tib.databinding.ActivityBukuFormBinding
import kotlinx.coroutines.launch

class BukuFormActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBukuFormBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityBukuFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = "Buku Forms"
            subtitle = "Tambahkan data"
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
            setHomeAsUpIndicator(R.drawable.ic_arrow_back)
        }

        val isEdit = intent.hasExtra("id")
        val bukuId = intent.getLongExtra("id", 0)

        binding.toolbar.title = if (isEdit) "Edit Buku" else "Tambah Buku"
        binding.toolbar.setNavigationIcon(R.drawable.ic_arrow_back)
        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.btnSaveBuku.text = if (isEdit) "Update" else "Simpan"

        if (isEdit) {
            binding.etJudul.setText(intent.getStringExtra("judul"))
            binding.etPenulis.setText(intent.getStringExtra("penulis"))
        }

        binding.btnSaveBuku.setOnClickListener {

            val judul = binding.etJudul.text.toString().trim()
            val penulis = binding.etPenulis.text.toString().trim()

            if (judul.isBlank() || penulis.isBlank()) {
                Toast.makeText(
                    this, "Isi judul dan penulis", Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val data = mapOf("judul" to judul, "penulis" to penulis)

            binding.btnSaveBuku.isEnabled = false

            lifecycleScope.launch {
                try {
                    val api = RetrofitClient.service
                    val response = if (isEdit) {
                        api.editBuku(RetrofitClient.API_KEY, "eq.$bukuId", data)
                    } else {
                        api.addBuku(RetrofitClient.API_KEY, data)
                    }

                    if (response.isSuccessful) {
                        finish()
                    } else {
                        Toast.makeText(
                            this@BukuFormActivity,
                            "Gagal: ${response.code()}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                } catch (e: Exception) {
                    Toast.makeText(
                        this@BukuFormActivity,
                        "Koneksi gagal",
                        Toast.LENGTH_SHORT
                    ).show()
                } finally {
                    binding.btnSaveBuku.isEnabled = true
                }
            }
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}