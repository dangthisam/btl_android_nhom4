package com.example.curd_phongtro.activity

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.curd_phongtro.R
import com.example.curd_phongtro.controller.RoomController
import com.example.curd_phongtro.model.Room

class AddEditRoomActivity : AppCompatActivity() {

    private lateinit var edtRoomName: EditText
    private lateinit var edtPrice: EditText
    private lateinit var cbIsRented: CheckBox
    private lateinit var edtTenantName: EditText
    private lateinit var edtPhone: EditText
    private lateinit var btnSave: Button

    private var roomIndex: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_room)

        edtRoomName = findViewById(R.id.edtRoomName)
        edtPrice = findViewById(R.id.edtPrice)
        cbIsRented = findViewById(R.id.cbIsRented)
        edtTenantName = findViewById(R.id.edtTenantName)
        edtPhone = findViewById(R.id.edtPhone)
        btnSave = findViewById(R.id.btnSave)

        roomIndex = intent.getIntExtra("ROOM_INDEX", -1)

        if (roomIndex != -1) {
            val room = RoomController.getAllRooms()[roomIndex]
            edtRoomName.setText(room.roomName)
            edtPrice.setText(room.price.toString())
            cbIsRented.isChecked = room.isRented
            edtTenantName.setText(room.tenantName)
            edtPhone.setText(room.phone)
            title = "Sửa phòng"
        } else {
            title = "Thêm phòng"
        }

        btnSave.setOnClickListener {
            saveRoom()
        }
    }

    private fun saveRoom() {
        val name = edtRoomName.text.toString().trim()
        val priceStr = edtPrice.text.toString().trim()
        val isRented = cbIsRented.isChecked
        val tenant = edtTenantName.text.toString().trim()
        val phone = edtPhone.text.toString().trim()

        if (name.isEmpty() || priceStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ tên và giá phòng", Toast.LENGTH_SHORT).show()
            return
        }

        val price = priceStr.toDoubleOrNull() ?: 0.0
        val roomId = if (roomIndex != -1) RoomController.getAllRooms()[roomIndex].roomId else System.currentTimeMillis().toString()
        
        val room = Room(roomId, name, price, isRented, tenant, phone)

        if (roomIndex != -1) {
            RoomController.updateRoom(roomIndex, room)
        } else {
            RoomController.addRoom(room)
        }

        finish()
    }
}
