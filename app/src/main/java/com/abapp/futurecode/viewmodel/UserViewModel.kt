package com.abapp.futurecode.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abapp.futurecode.data.UserRepository
import com.abapp.futurecode.data.room.UserEntity
import com.abapp.futurecode.ui.state.UserUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject



@HiltViewModel
class UserViewModel @Inject constructor(
    private val repository: UserRepository
) : ViewModel() {



    //data


    //query flow
    private val queryFlow = MutableStateFlow("")

    //ui state
    private val _uiState = MutableStateFlow(UserUiState())
    val uiState: StateFlow<UserUiState> = _uiState.asStateFlow()




    //user list
    @OptIn(ExperimentalCoroutinesApi::class)
    val users: StateFlow<List<UserEntity>> = queryFlow
        .flatMapLatest { query -> repository.getUsers(query) }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())





    //get list fo user as collect
    init {
        viewModelScope.launch {
            users.collect { list ->
                _uiState.update { it.copy(users = list) }
            }
        }
    }




    //refresh list - from server
    fun refresh() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {

                //get list
                val online = repository.refreshUsers()

                //update
                _uiState.update { it.copy(isOffline = !online) }



            } catch (_: Exception) {

                //update list
                _uiState.update {
                    it.copy(
                        isOffline = true,
                        errorMessage = "Unable to load users. Showing offline data."
                    )
                }
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }




    //set query
    fun setQuery(query: String) {
        queryFlow.value = query
        _uiState.update { it.copy(query = query) }
    }


}