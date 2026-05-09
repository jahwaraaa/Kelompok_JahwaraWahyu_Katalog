package com.example.myecommerceapp

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: ProductAdapter
    private var productList = mutableListOf<Product>()
    private lateinit var rv: RecyclerView // Kita deklarasikan di sini agar bisa dipakai di menu

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Data dummy awal
        if (productList.isEmpty()) {
            for (i in 1..10) {
                productList.add(
                    Product(i, "Produk $i", i * 15000.0, 4.0f + (i % 2),
                        android.R.drawable.ic_menu_gallery, "Deskripsi produk nomor $i.")
                )
            }
        }

        rv = findViewById(R.id.rv_products)
        rv.layoutManager = GridLayoutManager(this, 2)

        adapter = ProductAdapter(productList,
            onClick = { product ->
                AlertDialog.Builder(this)
                    .setTitle(product.name)
                    .setMessage(product.description)
                    .setPositiveButton("Tutup", null)
                    .show()
            },
            onLongClick = { product ->
                AlertDialog.Builder(this)
                    .setTitle("Hapus Produk")
                    .setMessage("Hapus ${product.name}?")
                    .setPositiveButton("Ya") { _, _ ->
                        val position = productList.indexOf(product)
                        if (position != -1) {
                            productList.removeAt(position)
                            adapter.notifyItemRemoved(position)
                            Toast.makeText(this, "Berhasil dihapus", Toast.LENGTH_SHORT).show()
                        }
                    }
                    .setNegativeButton("Tidak", null)
                    .show()
            },
            onAddToCart = { product ->
                Toast.makeText(this, "${product.name} ditambah!", Toast.LENGTH_SHORT).show()
            }
        )

        rv.adapter = adapter
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_cart -> {
                startActivity(Intent(this, CartActivity::class.java))
                true
            }
            R.id.menu_profile -> {
                startActivity(Intent(this, ProfileActivity::class.java))
                true
            }
            R.id.menu_add_product -> {
                // Logika Tambah Produk Baru (Poin 4 Tugas)
                val newId = productList.size + 1
                val newProduct = Product(
                    newId,
                    "Produk Baru $newId",
                    50000.0,
                    5.0f,
                    android.R.drawable.ic_input_add,
                    "Deskripsi produk baru."
                )
                productList.add(0, newProduct) // Tambah ke urutan pertama
                adapter.notifyItemInserted(0)
                rv.scrollToPosition(0) // Scroll ke atas untuk melihat hasilnya
                Toast.makeText(this, "Produk baru ditambahkan!", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}