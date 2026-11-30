package com.disney.wdpro.facilityui.fragments.detail.cta;

import android.content.Context;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.analytics.FacilityUIAnalyticsTracker;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CallToBookCTAProviderImpl_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<FacilityUIAnalyticsTracker> analyticsTrackerProvider;
    private final Provider<Context> contextProvider;

    public CallToBookCTAProviderImpl_Factory(Provider<Context> provider, Provider<FacilityUIAnalyticsTracker> provider2, Provider<AnalyticsHelper> provider3) {
        this.contextProvider = provider;
        this.analyticsTrackerProvider = provider2;
        this.analyticsHelperProvider = provider3;
    }

    public static CallToBookCTAProviderImpl_Factory create(Provider<Context> provider, Provider<FacilityUIAnalyticsTracker> provider2, Provider<AnalyticsHelper> provider3) {
        return new CallToBookCTAProviderImpl_Factory(provider, provider2, provider3);
    }

    public static CallToBookCTAProviderImpl newCallToBookCTAProviderImpl(Context context, FacilityUIAnalyticsTracker facilityUIAnalyticsTracker, AnalyticsHelper analyticsHelper) {
        return new CallToBookCTAProviderImpl(context, facilityUIAnalyticsTracker, analyticsHelper);
    }

    public static CallToBookCTAProviderImpl provideInstance(Provider<Context> provider, Provider<FacilityUIAnalyticsTracker> provider2, Provider<AnalyticsHelper> provider3) {
        return new CallToBookCTAProviderImpl(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public CallToBookCTAProviderImpl get() {
        return provideInstance(this.contextProvider, this.analyticsTrackerProvider, this.analyticsHelperProvider);
    }
}
