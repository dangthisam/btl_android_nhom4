package com.example.curd_phongtro.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.curd_phongtro.R
import com.example.curd_phongtro.model.Room

class MyAdapter(private val listRoom: List<Room>) : RecyclerView.Adapter<MyViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item, parent, false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val room = listRoom[position]
        holder.bind(room)
    }

    override fun getItemCount(): Int {
        return listRoom.size
    }
}