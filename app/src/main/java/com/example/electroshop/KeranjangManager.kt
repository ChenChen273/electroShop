package com.example.electroshop

object KeranjangManager {
    val items = mutableListOf<Produk>()

    fun tambah(produk: Produk) {
        items.add(produk)
    }

    fun hapus(produk: Produk) {
        items.remove(produk)
    }

    fun total(): Int = items.sumOf { it.harga }

    fun formatRupiah(harga: Int): String {
        val s = harga.toString()
        val sb = StringBuilder()
        s.reversed().forEachIndexed { i, c ->
            if (i > 0 && i % 3 == 0) sb.append('.')
            sb.append(c)
        }
        return "Rp ${sb.reverse()}"
    }
}
