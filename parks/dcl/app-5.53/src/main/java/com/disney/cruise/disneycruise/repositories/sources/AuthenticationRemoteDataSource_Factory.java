package com.disney.cruise.disneycruise.repositories.sources;

import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
