package com.example.lt3.domain

open class Animal(
    val name: String? = null,
    val species: String? = null,
    var age: Int? = null,
    var gender: Gender? = null,
    val isAerobic: Boolean? = null,
    val diet: Diet? = null
) {
    init {
        age?.let {
            if (age!! < 0) throw IllegalArgumentException("Age can't be negative.")
        }

    }
}