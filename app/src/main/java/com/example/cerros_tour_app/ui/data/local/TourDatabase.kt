package com.example.cerros_tour_app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [TourEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(TourConverters::class)
abstract class TourDatabase : RoomDatabase() {

    abstract fun tourDao(): TourDao //permite acceder a las funciones que creamos en el DAO.

    companion object {

        @Volatile
        private var INSTANCE: TourDatabase? = null

        fun getDatabase(context: Context): TourDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TourDatabase::class.java,
                    "cerros_tour_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}