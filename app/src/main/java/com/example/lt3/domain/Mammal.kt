package com.example.lt3.domain

open class Mammal(
    name: String,
    species: String,
    age: Int,
    gender: Gender,
    diet: Diet
) : Animal(name, species, age, gender, isAerobic = true, diet), Feeding {
    override fun feed()
    {
        if (gender == Gender.FEMALE)
            println(".Mammal $species feeds its' offsprings.")
        else
            println(".Mammal $species can't feed its' offsprings.")
    }
}

