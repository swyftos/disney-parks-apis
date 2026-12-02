package com.disney.cruise.disneycruise.viewmodels;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.guest.GuestRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
