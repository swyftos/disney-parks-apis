package com.disney.wdpro.commons.monitor;

import android.content.Context;
import com.disney.wdpro.commons.CommonsEnvironment;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ReachabilityMonitor_Factory implements Factory {
    private final Provider<Bus> busProvider;
    private final Provider<Context> contextProvider;
    private final Provider<CommonsEnvironment> environmentProvider;

    public ReachabilityMonitor_Factory(Provider<Context> provider, Provider<Bus> provider2, Provider<CommonsEnvironment> provider3) {
        this.contextProvider = provider;
        this.busProvider = provider2;
        this.environmentProvider = provider3;
    }

    public static ReachabilityMonitor_Factory create(Provider<Context> provider, Provider<Bus> provider2, Provider<CommonsEnvironment> provider3) {
        return new ReachabilityMonitor_Factory(provider, provider2, provider3);
    }

    public static ReachabilityMonitor newReachabilityMonitor(Context context, Bus bus, CommonsEnvironment commonsEnvironment) {
        return new ReachabilityMonitor(context, bus, commonsEnvironment);
    }

    public static ReachabilityMonitor provideInstance(Provider<Context> provider, Provider<Bus> provider2, Provider<CommonsEnvironment> provider3) {
        return new ReachabilityMonitor(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public ReachabilityMonitor get() {
        return provideInstance(this.contextProvider, this.busProvider, this.environmentProvider);
    }
}
