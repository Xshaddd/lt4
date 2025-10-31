package com.example.lt3.domain

interface Repository<T> {
    fun add(item: T)
    fun remove(id: Int)
    fun getById(id: Int): T?
    fun listAll(): List<T>
}