package com.obie.weeksevenandeight0706012410007soal2.data.repository

import com.obie.weeksevenandeight0706012410007soal2.data.service.ArtistServerService
import com.obie.weeksevenandeight0706012410007soal2.ui.model.AlbumDetailResponse
import com.obie.weeksevenandeight0706012410007soal2.ui.model.AlbumResponse
import com.obie.weeksevenandeight0706012410007soal2.ui.model.ArtistResponse
import com.obie.weeksevenandeight0706012410007soal2.ui.model.TrackResponse
import retrofit2.Response

class ArtistServerRepositories(private val service: ArtistServerService) {
    suspend fun searchArtist(artistName: String) : Response<ArtistResponse>{
        return service.searchArtist(artistName)
    }

    suspend fun searchAlbum(artistName: String) : Response<AlbumResponse>{
        return service.searchAlbum(artistName)
    }

    suspend fun getAlbumDetail(albumId: String) : Response<AlbumDetailResponse>{
        return service.getAlbumDetail(albumId)
    }

    suspend fun getAlbumTrack(albumId: String) : Response<TrackResponse>{
        return service.getAlbumTrack(albumId)
    }
}