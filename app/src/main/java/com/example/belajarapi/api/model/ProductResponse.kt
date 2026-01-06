package com.example.belajarapi.api.model

/**
 * ProductResponse
 *
 * Data class yang merepresentasikan response dari API produk.
 * Biasanya digunakan sebagai pembungkus (wrapper) data
 * yang diterima dari server melalui Retrofit.
 *
 * Contoh response JSON:
 * {
 *   "products": [
 *     {
 *       "id": 1,
 *       "title": "iPhone 9",
 *       "description": "An apple mobile which is nothing like apple",
 *       "price": 549,
 *       "stock": 94,
 *       "brand": "Apple",
 *       "thumbnail": "https://..."
 *     }
 *   ]
 * }
 *
 * @property products
 * List berisi kumpulan data Product yang akan ditampilkan di aplikasi
 */
data class ProductResponse(
    val products: List<Product>
)
