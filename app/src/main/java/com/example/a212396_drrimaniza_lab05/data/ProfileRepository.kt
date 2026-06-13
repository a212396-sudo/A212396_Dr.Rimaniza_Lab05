package com.example.a212396_drrimaniza_lab05.data

class ProfileRepository(
    private val profileDao: ProfileDao
) {

    val profile = profileDao.getProfile()

    suspend fun saveProfile(
        profile: ProfileEntity
    ) {
        profileDao.saveProfile(profile)
    }
}