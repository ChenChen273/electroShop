package com.example.electroshop

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    private lateinit var adapter: ArrayAdapter<Produk>
    private lateinit var tvTotal: TextView
    private lateinit var tvKosong: TextView
    private lateinit var listView: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        supportActionBar?.apply {
            title = "Keranjang Belanja 🛒"
            setDisplayHomeAsUpEnabled(true)
        }

        listView  = findViewById(R.id.listKeranjang)
        tvTotal   = findViewById(R.id.tvTotal)
        tvKosong  = findViewById(R.id.tvKosong)

        adapter = object : ArrayAdapter<Produk>(this, R.layout.item_keranjang, KeranjangManager.items) {
            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                val view = convertView ?: layoutInflater.inflate(R.layout.item_keranjang, parent, false)
                val produk = getItem(position)!!
                view.findViewById<TextView>(R.id.tvEmojiCart).text = produk.emoji
                view.findViewById<TextView>(R.id.tvNamaCart).text = produk.nama
                view.findViewById<TextView>(R.id.tvHargaCart).text = KeranjangManager.formatRupiah(produk.harga)
                view.findViewById<Button>(R.id.btnHapus).setOnClickListener {
                    KeranjangManager.hapus(produk)
                    notifyDataSetChanged()
                    refreshUI()
                    Toast.makeText(context, "${produk.nama} dihapus", Toast.LENGTH_SHORT).show()
                }
                return view
            }
        }

        listView.adapter = adapter

        findViewById<Button>(R.id.btnCheckout).setOnClickListener {
            if (KeranjangManager.items.isEmpty()) {
                Toast.makeText(this, "Keranjang masih kosong!", Toast.LENGTH_SHORT).show()
            } else {
                AlertDialog.Builder(this)
                    .setTitle("Konfirmasi Checkout")
                    .setMessage("Total: ${KeranjangManager.formatRupiah(KeranjangManager.total())}\n\nLanjutkan pembayaran?")
                    .setPositiveButton("Ya, Bayar") { _, _ ->
                        KeranjangManager.items.clear()
                        adapter.notifyDataSetChanged()
                        refreshUI()
                        Toast.makeText(this, "✅ Pesanan berhasil dibuat!", Toast.LENGTH_LONG).show()
                    }
                    .setNegativeButton("Batal", null)
                    .show()
            }
        }

        refreshUI()
    }

    private fun refreshUI() {
        tvTotal.text = KeranjangManager.formatRupiah(KeranjangManager.total())
        if (KeranjangManager.items.isEmpty()) {
            tvKosong.visibility  = View.VISIBLE
            listView.visibility  = View.GONE
        } else {
            tvKosong.visibility  = View.GONE
            listView.visibility  = View.VISIBLE
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
