package com.example.belajarapi

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.belajarapi.api.ApiClient
import com.example.belajarapi.api.adapter.ProductAdapter
import com.example.belajarapi.api.model.Product
import com.example.belajarapi.api.model.ProductResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

/**
 * MainActivity
 *
 * Activity utama aplikasi.
 * Bertugas untuk:
 * - Menampilkan daftar produk menggunakan RecyclerView
 * - Mengambil data produk dari API menggunakan Retrofit
 * - Menangani refresh data dengan SwipeRefreshLayout
 */
class MainActivity : AppCompatActivity() {

    /** Layout swipe untuk refresh data */
    private lateinit var swipeRefresh: SwipeRefreshLayout

    /** RecyclerView untuk menampilkan list produk */
    private lateinit var recyclerView: RecyclerView

    /** Retrofit call untuk request API */
    private lateinit var call: Call<ProductResponse>

    /** Adapter RecyclerView */
    private lateinit var productAdapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Inisialisasi view dari layout
        swipeRefresh = findViewById(R.id.refresh_layout)
        recyclerView = findViewById(R.id.recycler_view)

        // Inisialisasi adapter dengan callback klik item
        productAdapter = ProductAdapter { product ->
            productOnClick(product)
        }

        // Set adapter dan layout manager RecyclerView
        recyclerView.adapter = productAdapter
        recyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        // Listener untuk swipe refresh
        swipeRefresh.setOnRefreshListener {
            getData()
        }

        // Ambil data pertama kali saat activity dibuka
        getData()
    }

    /**
     * Callback ketika item produk diklik
     *
     * @param product produk yang dipilih user
     */
    private fun productOnClick(product: Product) {
        Toast.makeText(this, product.description, Toast.LENGTH_SHORT).show()
    }

    /**
     * Mengambil data produk dari API menggunakan Retrofit
     *
     * - Menampilkan loading swipe refresh
     * - Mengirim request ke endpoint /products
     * - Menampilkan data ke RecyclerView jika berhasil
     * - Menampilkan pesan error jika gagal
     */
    private fun getData() {
        swipeRefresh.isRefreshing = true

        // Memanggil endpoint API
        call = ApiClient.productService.getAll()
        call.enqueue(object : Callback<ProductResponse> {

            /**
             * Dipanggil ketika response dari server berhasil diterima
             */
            override fun onResponse(
                call: Call<ProductResponse>,
                response: Response<ProductResponse>
            ) {
                swipeRefresh.isRefreshing = false

                if (response.isSuccessful) {
                    // Ambil list produk dari response
                    val products = response.body()?.products

                    // Kirim data ke adapter
                    productAdapter.submitList(products)
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Response gagal",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            /**
             * Dipanggil ketika request gagal (tidak ada internet / error server)
             */
            override fun onFailure(
                call: Call<ProductResponse>,
                t: Throwable
            ) {
                swipeRefresh.isRefreshing = false
                Toast.makeText(
                    this@MainActivity,
                    t.message,
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }
}
