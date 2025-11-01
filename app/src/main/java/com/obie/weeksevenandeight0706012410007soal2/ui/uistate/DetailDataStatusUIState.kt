package com.obie.weeksevenandeight0706012410007soal2.ui.uistate

import com.obie.weeksevenandeight0706012410007soal2.ui.model.AlbumDetail
import com.obie.weeksevenandeight0706012410007soal2.ui.model.ArtistDetailResponse

sealed interface DetailDataStatusUIState {
    object Start: DetailDataStatusUIState
    object Loading: DetailDataStatusUIState
    data class Success(val data: AlbumDetail) : DetailDataStatusUIState
    data class Error(val errorMessage: String) : DetailDataStatusUIState
}