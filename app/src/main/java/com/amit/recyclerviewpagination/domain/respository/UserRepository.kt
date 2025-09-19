package com.amit.recyclerviewpagination.domain.respository

import androidx.paging.Pager
import com.amit.recyclerviewpagination.data.request.User

interface UserRepository {
    fun getUser(): Pager<Int, User>
}