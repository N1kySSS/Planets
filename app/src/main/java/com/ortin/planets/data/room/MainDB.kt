package com.ortin.planets.data.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.ortin.planets.data.room.dao.ApodDAO
import com.ortin.planets.data.room.entity.ApodEntity

@Database(
    entities = [ApodEntity::class],
    version = 1
)
abstract class MainDB: RoomDatabase() {
    abstract val apodDAO: ApodDAO

    companion object {
        fun createDB(context: Context): MainDB {
            return Room.databaseBuilder(
                context = context,
                klass = MainDB::class.java,
                name = "main.db"
            ).build()
        }
    }
}
