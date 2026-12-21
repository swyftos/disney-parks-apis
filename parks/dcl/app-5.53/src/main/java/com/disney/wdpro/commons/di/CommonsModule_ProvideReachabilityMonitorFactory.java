package com.disney.wdpro.commons.di;

import android.content.Context;
import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.commons.monitor.ReachabilityUrlProvider;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class CommonsModule_ProvideReachabilityMonitorFactory implements Factory<ReachabilityMonitor> {
    private final Provider<Bus> busProvider;
    private final Provider<CommonsEnvironment> commonsEnvironmentProvider;
    private final Provider<Context> contextProvider;
    private final Provider<ReachabilityUrlProvider> reachabilityUrlProvider;

    public CommonsModule_ProvideReachabilityMonitorFactory(Provider<Context> provider, Provider<Bus> provider2, Provider<CommonsEnvironment> provider3, Provider<ReachabilityUrlProvider> provider4) {
        this.contextProvider = provider;
        this.busProvider = provider2;
        this.commonsEnvironmentProvider = provider3;
        this.reachabilityUrlProvider = provider4;
    }

    @Override // javax.inject.Provider
    public ReachabilityMonitor get() {
        return provideReachabilityMonitor(this.contextProvider.get(), this.busProvider.get(), this.commonsEnvironmentProvider.get(), this.reachabilityUrlProvider.get());
    }

    public static CommonsModule_ProvideReachabilityMonitorFactory create(Provider<Context> provider, Provider<Bus> provider2, Provider<CommonsEnvironment> provider3, Provider<ReachabilityUrlProvider> provider4) {
        return new CommonsModule_ProvideReachabilityMonitorFactory(provider, provider2, provider3, provider4);
    }

    public static ReachabilityMonitor provideReachabilityMonitor(Context context, Bus bus, CommonsEnvironment commonsEnvironment, ReachabilityUrlProvider reachabilityUrlProvider) {
        return (ReachabilityMonitor) Preconditions.checkNotNullFromProvides(CommonsModule.provideReachabilityMonitor(context, bus, commonsEnvironment, reachabilityUrlProvider));
    }
}
