package com.example.rtracker.data.remote

class SyncApi {
}package com.example.rtracker.data.remote

import com.example.rtracker.data.remote.dto.PullRequestDto
import com.example.rtracker.data.remote.dto.PullResponseDto
import retrofit2.http.Body
import retrofit2.http.POST

interface SyncApi {

    @POST("v1/sync/pull")
    suspend fun pull(
        @Body request: PullRequestDto
    ): PullResponseDto
}