package com.example.electroshop

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val daftarProduk = listOf(
        Produk(1, "iPhone 15",       9_999_000, 10, "Smartphone terbaru Apple dengan chip A16 Bionic, layar 6.1 inci Super Retina XDR, dan kamera 48 MP.", "📱"),
        Produk(2, "Samsung Galaxy S24", 8_499_000, 8, "Flagship Android Samsung dengan Snapdragon 8 Gen 3, layar Dynamic AMOLED 120Hz, dan baterai 4000 mAh.", "📱"),
        Produk(3, "MacBook Air M2",  14_999_000, 5, "Laptop tipis Apple bertenaga chip M2, layar Liquid Retina 13.6 inci, dan baterai hingga 18 jam.", "💻"),
        Produk(4, "ASUS ROG Laptop", 12_500_000, 4, "Laptop gaming dengan RTX 4060, AMD Ryzen 9, RAM 16GB, dan layar 144Hz untuk pengalaman gaming maksimal.", "💻"),
        Produk(5, "Sony WH-1000XM5",  4_299_000, 15, "Headphone premium dengan noise cancelling terbaik, baterai 30 jam, dan suara Hi-Res Audio.", "🎧"),
        Produk(6, "iPad Pro 12.9",   17_500_000, 3, "Tablet profesional Apple dengan chip M2, layar Liquid Retina XDR, dan dukungan Apple Pencil generasi 2.", "📲"),
        Produk(7, "Smart TV 55\"",    7_200_000, 6, "Smart TV 4K 55 inci dengan Android TV, Dolby Vision, HDR10+, dan koneksi WiFi 6.", "📺"),
        Produk(8, "Kamera Mirrorless",10_800_000, 4, "Kamera Sony Alpha dengan sensor full-frame 33MP, autofokus AI, dan video 4K 120fps.", "📷")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listProduk)

        val adapter = object : ArrayAdapter<Produk>(this, R.layout.item_produk, daftarProduk) {
            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                val view = convertView ?: layoutInflater.inflate(R.layout.item_produk, parent, false)
                val produk = getItem(position)!!
                view.findViewById<TextView>(R.id.tvEmoji).text = produk.emoji
                view.findViewById<TextView>(R.id.tvNama).text = produk.nama
                view.findViewById<TextView>(R.id.tvHarga).text = KeranjangManager.formatRupiah(produk.harga)
                view.findViewById<TextView>(R.id.tvStok).text = "Stok: ${produk.stok}"
                return view
            }
        }

        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("produk", daftarProduk[position])
            startActivity(intent)
        }

        findViewById<android.widget.Button>(R.id.btnKeranjang).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
    }
}