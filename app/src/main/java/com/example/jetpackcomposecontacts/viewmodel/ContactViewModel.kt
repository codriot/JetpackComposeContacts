package com.example.jetpackcomposecontacts.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.jetpackcomposecontacts.data.Contact
import com.example.jetpackcomposecontacts.data.ContactRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class ContactsUiState(
    val contacts: List<Contact> = emptyList(),
    val groupedContacts: Map<Char, List<Contact>> = emptyMap(),
    val searchQuery: String = "",
    val searchHistory: List<String> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class ContactViewModel(
    private val repository: ContactRepository
) : ViewModel() {
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()
    
    private val _uiState = MutableStateFlow(ContactsUiState())
    val uiState = _uiState.asStateFlow()
    
    init {
        loadContacts()
    }
    
    private fun loadContacts() {
        viewModelScope.launch {
            _searchQuery.flatMapLatest { query ->
                if (query.isBlank()) {
                    repository.allContacts
                } else {
                    repository.searchContacts(query)
                }
            }.catch { e ->
                _uiState.update { it.copy(errorMessage = e.message) }
            }.collect { contacts ->
                _uiState.update {
                    it.copy(
                        contacts = contacts,
                        groupedContacts = groupContactsByFirstLetter(contacts),
                        searchQuery = _searchQuery.value,
                        isLoading = false
                    )
                }
            }
        }
    }
    
    private fun groupContactsByFirstLetter(contacts: List<Contact>): Map<Char, List<Contact>> {
        return contacts
            .sortedBy { it.firstName.lowercase() }
            .groupBy { 
                it.firstName.firstOrNull()?.uppercaseChar() ?: '#' 
            }
            .toSortedMap()
    }
    
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        if (query.isNotBlank()) {
            addToSearchHistory(query)
        }
    }
    
    fun clearSearchQuery() {
        _searchQuery.value = ""
    }
    
    private fun addToSearchHistory(query: String) {
        val currentHistory = _uiState.value.searchHistory.toMutableList()
        if (!currentHistory.contains(query)) {
            currentHistory.add(0, query)
            if (currentHistory.size > 10) {
                currentHistory.removeLast()
            }
            _uiState.update { it.copy(searchHistory = currentHistory) }
        }
    }
    
    fun clearSearchHistory() {
        _uiState.update { it.copy(searchHistory = emptyList()) }
    }
    
    suspend fun getContactById(contactId: Long): Contact? {
        return repository.getContactById(contactId)
    }
    
    fun insertContact(contact: Contact, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            try {
                repository.insertContact(contact)
                onSuccess()
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = e.message) }
            }
        }
    }
    
    fun updateContact(contact: Contact, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            try {
                repository.updateContact(contact)
                onSuccess()
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = e.message) }
            }
        }
    }
    
    fun deleteContact(contact: Contact, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            try {
                repository.deleteContact(contact)
                onSuccess()
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = e.message) }
            }
        }
    }
    
    fun updateDeviceContactStatus(contactId: Long, isInDevice: Boolean) {
        viewModelScope.launch {
            repository.updateDeviceContactStatus(contactId, isInDevice)
        }
    }
    
    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}

class ContactViewModelFactory(
    private val repository: ContactRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ContactViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ContactViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
