package com.example.electroshop

import java.io.Serializable

data class Produk(
    val id: Int,
    val nama: String,
    val harga: Int,
    val stok: Int,
    val deskripsi: String,
    val emoji: String
) : Serializable
