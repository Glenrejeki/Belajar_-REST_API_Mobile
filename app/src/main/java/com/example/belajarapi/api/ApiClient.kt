package com.example.belajarapi.api

import com.example.belajarapi.api.services.ProductService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * ApiClient
 *
 * Object singleton yang bertugas untuk:
 * - Mengatur konfigurasi Retrofit
 * - Menyediakan instance service API
 *
 * ApiClient hanya dibuat satu kali selama aplikasi berjalan.
 */
object ApiClient {

    /**
     * Base URL dari API yang digunakan aplikasi.
     *
     * Semua endpoint Retrofit akan ditambahkan
     * setelah URL ini.
     *
     * Contoh endpoint lengkap:
     * https://dummyjson.com/products
     */
    private const val BASE_URL = "https://dummyjson.com/"

    /**
     * Instance Retrofit.
     *
     * Menggunakan:
     * - GsonConverterFactory untuk parsing JSON → Object
     * - Lazy initialization agar dibuat hanya saat dibutuhkan
     */
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    /**
     * ProductService
     *
     * Instance dari interface ProductService
     * yang berisi daftar endpoint API produk.
     *
     * Digunakan untuk melakukan request API
     * seperti mengambil daftar produk.
     */
    val productService: ProductService by lazy {
        retrofit.create(ProductService::class.java)
    }
}
