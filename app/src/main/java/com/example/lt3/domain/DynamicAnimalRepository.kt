package com.example.lt3.domain
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class DynamicAnimalRepository(
    var currentId: Int = 0,
    val animalMap: MutableMap<Int, Animal> = mutableMapOf()
    ) {
    private val _animals = MutableStateFlow(animalMap.toList())
    val animals: StateFlow<List<Pair<Int, Animal>>> = _animals.asStateFlow()
    fun add(item: Animal) {
        animalMap[currentId] = item
        currentId++
        _animals.update { animalMap.toList() }
    }

    fun remove(id: Int) {
        animalMap.remove(id)
        _animals.update { animalMap.toList() }
    }

    fun getById(id: Int): Animal? {
        return animalMap[id]
    }

}