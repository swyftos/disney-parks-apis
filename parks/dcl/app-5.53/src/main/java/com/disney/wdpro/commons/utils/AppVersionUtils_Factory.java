package com.disney.wdpro.commons.utils;

import com.disney.wdpro.commons.ParkAppConfiguration;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class AppVersionUtils_Factory implements Factory<AppVersionUtils> {
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;

    public AppVersionUtils_Factory(Provider<ParkAppConfiguration> provider) {
        this.parkAppConfigurationProvider = provider;
    }

    @Override // javax.inject.Provider
    public AppVersionUtils get() {
        return newInstance(this.parkAppConfigurationProvider.get());
    }

    public static AppVersionUtils_Factory create(Provider<ParkAppConfiguration> provider) {
        return new AppVersionUtils_Factory(provider);
    }

    public static AppVersionUtils newInstance(ParkAppConfiguration parkAppConfiguration) {
        return new AppVersionUtils(parkAppConfiguration);
    }
}
