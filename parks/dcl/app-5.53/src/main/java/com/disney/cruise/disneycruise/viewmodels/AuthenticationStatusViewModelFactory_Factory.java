package com.disney.cruise.disneycruise.viewmodels;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.guest.GuestRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class AuthenticationStatusViewModelFactory_Factory implements Factory<AuthenticationStatusViewModelFactory> {
    private final Provider<GuestData> guestDataProvider;
    private final Provider<GuestRepository> guestRepositoryProvider;

    private AuthenticationStatusViewModelFactory_Factory(Provider<GuestRepository> guestRepositoryProvider, Provider<GuestData> guestDataProvider) {
        this.guestRepositoryProvider = guestRepositoryProvider;
        this.guestDataProvider = guestDataProvider;
    }

    @Override // javax.inject.Provider
    public AuthenticationStatusViewModelFactory get() {
        return newInstance(this.guestRepositoryProvider.get(), this.guestDataProvider.get());
    }

    public static AuthenticationStatusViewModelFactory_Factory create(Provider<GuestRepository> guestRepositoryProvider, Provider<GuestData> guestDataProvider) {
        return new AuthenticationStatusViewModelFactory_Factory(guestRepositoryProvider, guestDataProvider);
    }

    public static AuthenticationStatusViewModelFactory newInstance(GuestRepository guestRepository, GuestData guestData) {
        return new AuthenticationStatusViewModelFactory(guestRepository, guestData);
    }
}
