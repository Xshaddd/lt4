package com.example.lt3.domain

class AnimalRepository (
    var currentId: Int = 0,
    var animalMap: MutableMap<Int, Animal> = mutableMapOf()
)
    : Repository<Animal> {
    override fun add(item: Animal) {
        animalMap[currentId] = item
        currentId++
    }

    override fun remove(id: Int) {
        animalMap.remove(id)
    }

    override fun getById(id: Int): Animal? {
        return animalMap[id]
    }

    override fun listAll(): List<Animal> {
        return animalMap.values.toList()
    }

}