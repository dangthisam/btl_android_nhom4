package com.example.curd_phongtro.model

data class Room(val id : String,
                var name: String,
                var price: Double,
                var status: RoomStatus,
                var tenant: String,
                var tenantPhoneNumber: String)
