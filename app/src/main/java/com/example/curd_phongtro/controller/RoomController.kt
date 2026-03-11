package com.example.curd_phongtro.controller

import com.example.curd_phongtro.model.Room

object RoomController {
    private val roomList = mutableListOf<Room>()

    fun getAllRooms(): List<Room> = roomList

    fun addRoom(room: Room) {
        roomList.add(room)
    }

    fun updateRoom(index: Int, room: Room) {
        if (index in roomList.indices) {
            roomList[index] = room
        }
    }

    fun deleteRoom(index: Int) {
        if (index in roomList.indices) {
            roomList.removeAt(index)
        }
    }
}
