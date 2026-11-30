package com.disney.wdpro.commons.di;

import android.content.Context;
import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.commons.monitor.ReachabilityUrlProvider;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReachabilityMonitor m437get() {
        return provideInstance(this.contextProvider, this.busProvider, this.commonsEnvironmentProvider, this.reachabilityUrlProvider);
    }

    public static ReachabilityMonitor provideInstance(Provider<Context> provider, Provider<Bus> provider2, Provider<CommonsEnvironment> provider3, Provider<ReachabilityUrlProvider> provider4) {
        return proxyProvideReachabilityMonitor((Context) provider.get(), (Bus) provider2.get(), (CommonsEnvironment) provider3.get(), (ReachabilityUrlProvider) provider4.get());
    }

    public static CommonsModule_ProvideReachabilityMonitorFactory create(Provider<Context> provider, Provider<Bus> provider2, Provider<CommonsEnvironment> provider3, Provider<ReachabilityUrlProvider> provider4) {
        return new CommonsModule_ProvideReachabilityMonitorFactory(provider, provider2, provider3, provider4);
    }

    public static ReachabilityMonitor proxyProvideReachabilityMonitor(Context context, Bus bus, CommonsEnvironment commonsEnvironment, ReachabilityUrlProvider reachabilityUrlProvider) {
        return (ReachabilityMonitor) Preconditions.checkNotNull(CommonsModule.provideReachabilityMonitor(context, bus, commonsEnvironment, reachabilityUrlProvider), "Cannot return null from a non-@Nullable @Provides method");
    }
}
