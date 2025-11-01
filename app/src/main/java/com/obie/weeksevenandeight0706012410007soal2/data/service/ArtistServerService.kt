package com.obie.weeksevenandeight0706012410007soal2.data.service

import com.obie.weeksevenandeight0706012410007soal2.ui.model.AlbumDetailResponse
import com.obie.weeksevenandeight0706012410007soal2.ui.model.AlbumResponse
import com.obie.weeksevenandeight0706012410007soal2.ui.model.ArtistResponse
import com.obie.weeksevenandeight0706012410007soal2.ui.model.TrackResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ArtistServerService {
    @GET("search.php")
    suspend fun searchArtist(
        @Query("s") artistName: String
    ): Response<ArtistResponse>

    @GET("searchalbum.php")
    suspend fun searchAlbum(
        @Query("s") artistName: String
    ): Response<AlbumResponse>

    @GET("album.php")
    suspend fun getAlbumDetail(
        @Query("m") albumId: String
    ): Response<AlbumDetailResponse>

    @GET("track.php")
    suspend fun getAlbumTrack(
        @Query("m") albumId: String
    ): Response<TrackResponse>
}