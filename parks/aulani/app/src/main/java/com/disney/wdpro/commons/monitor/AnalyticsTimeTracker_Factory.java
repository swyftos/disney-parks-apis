package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.analytics.AnalyticsHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class AnalyticsTimeTracker_Factory implements Factory<AnalyticsTimeTracker> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;

    public AnalyticsTimeTracker_Factory(Provider<AnalyticsHelper> provider) {
        this.analyticsHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsTimeTracker m454get() {
        return provideInstance(this.analyticsHelperProvider);
    }

    public static AnalyticsTimeTracker provideInstance(Provider<AnalyticsHelper> provider) {
        return new AnalyticsTimeTracker((AnalyticsHelper) provider.get());
    }

    public static AnalyticsTimeTracker_Factory create(Provider<AnalyticsHelper> provider) {
        return new AnalyticsTimeTracker_Factory(provider);
    }

    public static AnalyticsTimeTracker newAnalyticsTimeTracker(AnalyticsHelper analyticsHelper) {
        return new AnalyticsTimeTracker(analyticsHelper);
    }
}
