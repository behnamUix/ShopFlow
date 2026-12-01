package com.behnamuix.shopflow.core.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

data class UserData(
    val isLoggedIn: Boolean = false,
    val phone: String = "",
    val name: String = "",
    val gender: String = "مرد",
    val imageUri: String = ""
)

@Singleton
class UserPreferencesRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private object PreferencesKeys {
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val USER_PHONE = stringPreferencesKey("user_phone")
        val USER_NAME = stringPreferencesKey("user_name")
        val USER_GENDER = stringPreferencesKey("user_gender")
        val USER_IMAGE_URI = stringPreferencesKey("user_image_uri")
    }

    val userData: Flow<UserData> = context.dataStore.data.map { preferences ->
        UserData(
            isLoggedIn = preferences[PreferencesKeys.IS_LOGGED_IN] ?: false,
            phone = preferences[PreferencesKeys.USER_PHONE] ?: "",
            name = preferences[PreferencesKeys.USER_NAME] ?: "",
            gender = preferences[PreferencesKeys.USER_GENDER] ?: "مرد",
            imageUri = preferences[PreferencesKeys.USER_IMAGE_URI] ?: ""
        )
    }

    suspend fun saveUserData(
        phone: String,
        name: String,
        gender: String,
        imageUri: String
    ) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.IS_LOGGED_IN] = true
            preferences[PreferencesKeys.USER_PHONE] = phone
            preferences[PreferencesKeys.USER_NAME] = name
            preferences[PreferencesKeys.USER_GENDER] = gender
            preferences[PreferencesKeys.USER_IMAGE_URI] = imageUri
        }
    }

    suspend fun updateProfile(
        name: String,
        gender: String,
        imageUri: String
    ) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.USER_NAME] = name
            preferences[PreferencesKeys.USER_GENDER] = gender
            preferences[PreferencesKeys.USER_IMAGE_URI] = imageUri
        }
    }

    suspend fun logout() {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.IS_LOGGED_IN] = false
            preferences[PreferencesKeys.USER_PHONE] = ""
            preferences[PreferencesKeys.USER_NAME] = ""
            preferences[PreferencesKeys.USER_GENDER] = "مرد"
            preferences[PreferencesKeys.USER_IMAGE_URI] = ""
        }
    }
}
