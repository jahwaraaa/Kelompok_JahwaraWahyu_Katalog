package com.example.myecommerceapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(
    private var products: MutableList<Product>,
    private val onClick: (Product) -> Unit,
    private val onLongClick: (Product) -> Unit,
    private val onAddToCart: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.img_product)
        val name: TextView = view.findViewById(R.id.tv_name)
        val price: TextView = view.findViewById(R.id.tv_price)
        val btnAdd: Button = view.findViewById(R.id.btn_add_cart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_product, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val p = products[position]
        holder.name.text = p.name
        holder.price.text = "Rp ${p.price}"
        holder.img.setImageResource(p.imageResId)

        holder.itemView.setOnClickListener { onClick(p) }
        holder.itemView.setOnLongClickListener {
            onLongClick(p)
            true
        }
        holder.btnAdd.setOnClickListener { onAddToCart(p) }
    }

    override fun getItemCount() = products.size

    fun updateData(newList: List<Product>) {
        products.clear()
        products.addAll(newList)
        notifyDataSetChanged()
    }
}