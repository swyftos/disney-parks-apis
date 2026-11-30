package com.disney.wdpro.commons.monitor;

import android.content.Context;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class AnalyticsReachabilityTracker_Factory implements Factory<AnalyticsReachabilityTracker> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<Bus> busProvider;
    private final Provider<Context> contextProvider;
    private final Provider<LocationMonitor> locationMonitorProvider;
    private final Provider<ReachabilityMonitor> reachabilityMonitorProvider;

    public AnalyticsReachabilityTracker_Factory(Provider<Context> provider, Provider<Bus> provider2, Provider<ReachabilityMonitor> provider3, Provider<LocationMonitor> provider4, Provider<AnalyticsHelper> provider5) {
        this.contextProvider = provider;
        this.busProvider = provider2;
        this.reachabilityMonitorProvider = provider3;
        this.locationMonitorProvider = provider4;
        this.analyticsHelperProvider = provider5;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsReachabilityTracker m453get() {
        return provideInstance(this.contextProvider, this.busProvider, this.reachabilityMonitorProvider, this.locationMonitorProvider, this.analyticsHelperProvider);
    }

    public static AnalyticsReachabilityTracker provideInstance(Provider<Context> provider, Provider<Bus> provider2, Provider<ReachabilityMonitor> provider3, Provider<LocationMonitor> provider4, Provider<AnalyticsHelper> provider5) {
        return new AnalyticsReachabilityTracker((Context) provider.get(), (Bus) provider2.get(), (ReachabilityMonitor) provider3.get(), (LocationMonitor) provider4.get(), (AnalyticsHelper) provider5.get());
    }

    public static AnalyticsReachabilityTracker_Factory create(Provider<Context> provider, Provider<Bus> provider2, Provider<ReachabilityMonitor> provider3, Provider<LocationMonitor> provider4, Provider<AnalyticsHelper> provider5) {
        return new AnalyticsReachabilityTracker_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static AnalyticsReachabilityTracker newAnalyticsReachabilityTracker(Context context, Bus bus, ReachabilityMonitor reachabilityMonitor, LocationMonitor locationMonitor, AnalyticsHelper analyticsHelper) {
        return new AnalyticsReachabilityTracker(context, bus, reachabilityMonitor, locationMonitor, analyticsHelper);
    }
}
