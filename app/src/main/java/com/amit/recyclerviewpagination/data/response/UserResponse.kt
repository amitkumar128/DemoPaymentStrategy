package com.amit.recyclerviewpagination.data.response

import com.amit.recyclerviewpagination.data.request.User

data class UserResponse(
    val page: Int,
    val per_page: Int,
    val total: Int,
    val total_pages: Int,
    val data: List<User>   // 👈 this must be List<User>
)

