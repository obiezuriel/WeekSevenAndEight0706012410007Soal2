package com.obie.weeksevenandeight0706012410007soal2.ui.uistate

import com.obie.weeksevenandeight0706012410007soal2.ui.model.ArtistDetailResponse
import com.obie.weeksevenandeight0706012410007soal2.ui.model.ArtistResponse

sealed interface ArtistDataStatusUIState {
    object Start: ArtistDataStatusUIState
    object Loading: ArtistDataStatusUIState
    data class Success(val data: ArtistDetailResponse) : ArtistDataStatusUIState
    data class Error(val errorMessage: String) : ArtistDataStatusUIState
}