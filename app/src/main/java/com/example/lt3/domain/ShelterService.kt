package com.example.lt3.domain

object ShelterService {
    var repository = DynamicAnimalRepository()

    fun AddRecord (
        name: String?,
        species: String?,
        age: Int?,
        gender: Gender?,
        isAerobic: Boolean?,
        diet: Diet
    ) {
        repository.add(Animal(name, species, age, gender, isAerobic, diet))
    }

    fun RemoveRecord (id: Int) {
        repository.remove(id)
    }


}