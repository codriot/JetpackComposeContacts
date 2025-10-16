package com.example.jetpackcomposecontacts

import android.app.Application
import com.example.jetpackcomposecontacts.data.ContactDatabase
import com.example.jetpackcomposecontacts.data.ContactRepository

class ContactsApplication : Application() {
    
    val database by lazy { ContactDatabase.getDatabase(this) }
    val repository by lazy { ContactRepository(database.contactDao()) }
}
