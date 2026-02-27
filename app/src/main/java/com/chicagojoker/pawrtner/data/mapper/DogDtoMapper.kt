package com.chicagojoker.pawrtner.data.mapper

import com.chicagojoker.pawrtner.data.dto.DogDto
import com.chicagojoker.pawrtner.domain.model.DogListItem

fun DogDto.toListItem(): DogListItem = DogListItem (
    name = name ?:  "Unknown",
    imageUrl = imageLink
)

fun List<DogDto>.toListItems(): List<DogListItem> = map { it.toListItem() }
