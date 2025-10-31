package com.example.lt3.domain

class Artiodactyl(
    name: String,
    species: String,
    age: Int,
    gender: Gender
) : Mammal(name, species, age, gender, diet = Diet.HERBIVORE) {

}