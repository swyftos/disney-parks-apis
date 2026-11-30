package com.disney.wdpro.commons.monitor;

import android.content.Context;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class ReachabilityMonitor_Factory implements Factory<ReachabilityMonitor> {
    private final Provider<Bus> busProvider;
    private final Provider<Context> contextProvider;
    private final Provider<ReachabilityUrlProvider> reachabilityUrlProvider;

    public ReachabilityMonitor_Factory(Provider<Context> provider, Provider<Bus> provider2, Provider<ReachabilityUrlProvider> provider3) {
        this.contextProvider = provider;
        this.busProvider = provider2;
        this.reachabilityUrlProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReachabilityMonitor m460get() {
        return provideInstance(this.contextProvider, this.busProvider, this.reachabilityUrlProvider);
    }

    public static ReachabilityMonitor provideInstance(Provider<Context> provider, Provider<Bus> provider2, Provider<ReachabilityUrlProvider> provider3) {
        return new ReachabilityMonitor((Context) provider.get(), (Bus) provider2.get(), (ReachabilityUrlProvider) provider3.get());
    }

    public static ReachabilityMonitor_Factory create(Provider<Context> provider, Provider<Bus> provider2, Provider<ReachabilityUrlProvider> provider3) {
        return new ReachabilityMonitor_Factory(provider, provider2, provider3);
    }

    public static ReachabilityMonitor newReachabilityMonitor(Context context, Bus bus, ReachabilityUrlProvider reachabilityUrlProvider) {
        return new ReachabilityMonitor(context, bus, reachabilityUrlProvider);
    }
}
