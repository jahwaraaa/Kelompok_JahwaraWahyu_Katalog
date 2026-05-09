package com.example.myecommerceapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Keranjang Belanja"

        // Kita buat data dummy khusus untuk keranjang
        val cartList = mutableListOf<Product>()
        cartList.add(Product(101, "Produk di Keranjang 1", 20000.0, 5.0f, android.R.drawable.ic_menu_gallery, "Sudah dipesan"))
        cartList.add(Product(102, "Produk di Keranjang 2", 45000.0, 4.5f, android.R.drawable.ic_menu_gallery, "Sudah dipesan"))

        val rv = findViewById<RecyclerView>(R.id.rv_cart)
        // Gunakan LinearLayoutManager agar tampilannya list ke bawah (beda dengan grid depan)
        rv.layoutManager = LinearLayoutManager(this)

        val adapter = ProductAdapter(cartList,
            onClick = {},
            onLongClick = {},
            onAddToCart = { Toast.makeText(this, "Sudah ada di keranjang", Toast.LENGTH_SHORT).show() }
        )
        rv.adapter = adapter
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}