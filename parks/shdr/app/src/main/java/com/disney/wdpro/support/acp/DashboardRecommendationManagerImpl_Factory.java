package com.disney.wdpro.support.acp;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class DashboardRecommendationManagerImpl_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;

    public DashboardRecommendationManagerImpl_Factory(Provider<ACPUtils> provider) {
        this.acpUtilsProvider = provider;
    }

    public static DashboardRecommendationManagerImpl_Factory create(Provider<ACPUtils> provider) {
        return new DashboardRecommendationManagerImpl_Factory(provider);
    }

    public static DashboardRecommendationManagerImpl newDashboardRecommendationManagerImpl(ACPUtils aCPUtils) {
        return new DashboardRecommendationManagerImpl(aCPUtils);
    }

    public static DashboardRecommendationManagerImpl provideInstance(Provider<ACPUtils> provider) {
        return new DashboardRecommendationManagerImpl(provider.get());
    }

    @Override // javax.inject.Provider
    public DashboardRecommendationManagerImpl get() {
        return provideInstance(this.acpUtilsProvider);
    }
}
