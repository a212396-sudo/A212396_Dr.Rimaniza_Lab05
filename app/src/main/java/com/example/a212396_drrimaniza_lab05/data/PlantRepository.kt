package com.example.a212396_drrimaniza_lab05.data

class PlantRepository(
    private val plantDao: PlantDao
) {

    val allPlants = plantDao.getAllPlants()

    suspend fun insertPlants(plants: List<PlantEntity>) {
        plantDao.insertPlants(plants)
    }

    suspend fun updatePlant(plant: PlantEntity) {
        plantDao.updatePlant(plant)
    }

    suspend fun deletePlant(plant: PlantEntity) {
        plantDao.deletePlant(plant)
    }


    suspend fun updateDescription(id: Int, desc: String) {
        plantDao.updateDescription(id, desc)
    }

}