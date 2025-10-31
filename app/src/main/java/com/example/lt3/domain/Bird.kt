package com.example.lt3.domain

class Bird(
    name: String,
    species: String,
    age: Int,
    gender: Gender,
    diet: Diet
) : Animal(name, species, age, gender, isAerobic = true, diet), Feeding {
    override fun feed() {
        when (diet) {
            Diet.CARNIVORE -> println(".Bird $species found some prey and fed them to the offspring")
            Diet.HERBIVORE -> println(".Bird $species found some berries and fed them to the offspring")
            Diet.OMNIVORE -> println(".Bird $species found something and fed it to the offspring")
            null -> println("unspecified")
        }

    }
}