package com.example.belajarapi.api.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.belajarapi.R
import com.example.belajarapi.api.model.Product

/**
 * ProductAdapter
 *
 * Adapter RecyclerView untuk menampilkan daftar produk.
 * Menggunakan ListAdapter + DiffUtil untuk performa yang lebih optimal.
 *
 * @param onClick
 * Lambda function yang dipanggil ketika item produk diklik
 */
class ProductAdapter(
    private val onClick: (Product) -> Unit
) : ListAdapter<Product, ProductAdapter.ProductViewHolder>(ProductCallBack) {

    /**
     * Membuat ViewHolder baru ketika RecyclerView membutuhkan item baru
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.row_product, parent, false)
        return ProductViewHolder(view, onClick)
    }

    /**
     * Mengikat data Product ke ViewHolder sesuai posisi
     */
    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = getItem(position)
        holder.bind(product)
    }

    /**
     * ProductViewHolder
     *
     * Bertanggung jawab untuk mengikat data produk ke tampilan item (row_product.xml)
     */
    class ProductViewHolder(
        itemView: View,
        private val onClick: (Product) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        // View komponen item
        private val thumbnail: ImageView = itemView.findViewById(R.id.thumbnail)
        private val title: TextView = itemView.findViewById(R.id.title)
        private val brand: TextView = itemView.findViewById(R.id.brand)
        private val price: TextView = itemView.findViewById(R.id.price)

        // Menyimpan data product yang sedang ditampilkan
        private var currentProduct: Product? = null

        init {
            // Handle klik pada item
            itemView.setOnClickListener {
                currentProduct?.let { product ->
                    onClick(product)
                }
            }
        }

        /**
         * Mengikat data Product ke tampilan item
         *
         * @param product
         * Objek Product yang akan ditampilkan
         */
        fun bind(product: Product) {
            currentProduct = product

            title.text = product.title
            brand.text = product.brand
            price.text = product.price.toString()

            // Load gambar produk menggunakan Glide
            Glide.with(itemView)
                .load(product.thumbnail)
                .centerCrop()
                .into(thumbnail)
        }
    }
}

/**
 * ProductCallBack
 *
 * Digunakan oleh DiffUtil untuk membandingkan item lama dan baru
 * agar RecyclerView hanya memperbarui item yang berubah
 */
object ProductCallBack : DiffUtil.ItemCallback<Product>() {

    /**
     * Mengecek apakah dua item merepresentasikan produk yang sama
     */
    override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean {
        return oldItem.id == newItem.id
    }

    /**
     * Mengecek apakah isi dari dua item sama
     */
    override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean {
        return oldItem == newItem
    }
}
