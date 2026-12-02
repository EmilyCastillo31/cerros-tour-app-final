
package com.example.cerros_tour_app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.cerros_tour_app.ui.data.local.ReservationDao
import com.example.cerros_tour_app.ui.data.local.ReservationEntity

@Database(
    entities = [TourEntity::class, ReservationEntity::class],
    version = 2,
    exportSchema = false
)
@TypeConverters(TourConverters::class)
abstract class TourDatabase : RoomDatabase() {

    abstract fun tourDao(): TourDao

    abstract fun reservationDao(): ReservationDao

    companion object {

        @Volatile
        private var INSTANCE: TourDatabase? = null

        fun getDatabase(context: Context): TourDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TourDatabase::class.java,
                    "cerros_tour_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
