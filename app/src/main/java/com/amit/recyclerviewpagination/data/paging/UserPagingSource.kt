package com.amit.recyclerviewpagination.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.amit.recyclerviewpagination.data.remote.ApiService
import com.amit.recyclerviewpagination.data.request.User

class UserPagingSource(
    private val apiService: ApiService
) : PagingSource<Int, User>() {

    override fun getRefreshKey(state: PagingState<Int, User>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, User> {
        val page = params.key ?: 1

        return try {
            val response = apiService.getUsers(page)  // ⚡ always returns UserResponse
            val users = response.data ?: emptyList()  // safety if null

            val nextKey = if (page < response.total_pages) page + 1 else null

            LoadResult.Page(
                data = users,
                prevKey = if (page == 1) null else page - 1,
                nextKey = nextKey
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}
