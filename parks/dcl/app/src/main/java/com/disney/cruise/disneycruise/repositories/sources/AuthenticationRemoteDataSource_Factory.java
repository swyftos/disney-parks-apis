package com.disney.cruise.disneycruise.repositories.sources;

import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class AuthenticationRemoteDataSource_Factory implements Factory<AuthenticationRemoteDataSource> {
    private final Provider<GuestApiClient> clientProvider;

    private AuthenticationRemoteDataSource_Factory(Provider<GuestApiClient> clientProvider) {
        this.clientProvider = clientProvider;
    }

    @Override // javax.inject.Provider
    public AuthenticationRemoteDataSource get() {
        return newInstance(this.clientProvider.get());
    }

    public static AuthenticationRemoteDataSource_Factory create(Provider<GuestApiClient> clientProvider) {
        return new AuthenticationRemoteDataSource_Factory(clientProvider);
    }

    public static AuthenticationRemoteDataSource newInstance(GuestApiClient client) {
        return new AuthenticationRemoteDataSource(client);
    }
}
