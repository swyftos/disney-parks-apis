package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.ResourceProvider;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ManagementOptionsAnalytics_Factory implements Factory<ManagementOptionsAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final Provider<ResourceProvider> resourcesProvider;

    private ManagementOptionsAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> provider, Provider<ResourceProvider> provider2) {
        this.dclOnBoardAnalyticsHelperProvider = provider;
        this.resourcesProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ManagementOptionsAnalytics m964get() {
        return newInstance((DclOnBoardAnalyticsHelper) this.dclOnBoardAnalyticsHelperProvider.get(), (ResourceProvider) this.resourcesProvider.get());
    }

    public static ManagementOptionsAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> provider, Provider<ResourceProvider> provider2) {
        return new ManagementOptionsAnalytics_Factory(provider, provider2);
    }

    public static ManagementOptionsAnalytics newInstance(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper, ResourceProvider resourceProvider) {
        return new ManagementOptionsAnalytics(dclOnBoardAnalyticsHelper, resourceProvider);
    }
}
