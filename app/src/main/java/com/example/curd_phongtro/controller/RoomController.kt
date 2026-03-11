package com.example.curd_phongtro.controller

import com.example.curd_phongtro.model.Room

interface RoomController {
    fun addRoom(room: Room)
    fun removeRoom(room: Room)
    fun updateRoom(room: Room)
    fun getAllRooms(): List<Room>
}
class RoomControllerImpl : RoomController {
    private var rooms = mutableListOf<Room>()
    override fun addRoom(room: Room){
        rooms.add(room)
    }

    override fun removeRoom(room: Room) {
        TODO("Not yet implemented")
    }

    override fun updateRoom(room: Room) {
        TODO("Not yet implemented")
    }

    override fun getAllRooms(): List<Room> {
        TODO("Not yet implemented")
    }

}