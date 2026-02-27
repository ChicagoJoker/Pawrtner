package com.chicagojoker.pawrtner.data.repositoryimpl
import com.chicagojoker.pawrtner.data.mapper.toListItems
import com.chicagojoker.pawrtner.data.remote.api.DogsApi
import com.chicagojoker.pawrtner.domain.model.DogListItem
import com.chicagojoker.pawrtner.domain.repository.DogsRepository
import javax.inject.Inject

class DogsRepositoryImpl @Inject constructor(
    private val api: DogsApi
) : DogsRepository {
    override suspend fun searchList(name: String, offset: Int): List<DogListItem> {
        val dtos = api.getDogs(name = name, offset = offset)
        return dtos.toListItems()
    }
}