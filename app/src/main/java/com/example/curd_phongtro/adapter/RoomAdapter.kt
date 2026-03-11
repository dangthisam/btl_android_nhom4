package com.example.curd_phongtro.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.curd_phongtro.R
import com.example.curd_phongtro.model.Room

class RoomAdapter(
    private var roomList: List<Room>,
    private val onItemClick: (Int) -> Unit,
    private val onItemLongClick: (Int) -> Unit
) : RecyclerView.Adapter<RoomAdapter.RoomViewHolder>() {

    class RoomViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtRoomName: TextView = view.findViewById(R.id.txtRoomName)
        val txtPrice: TextView = view.findViewById(R.id.txtPrice)
        val txtStatus: TextView = view.findViewById(R.id.txtStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RoomViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_room, parent, false)
        return RoomViewHolder(view)
    }

    override fun onBindViewHolder(holder: RoomViewHolder, position: Int) {
        val room = roomList[position]
        holder.txtRoomName.text = room.roomName
        holder.txtPrice.text = "Giá: ${room.price} VND"
        
        if (room.isRented) {
            holder.txtStatus.text = "Trạng thái: Đã thuê"
            holder.txtStatus.setTextColor(Color.RED)
        } else {
            holder.txtStatus.text = "Trạng thái: Còn trống"
            holder.txtStatus.setTextColor(Color.GREEN)
        }

        holder.itemView.setOnClickListener { onItemClick(position) }
        holder.itemView.setOnLongClickListener {
            onItemLongClick(position)
            true
        }
    }

    override fun getItemCount(): Int = roomList.size

    fun updateData(newList: List<Room>) {
        this.roomList = newList
        notifyDataSetChanged()
    }
}
