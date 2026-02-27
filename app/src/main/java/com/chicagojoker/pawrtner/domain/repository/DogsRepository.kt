package com.chicagojoker.pawrtner.domain.repository

import com.chicagojoker.pawrtner.domain.model.DogListItem

interface DogsRepository{
    suspend fun searchList(name: String, offset: Int = 0): List<DogListItem>
}