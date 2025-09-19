package com.amit.recyclerviewpagination.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.amit.recyclerviewpagination.data.paging.UserPagingSource
import com.amit.recyclerviewpagination.data.remote.ApiService
import com.amit.recyclerviewpagination.data.request.User
import com.amit.recyclerviewpagination.domain.respository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : UserRepository{
    override fun getUser(): Pager<Int, User> {
        return Pager(
            config = PagingConfig(pageSize = 6, enablePlaceholders = false),
            pagingSourceFactory = { UserPagingSource(apiService)}
        )
    }
}