package com.disney.wdpro.commons.utils;

import com.disney.wdpro.commons.ParkAppConfiguration;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
