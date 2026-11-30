package com.disney.wdpro.commons.config;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.utils.AppVersionUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class Vendomatic_Factory implements Factory<Vendomatic> {
    private final Provider<AppVersionUtils> appVersionUtilsProvider;
    private final Provider<Context> contextProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;

    public Vendomatic_Factory(Provider<Context> provider, Provider<ParkAppConfiguration> provider2, Provider<AppVersionUtils> provider3) {
        this.contextProvider = provider;
        this.parkAppConfigurationProvider = provider2;
        this.appVersionUtilsProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Vendomatic m427get() {
        return provideInstance(this.contextProvider, this.parkAppConfigurationProvider, this.appVersionUtilsProvider);
    }

    public static Vendomatic provideInstance(Provider<Context> provider, Provider<ParkAppConfiguration> provider2, Provider<AppVersionUtils> provider3) {
        return new Vendomatic((Context) provider.get(), (ParkAppConfiguration) provider2.get(), (AppVersionUtils) provider3.get());
    }

    public static Vendomatic_Factory create(Provider<Context> provider, Provider<ParkAppConfiguration> provider2, Provider<AppVersionUtils> provider3) {
        return new Vendomatic_Factory(provider, provider2, provider3);
    }

    public static Vendomatic newVendomatic(Context context, ParkAppConfiguration parkAppConfiguration, AppVersionUtils appVersionUtils) {
        return new Vendomatic(context, parkAppConfiguration, appVersionUtils);
    }
}
