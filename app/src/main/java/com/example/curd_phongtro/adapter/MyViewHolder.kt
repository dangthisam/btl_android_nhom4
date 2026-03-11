package com.example.curd_phongtro.adapter
import com.example.curd_phongtro.R
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.curd_phongtro.model.Room

class MyViewHolder(itemView : View) : RecyclerView.ViewHolder(itemView) {
    val tvName = itemView.findViewById<TextView>(R.id.tvName)
    val tvPrice = itemView.findViewById<TextView>(R.id.tvPrice)
    val tvStatus = itemView.findViewById<TextView>(R.id.tvStatus)
    val tvTenant = itemView.findViewById<TextView>(R.id.tvTenant)
    val tvPhone = itemView.findViewById<TextView>(R.id.tvPhone)
    fun bind (room: Room){
        tvName.text = room.name
        tvPrice.text = room.price.toString()
        tvStatus.text = room.status.toString()
        tvTenant.text = room.tenant
        tvPhone.text = room.tenantPhoneNumber
    }

}