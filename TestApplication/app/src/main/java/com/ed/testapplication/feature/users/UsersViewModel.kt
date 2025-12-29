package com.ed.testapplication.feature.users

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ed.testapplication.domain.model.User
import com.ed.testapplication.domain.usecase.SearchUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import androidx.compose.runtime.setValue

@HiltViewModel
class UsersViewModel @Inject constructor(
    private val searchUsers: SearchUsersUseCase
) : ViewModel() {

    var users by mutableStateOf<List<User>>(emptyList())
        private set

    fun search(name: String) {
        if (name.isBlank()) return

        viewModelScope.launch {
            try {
                users = searchUsers(name)
            } catch (e: Exception) {
                users = emptyList()
            }
        }
    }

}