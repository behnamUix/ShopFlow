package com.behnamuix.shopflow.features.profile.presentation

import com.behnamuix.shopflow.core.datastore.UserData

object ProfileContract {

    enum class AuthStep {
        PHONE_INPUT,
        OTP_VERIFICATION,
        PROFILE_SETUP
    }

    data class State(
        val userData: UserData = UserData(),
        val authStep: AuthStep = AuthStep.PHONE_INPUT,
        val inputPhone: String = "",
        val inputOtp: String = "",
        val inputName: String = "",
        val inputGender: String = "مرد",
        val inputImageUri: String = "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=400",
        val phoneError: String? = null,
        val otpError: String? = null,
        val nameError: String? = null,
        val showAboutUsDialog: Boolean = false,
        val showSettingsDialog: Boolean = false,
        val showEditProfileDialog: Boolean = false,
        val isLoading: Boolean = false
    )

    sealed interface Action {
        data class UpdatePhoneInput(val phone: String) : Action
        data class UpdateOtpInput(val otp: String) : Action
        data class UpdateNameInput(val name: String) : Action
        data class SelectGender(val gender: String) : Action
        data class SelectImageUri(val imageUri: String) : Action

        data object RequestOtp : Action
        data object VerifyOtp : Action
        data object CompleteRegistration : Action
        data object CancelAuth : Action
        data object Logout : Action

        data class SaveProfileEdit(val name: String, val gender: String, val imageUri: String) : Action

        data class ToggleAboutUsDialog(val show: Boolean) : Action
        data class ToggleSettingsDialog(val show: Boolean) : Action
        data class ToggleEditProfileDialog(val show: Boolean) : Action
    }
}
