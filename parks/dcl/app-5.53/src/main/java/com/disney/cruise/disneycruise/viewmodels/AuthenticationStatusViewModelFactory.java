package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.guest.GuestRepository;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AuthenticationStatusViewModelFactory implements ViewModelProvider.Factory {
    private final GuestData guestData;
    private final GuestRepository guestRepository;

    @Inject
    public AuthenticationStatusViewModelFactory(GuestRepository guestRepository, GuestData guestData) {
        this.guestRepository = guestRepository;
        this.guestData = guestData;
    }

    public AuthenticationStatusViewModel create(Class modelClass) {
        if (AuthenticationStatusViewModel.class.isAssignableFrom(modelClass)) {
            return new AuthenticationStatusViewModel(this.guestRepository, this.guestData);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
