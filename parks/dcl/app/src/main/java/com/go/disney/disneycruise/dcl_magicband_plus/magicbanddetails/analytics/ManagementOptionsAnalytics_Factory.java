package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.ResourceProvider;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ManagementOptionsAnalytics_Factory implements Factory<ManagementOptionsAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final Provider<ResourceProvider> resourcesProvider;

    private ManagementOptionsAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> provider, Provider<ResourceProvider> provider2) {
        this.dclOnBoardAnalyticsHelperProvider = provider;
        this.resourcesProvider = provider2;
    }

    @Override // javax.inject.Provider
    public ManagementOptionsAnalytics get() {
        return newInstance(this.dclOnBoardAnalyticsHelperProvider.get(), this.resourcesProvider.get());
    }

    public static ManagementOptionsAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> provider, Provider<ResourceProvider> provider2) {
        return new ManagementOptionsAnalytics_Factory(provider, provider2);
    }

    public static ManagementOptionsAnalytics newInstance(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper, ResourceProvider resourceProvider) {
        return new ManagementOptionsAnalytics(dclOnBoardAnalyticsHelper, resourceProvider);
    }
}
