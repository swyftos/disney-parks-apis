package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ShipValidationInterceptor_Factory implements Factory<ShipValidationInterceptor> {
    private final Provider<NetworkConnectionHelper> connectionHelperProvider;
    private final Provider<GuestData> guestDataProvider;

    private ShipValidationInterceptor_Factory(Provider<NetworkConnectionHelper> provider, Provider<GuestData> provider2) {
        this.connectionHelperProvider = provider;
        this.guestDataProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShipValidationInterceptor m1158get() {
        return newInstance((NetworkConnectionHelper) this.connectionHelperProvider.get(), (GuestData) this.guestDataProvider.get());
    }

    public static ShipValidationInterceptor_Factory create(Provider<NetworkConnectionHelper> provider, Provider<GuestData> provider2) {
        return new ShipValidationInterceptor_Factory(provider, provider2);
    }

    public static ShipValidationInterceptor newInstance(NetworkConnectionHelper networkConnectionHelper, GuestData guestData) {
        return new ShipValidationInterceptor(networkConnectionHelper, guestData);
    }
}
