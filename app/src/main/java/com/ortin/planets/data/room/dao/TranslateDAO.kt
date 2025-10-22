package com.ortin.planets.data.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ortin.planets.data.room.entity.ApodEntity

@Dao
interface ApodDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertApods(apods: List<ApodEntity>)

    @Delete
    suspend fun deleteApod(translateEntity: ApodEntity)

    @Query("SELECT * FROM apod_table ORDER BY date DESC LIMIT :limit OFFSET :offset")
    suspend fun getApodPage(limit: Int, offset: Int): List<ApodEntity>
}
