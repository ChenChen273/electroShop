package com.example.electroshop

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        supportActionBar?.apply {
            title = "Detail Produk"
            setDisplayHomeAsUpEnabled(true)
        }

        @Suppress("DEPRECATION")
        val produk = intent.getSerializableExtra("produk") as Produk

        findViewById<TextView>(R.id.tvEmojiDetail).text = produk.emoji
        findViewById<TextView>(R.id.tvNamaDetail).text = produk.nama
        findViewById<TextView>(R.id.tvHargaDetail).text = KeranjangManager.formatRupiah(produk.harga)
        findViewById<TextView>(R.id.tvStokDetail).text = "✅ Stok tersedia: ${produk.stok} unit"
        findViewById<TextView>(R.id.tvDeskripsi).text = produk.deskripsi

        findViewById<Button>(R.id.btnTambahKeranjang).setOnClickListener {
            KeranjangManager.tambah(produk)
            Toast.makeText(this, "${produk.nama} ditambahkan ke keranjang!", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
