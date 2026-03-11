package com.example.curd_phongtro.model

data class Room(
    val roomId: String,
    var roomName: String,
    var price: Double,
    var isRented: Boolean = false,
    var tenantName: String = "",
    var phone: String = ""
)
