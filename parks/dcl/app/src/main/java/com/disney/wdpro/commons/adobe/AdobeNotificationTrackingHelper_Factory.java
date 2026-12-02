package com.disney.wdpro.commons.adobe;

import com.disney.wdpro.analytics.AnalyticsHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class AdobeNotificationTrackingHelper_Factory implements Factory<AdobeNotificationTrackingHelper> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;

    public AdobeNotificationTrackingHelper_Factory(Provider<AnalyticsHelper> provider) {
        this.analyticsHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public AdobeNotificationTrackingHelper get() {
        return newInstance(this.analyticsHelperProvider.get());
    }

    public static AdobeNotificationTrackingHelper_Factory create(Provider<AnalyticsHelper> provider) {
        return new AdobeNotificationTrackingHelper_Factory(provider);
    }

    public static AdobeNotificationTrackingHelper newInstance(AnalyticsHelper analyticsHelper) {
        return new AdobeNotificationTrackingHelper(analyticsHelper);
    }
}
