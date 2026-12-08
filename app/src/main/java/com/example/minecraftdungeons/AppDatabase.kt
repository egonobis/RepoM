package com.example.minecraftdungeons

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Database(entities = [SavedData::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun savedDataDao(): SavedDataDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: buildDatabase(context).also { INSTANCE = it }
            }
        }

        private fun buildDatabase(context: Context) = Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "minecraft_dungeons_db"
        ).build()
    }
}

@Dao
interface SavedDataDao {
    @Insert
    suspend fun insert(data: SavedData)

    @Query("SELECT * FROM saved_data")
    fun getAll(): Flow<List<SavedData>>

    @Query("SELECT * FROM saved_data WHERE id = 1")
    fun getById(): Flow<SavedData?>
}
