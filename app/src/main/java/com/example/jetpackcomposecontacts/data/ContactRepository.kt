package com.example.jetpackcomposecontacts.data

import kotlinx.coroutines.flow.Flow

class ContactRepository(private val contactDao: ContactDao) {
    
    val allContacts: Flow<List<Contact>> = contactDao.getAllContacts()
    
    fun searchContacts(query: String): Flow<List<Contact>> {
        return contactDao.searchContacts(query)
    }
    
    suspend fun getContactById(contactId: Long): Contact? {
        return contactDao.getContactById(contactId)
    }
    
    suspend fun insertContact(contact: Contact): Long {
        return contactDao.insertContact(contact)
    }
    
    suspend fun updateContact(contact: Contact) {
        contactDao.updateContact(contact.copy(updatedAt = System.currentTimeMillis()))
    }
    
    suspend fun deleteContact(contact: Contact) {
        contactDao.deleteContact(contact)
    }
    
    suspend fun deleteContactById(contactId: Long) {
        contactDao.deleteContactById(contactId)
    }
    
    suspend fun updateDeviceContactStatus(contactId: Long, isInDevice: Boolean) {
        contactDao.updateDeviceContactStatus(contactId, isInDevice)
    }
}
