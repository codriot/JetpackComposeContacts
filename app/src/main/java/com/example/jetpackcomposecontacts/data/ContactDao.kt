package com.example.jetpackcomposecontacts.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ContactDao {
    
    @Query("SELECT * FROM contacts ORDER BY firstName ASC, lastName ASC")
    fun getAllContacts(): Flow<List<Contact>>
    
    @Query("SELECT * FROM contacts WHERE id = :contactId")
    suspend fun getContactById(contactId: Long): Contact?
    
    @Query("""
        SELECT * FROM contacts 
        WHERE LOWER(firstName || ' ' || lastName) LIKE '%' || LOWER(:query) || '%' 
        OR LOWER(phoneNumber) LIKE '%' || LOWER(:query) || '%'
        ORDER BY firstName ASC, lastName ASC
    """)
    fun searchContacts(query: String): Flow<List<Contact>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContact(contact: Contact): Long
    
    @Update
    suspend fun updateContact(contact: Contact)
    
    @Delete
    suspend fun deleteContact(contact: Contact)
    
    @Query("DELETE FROM contacts WHERE id = :contactId")
    suspend fun deleteContactById(contactId: Long)
    
    @Query("UPDATE contacts SET isInDeviceContacts = :isInDevice WHERE id = :contactId")
    suspend fun updateDeviceContactStatus(contactId: Long, isInDevice: Boolean)
}
