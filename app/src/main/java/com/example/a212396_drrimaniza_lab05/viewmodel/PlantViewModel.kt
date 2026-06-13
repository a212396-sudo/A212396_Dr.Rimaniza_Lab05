package com.example.a212396_drrimaniza_lab05.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a212396_drrimaniza_lab05.data.PlantEntity
import com.example.a212396_drrimaniza_lab05.data.PlantRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PlantViewModel(
    private val repository: PlantRepository
) : ViewModel() {

    val plants = repository.allPlants
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addPlant(
        id: Int,
        name: String,
        scientificName: String,
        plantType: String,
        leafType: String,
        flowerType: String,
        fruitType: String,
        habitat: String
    ) {

        viewModelScope.launch {

            repository.insertPlants(
                listOf(
                    PlantEntity(
                        id = id,
                        name = name,
                        scientificName = scientificName,
                        plantType = plantType,
                        leafType = leafType,
                        flowerType = flowerType,
                        fruitType = fruitType,
                        habitat = habitat
                    )
                )
            )
        }
    }

    fun updatePlant(
        plant: PlantEntity
    ) {
        viewModelScope.launch {
            repository.updatePlant(plant)
        }
    }

    fun deletePlant(
        plant: PlantEntity
    ) {
        viewModelScope.launch {
            repository.deletePlant(plant)
        }
    }


    fun updateDescription(plantId: Int, newDesc: String) {
        viewModelScope.launch {
            repository.updateDescription(plantId, newDesc)
        }
    }
}