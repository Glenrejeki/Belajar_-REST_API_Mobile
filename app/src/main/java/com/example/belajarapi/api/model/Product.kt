package com.example.belajarapi.api.model

/**
 * Data class Product
 *
 * Merepresentasikan satu objek produk yang diterima dari API.
 * Digunakan sebagai model data untuk menampilkan informasi produk
 * di RecyclerView atau komponen UI lainnya.
 *
 * @property id
 * ID unik dari produk
 *
 * @property title
 * Nama atau judul produk
 *
 * @property description
 * Deskripsi lengkap produk
 *
 * @property price
 * Harga produk
 *
 * @property stock
 * Jumlah stok produk yang tersedia
 *
 * @property brand
 * Merek dari produk
 *
 * @property thumbnail
 * URL gambar thumbnail produk
 */
data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val stock: Int,
    val brand: String,
    val thumbnail: String
)
