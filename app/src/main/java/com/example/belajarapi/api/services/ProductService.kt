package com.example.belajarapi.api.services

import com.example.belajarapi.api.model.ProductResponse
import retrofit2.Call
import retrofit2.http.GET

/**
 * ProductService
 *
 * Interface Retrofit yang berisi daftar endpoint API
 * untuk mengambil data produk dari server.
 *
 * Interface ini akan digunakan oleh Retrofit
 * untuk menghasilkan implementasi otomatis.
 */
interface ProductService {

    /**
     * Mengambil seluruh data produk dari endpoint API.
     *
     * Endpoint:
     * GET /products
     *
     * @return Call<ProductResponse>
     * Objek Retrofit Call yang berisi response berupa
     * ProductResponse (list produk).
     */
    @GET("products")
    fun getAll(): Call<ProductResponse>
}
