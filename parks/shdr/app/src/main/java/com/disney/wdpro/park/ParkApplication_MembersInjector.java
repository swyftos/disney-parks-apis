package com.disney.wdpro.park;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.tangram.config.repository.TangramDataRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkApplication_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<TangramDataRepository> tangramDataRepositoryProvider;

    public ParkApplication_MembersInjector(Provider<TangramDataRepository> provider, Provider<AnalyticsHelper> provider2) {
        this.tangramDataRepositoryProvider = provider;
        this.analyticsHelperProvider = provider2;
    }

    public static MembersInjector create(Provider<TangramDataRepository> provider, Provider<AnalyticsHelper> provider2) {
        return new ParkApplication_MembersInjector(provider, provider2);
    }

    public static void injectAnalyticsHelper(ParkApplication parkApplication, AnalyticsHelper analyticsHelper) {
        parkApplication.analyticsHelper = analyticsHelper;
    }

    public static void injectTangramDataRepository(ParkApplication parkApplication, TangramDataRepository tangramDataRepository) {
        parkApplication.tangramDataRepository = tangramDataRepository;
    }

    public void injectMembers(ParkApplication parkApplication) {
        injectTangramDataRepository(parkApplication, this.tangramDataRepositoryProvider.get());
        injectAnalyticsHelper(parkApplication, this.analyticsHelperProvider.get());
    }
}
