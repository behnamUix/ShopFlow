package com.behnamuix.shopflow.features.profile.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.behnamuix.shopflow.core.datastore.UserPreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileContract.State())
    val state: StateFlow<ProfileContract.State> = _state.asStateFlow()

    init {
        observeUserData()
    }

    private fun observeUserData() {
        viewModelScope.launch {
            userPreferencesRepository.userData.collect { userData ->
                _state.value = _state.value.copy(
                    userData = userData,
                    inputPhone = if (userData.phone.isNotEmpty()) userData.phone else _state.value.inputPhone,
                    inputName = if (userData.name.isNotEmpty()) userData.name else _state.value.inputName,
                    inputGender = if (userData.gender.isNotEmpty()) userData.gender else "مرد",
                    inputImageUri = if (userData.imageUri.isNotEmpty()) userData.imageUri else _state.value.inputImageUri
                )
            }
        }
    }

    fun onAction(action: ProfileContract.Action) {
        when (action) {
            is ProfileContract.Action.UpdatePhoneInput -> {
                _state.value = _state.value.copy(inputPhone = action.phone, phoneError = null)
            }
            is ProfileContract.Action.UpdateOtpInput -> {
                _state.value = _state.value.copy(inputOtp = action.otp, otpError = null)
            }
            is ProfileContract.Action.UpdateNameInput -> {
                _state.value = _state.value.copy(inputName = action.name, nameError = null)
            }
            is ProfileContract.Action.SelectGender -> {
                _state.value = _state.value.copy(inputGender = action.gender)
            }
            is ProfileContract.Action.SelectImageUri -> {
                _state.value = _state.value.copy(inputImageUri = action.imageUri)
            }
            is ProfileContract.Action.RequestOtp -> {
                val phone = _state.value.inputPhone.trim()
                if (phone.length < 10) {
                    _state.value = _state.value.copy(phoneError = "لطفاً شماره تلفن معتبر وارد کنید (مثلا ۰۹۱۲۳۴۵۶۷۸۹)")
                } else {
                    _state.value = _state.value.copy(
                        authStep = ProfileContract.AuthStep.OTP_VERIFICATION,
                        phoneError = null
                    )
                }
            }
            is ProfileContract.Action.VerifyOtp -> {
                val otp = _state.value.inputOtp.trim()
                if (otp.length >= 4) {
                    _state.value = _state.value.copy(
                        authStep = ProfileContract.AuthStep.PROFILE_SETUP,
                        otpError = null
                    )
                } else {
                    _state.value = _state.value.copy(otpError = "کد تایید ۴ رقمی است (کد تستی: ۱۲۳۴)")
                }
            }
            is ProfileContract.Action.CompleteRegistration -> {
                val name = _state.value.inputName.trim()
                if (name.isEmpty()) {
                    _state.value = _state.value.copy(nameError = "لطفاً نام و نام خانوادگی خود را وارد کنید")
                } else {
                    viewModelScope.launch {
                        userPreferencesRepository.saveUserData(
                            phone = _state.value.inputPhone,
                            name = name,
                            gender = _state.value.inputGender,
                            imageUri = _state.value.inputImageUri.ifEmpty {
                                if (_state.value.inputGender == "زن") {
                                    "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=400"
                                } else {
                                    "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=400"
                                }
                            }
                        )
                    }
                }
            }
            is ProfileContract.Action.CancelAuth -> {
                _state.value = _state.value.copy(
                    authStep = ProfileContract.AuthStep.PHONE_INPUT,
                    inputOtp = "",
                    phoneError = null,
                    otpError = null
                )
            }
            is ProfileContract.Action.Logout -> {
                viewModelScope.launch {
                    userPreferencesRepository.logout()
                    _state.value = ProfileContract.State()
                }
            }
            is ProfileContract.Action.SaveProfileEdit -> {
                viewModelScope.launch {
                    userPreferencesRepository.updateProfile(
                        name = action.name,
                        gender = action.gender,
                        imageUri = action.imageUri
                    )
                    _state.value = _state.value.copy(showEditProfileDialog = false)
                }
            }
            is ProfileContract.Action.ToggleAboutUsDialog -> {
                _state.value = _state.value.copy(showAboutUsDialog = action.show)
            }
            is ProfileContract.Action.ToggleSettingsDialog -> {
                _state.value = _state.value.copy(showSettingsDialog = action.show)
            }
            is ProfileContract.Action.ToggleEditProfileDialog -> {
                _state.value = _state.value.copy(showEditProfileDialog = action.show)
            }
        }
    }
}
