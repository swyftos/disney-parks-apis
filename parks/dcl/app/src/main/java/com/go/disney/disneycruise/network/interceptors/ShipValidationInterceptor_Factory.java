package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ShipValidationInterceptor_Factory implements Factory<ShipValidationInterceptor> {
    private final Provider<NetworkConnectionHelper> connectionHelperProvider;
    private final Provider<GuestData> guestDataProvider;

    private ShipValidationInterceptor_Factory(Provider<NetworkConnectionHelper> provider, Provider<GuestData> provider2) {
        this.connectionHelperProvider = provider;
        this.guestDataProvider = provider2;
    }

    @Override // javax.inject.Provider
    public ShipValidationInterceptor get() {
        return newInstance(this.connectionHelperProvider.get(), this.guestDataProvider.get());
    }

    public static ShipValidationInterceptor_Factory create(Provider<NetworkConnectionHelper> provider, Provider<GuestData> provider2) {
        return new ShipValidationInterceptor_Factory(provider, provider2);
    }

    public static ShipValidationInterceptor newInstance(NetworkConnectionHelper networkConnectionHelper, GuestData guestData) {
        return new ShipValidationInterceptor(networkConnectionHelper, guestData);
    }
}
