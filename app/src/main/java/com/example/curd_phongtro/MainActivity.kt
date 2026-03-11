package com.example.curd_phongtro

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.curd_phongtro.activity.AddEditRoomActivity
import com.example.curd_phongtro.adapter.RoomAdapter
import com.example.curd_phongtro.controller.RoomController

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerRoom: RecyclerView
    private lateinit var btnAdd: Button
    private lateinit var adapter: RoomAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnAdd = findViewById(R.id.btnAdd)
        recyclerRoom = findViewById(R.id.recyclerRoom)

        adapter = RoomAdapter(
            RoomController.getAllRooms(),
            onItemClick = { position ->
                val intent = Intent(this, AddEditRoomActivity::class.java)
                intent.putExtra("ROOM_INDEX", position)
                startActivity(intent)
            },
            onItemLongClick = { position ->
                showDeleteConfirmDialog(position)
            }
        )

        recyclerRoom.layoutManager = LinearLayoutManager(this)
        recyclerRoom.adapter = adapter

        btnAdd.setOnClickListener {
            val intent = Intent(this, AddEditRoomActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        adapter.updateData(RoomController.getAllRooms())
    }

    private fun showDeleteConfirmDialog(position: Int) {
        AlertDialog.Builder(this)
            .setTitle("Xác nhận xóa")
            .setMessage("Bạn có chắc chắn muốn xóa phòng này không?")
            .setPositiveButton("Xóa") { _, _ ->
                RoomController.deleteRoom(position)
                adapter.updateData(RoomController.getAllRooms())
            }
            .setNegativeButton("Hủy", null)
            .show()
    }
}
