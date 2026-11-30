
package com.example.cerros_tour_app.data.repository

import android.util.Log
import com.example.cerros_tour_app.data.Tour
import com.example.cerros_tour_app.data.local.TourDao
import com.example.cerros_tour_app.data.local.TourEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TourRepository(
    private val tourDao: TourDao
) {

    val tours: Flow<List<Tour>> = tourDao.getAllTours().map { tours ->
        tours.map { it.toTour() }
    }//Aqui convertimos cada elemento de la lista mediante toTour, ya que Room trabaja con TourEntity, mientras que las pantallas trabajan con Tour

    val favorites: Flow<List<Tour>> = tourDao.getFavorites().map { tours ->
        tours.map { it.toTour() }
    }

    suspend fun initializeTours(initialTours: List<Tour>) {
        try {
            val cantidadAntes = tourDao.getTourCount()

            Log.d("CERROS_INIT", "Tours antes: $cantidadAntes")
            Log.d("CERROS_INIT", "Tours recibidos: ${initialTours.size}")

            if (cantidadAntes == 0) {
                val tourEntities = initialTours.map { it.toTourEntity() }

                tourDao.insertTours(tourEntities)

                val cantidadDespues = tourDao.getTourCount()

                Log.d("CERROS_INIT", "Tours después: $cantidadDespues")
            }
        } catch (e: Exception) {
            Log.e("CERROS_INIT", "Error guardando los tours", e)
        }
    }

    suspend fun getTourById(tourId: Int): Tour? {
        return tourDao.getTourById(tourId)?.toTour()
    } //busca un destino específico utilizando su identificador

    suspend fun updateFavorite(tourId: Int, favorite: Boolean) {
        tourDao.updateFavorite(tourId, favorite)
    }//Actualiza un favorito en las interfaces, pero el DAO sigue actualizando la bd

    private fun TourEntity.toTour(): Tour {
        return Tour(
            id = id,
            name = name,
            description = description,
            detailedDescription = detailedDescription,
            image = image,
            gallery = gallery,
            pointsOfInterest = pointsOfInterest,
            isFavorite = isFavorite
        )
    }
    private fun Tour.toTourEntity(): TourEntity {
        return TourEntity(
            id = id,
            name = name,
            description = description,
            detailedDescription = detailedDescription,
            image = image,
            gallery = gallery,
            pointsOfInterest = pointsOfInterest,
            isFavorite = isFavorite
        )
    }
}
//Aqui se crea una función llamada toTour que se puede utilizar sobre objetos de tipo TourEntity y que devuelve un objeto de tipo Tour
//Una funcion de extension no modifica el objeto original ni guarda nada en la bd, solamente realiza la conversión.