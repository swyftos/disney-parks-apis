package com.disney.wdpro.commons.utils;

import com.disney.wdpro.commons.ParkAppConfiguration;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class AppVersionUtils_Factory implements Factory<AppVersionUtils> {
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;

    public AppVersionUtils_Factory(Provider<ParkAppConfiguration> provider) {
        this.parkAppConfigurationProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AppVersionUtils m464get() {
        return provideInstance(this.parkAppConfigurationProvider);
    }

    public static AppVersionUtils provideInstance(Provider<ParkAppConfiguration> provider) {
        return new AppVersionUtils((ParkAppConfiguration) provider.get());
    }

    public static AppVersionUtils_Factory create(Provider<ParkAppConfiguration> provider) {
        return new AppVersionUtils_Factory(provider);
    }

    public static AppVersionUtils newAppVersionUtils(ParkAppConfiguration parkAppConfiguration) {
        return new AppVersionUtils(parkAppConfiguration);
    }
}
