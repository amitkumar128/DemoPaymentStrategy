package com.amit.recyclerviewpagination.domain.usecase

import androidx.paging.PagingData
import com.amit.recyclerviewpagination.data.request.User
import com.amit.recyclerviewpagination.domain.respository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val repository: UserRepository
) {

    operator fun invoke(): Flow<PagingData<User>>{
        return repository.getUser().flow
    }
}