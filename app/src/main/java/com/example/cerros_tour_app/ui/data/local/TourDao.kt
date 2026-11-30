package com.example.cerros_tour_app.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TourDao {

    @Query("SELECT * FROM tours ORDER BY id ASC")
    fun getAllTours(): Flow<List<TourEntity>>

    @Query("SELECT * FROM tours WHERE isFavorite = 1 ORDER BY id ASC")
    fun getFavorites(): Flow<List<TourEntity>>

    @Query("SELECT * FROM tours WHERE id = :tourId")
    suspend fun getTourById(tourId: Int): TourEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTours(tours: List<TourEntity>)

    @Query("UPDATE tours SET isFavorite = :favorite WHERE id = :tourId")
    suspend fun updateFavorite(tourId: Int, favorite: Boolean)

    @Query("SELECT COUNT(*) FROM tours")
    suspend fun getTourCount(): Int
}
//Flow permite observar los datos de la base de datos.
//Así se puede actualizar la interfaz sin tener que recargar manualmente la pantalla.