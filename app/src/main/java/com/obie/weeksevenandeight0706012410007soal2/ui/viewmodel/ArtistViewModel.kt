package com.obie.weeksevenandeight0706012410007soal2.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.obie.weeksevenandeight0706012410007soal2.data.container.ArtistServerContainer
import com.obie.weeksevenandeight0706012410007soal2.ui.model.AlbumDetail
import com.obie.weeksevenandeight0706012410007soal2.ui.model.ArtistDetailResponse
import com.obie.weeksevenandeight0706012410007soal2.ui.route.AppView
import com.obie.weeksevenandeight0706012410007soal2.ui.uistate.ArtistDataStatusUIState
import com.obie.weeksevenandeight0706012410007soal2.ui.uistate.DetailDataStatusUIState
import kotlinx.coroutines.launch

class ArtistViewModel : ViewModel() {

    private val artistServerRepositories = ArtistServerContainer().ArtistServerRepository

    var artistDataStatus: ArtistDataStatusUIState by mutableStateOf(ArtistDataStatusUIState.Start)
        private set

    var detailDataStatus: DetailDataStatusUIState by mutableStateOf(DetailDataStatusUIState.Start)
        private set

    init {
        getArtistDetail()
    }

    fun getArtistDetail(){
        viewModelScope.launch {
            artistDataStatus = ArtistDataStatusUIState.Loading
            try{
                val responseArtist = artistServerRepositories.searchArtist("John Mayer")
                val responseAlbum = artistServerRepositories.searchAlbum("John Mayer")
                if (responseArtist.isSuccessful && responseAlbum.isSuccessful) {
                    val artistData = responseArtist.body()
                    val albumData = responseAlbum.body()
                    val data = ArtistDetailResponse(
                        artistResponse = artistData!!,
                        albumResponse = albumData!!
                    )
                    artistDataStatus = ArtistDataStatusUIState.Success(data = data)
                } else {
                    artistDataStatus = ArtistDataStatusUIState.Error(errorMessage = "Error. Tidak ada koneksi internet")
                }
            } catch (error: Exception){
                artistDataStatus = ArtistDataStatusUIState.Error(errorMessage = error.message ?: "Unknown Error")
            }
        }
    }

    fun getDetailMenu(id: String, navController: NavController){
        viewModelScope.launch{
            detailDataStatus = DetailDataStatusUIState.Loading
            try{
                val responseDetailAlbum = artistServerRepositories.getAlbumDetail(id)
                val responseTrack = artistServerRepositories.getAlbumTrack(id)
                if (responseDetailAlbum.isSuccessful && responseTrack.isSuccessful) {
                    val detailAlbumData = responseDetailAlbum.body()
                    val trackData = responseTrack.body()

                    if (detailAlbumData != null && trackData != null &&
                        detailAlbumData.album.isNotEmpty()) {
                        val data = AlbumDetail(
                            albumDetailResponse = detailAlbumData,
                            trackResponse = trackData
                        )
                        detailDataStatus = DetailDataStatusUIState.Success(data = data)
                        navController.navigate(AppView.DetailMenu.title)
                    } else {
                        detailDataStatus = DetailDataStatusUIState.Error(errorMessage = "Error. Data album tidak ditemukan.")
                    }
                } else {
                    detailDataStatus = DetailDataStatusUIState.Error(errorMessage = "Error. Tidak ada koneksi internet.")
                }
            } catch(error: Exception){
                detailDataStatus = DetailDataStatusUIState.Error(errorMessage = error.message ?: "Unknown Error")
            }
        }
    }
}