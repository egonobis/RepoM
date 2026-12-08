package com.example.minecraftdungeons

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_data")
data class SavedData(
    @PrimaryKey val id: Int = 1,
    var gold: Int = 0,
    var level: Int = 1,
    var progress: Int = 0,
    var towerCompleted: Boolean = false
)