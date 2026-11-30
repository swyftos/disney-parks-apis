package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityEntryAdapter_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<FacilityNavigationEntriesProvider> navigationEntriesProvider;

    public ActivityEntryAdapter_Factory(Provider<AnalyticsHelper> provider, Provider<FacilityNavigationEntriesProvider> provider2) {
        this.analyticsHelperProvider = provider;
        this.navigationEntriesProvider = provider2;
    }

    public static ActivityEntryAdapter_Factory create(Provider<AnalyticsHelper> provider, Provider<FacilityNavigationEntriesProvider> provider2) {
        return new ActivityEntryAdapter_Factory(provider, provider2);
    }

    public static ActivityEntryAdapter newActivityEntryAdapter(AnalyticsHelper analyticsHelper, FacilityNavigationEntriesProvider facilityNavigationEntriesProvider) {
        return new ActivityEntryAdapter(analyticsHelper, facilityNavigationEntriesProvider);
    }

    public static ActivityEntryAdapter provideInstance(Provider<AnalyticsHelper> provider, Provider<FacilityNavigationEntriesProvider> provider2) {
        return new ActivityEntryAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public ActivityEntryAdapter get() {
        return provideInstance(this.analyticsHelperProvider, this.navigationEntriesProvider);
    }
}
