package com.ed.testapplication.feature.userdetails

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ed.testapplication.domain.model.User
import com.ed.testapplication.domain.usecase.GetUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

@HiltViewModel
class UserDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getUser: GetUserUseCase
) : ViewModel() {

    var user by mutableStateOf<User?>(null)
        private set

    init {
        val id = savedStateHandle.get<Long>("id")!!
        viewModelScope.launch {
            user = getUser(id)
        }
    }
}
