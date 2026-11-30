package com.example.campsitereservationapp.campsite

import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.campsitereservationapp.service.CampsiteService
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch

/*
 * ViewModel behind campsite registration: validates the form and saves the new campsite through
 * CampsiteService, keeping the result across rotation.
 *
 * Outstanding issues: none known.
 */

/**
 * Keeps an in-progress campsite registration alive across rotation and screen changes.
 *
 * @property saving Whether the campsite is being saved; the wizard disables its buttons meanwhile.
 * @property error Latest displayable save or validation error, or an empty string when there is none.
 * @property createdId ID of the campsite once it has been saved, or null before that.
 */
class CampsiteRegistrationViewModel : ViewModel() {
    var saving by mutableStateOf(false)
        private set
    var error by mutableStateOf("")
        private set
    var createdId by mutableStateOf<String?>(null)
        private set
    private val service = CampsiteService()
    private var registrationId = service.newCampsiteId()

    /** Clears the previous result and prepares a new registration ID. */
    fun reset() {
        if (saving) return
        error = ""
        createdId = null
        registrationId = service.newCampsiteId()
    }

    /**
     * Checks the form and saves the new campsite.
     *
     * @param form The campsite information entered by the user.
     */
    fun create(form: CampsiteForm) {
        if (saving || createdId != null) return
        if ((0..3).any { form.errors(it).isNotEmpty() }) {
            error = "Please correct the required fields."
            return
        }
        saving = true
        error = ""
        viewModelScope.launch {
            try {
                createdId = service.addCampsite(form.createCampsiteData(), form.photos.map(Uri::parse), registrationId)
            } catch (_: Exception) {
                coroutineContext.ensureActive() // A cancelled screen is not a save error.
                error = "Could not create campsite. Check your connection and try again."
            } finally {
                saving = false
            }
        }
    }
}
