package com.disney.wdpro.facilityui.business;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DefaultFacetStrategy_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Context> contextProvider;
    private final Provider<DiningFacetStrategy> diningFacetStrategyProvider;
    private final Provider<Time> timeProvider;

    public DefaultFacetStrategy_Factory(Provider<Context> provider, Provider<Time> provider2, Provider<DiningFacetStrategy> provider3, Provider<ACPUtils> provider4) {
        this.contextProvider = provider;
        this.timeProvider = provider2;
        this.diningFacetStrategyProvider = provider3;
        this.acpUtilsProvider = provider4;
    }

    public static DefaultFacetStrategy_Factory create(Provider<Context> provider, Provider<Time> provider2, Provider<DiningFacetStrategy> provider3, Provider<ACPUtils> provider4) {
        return new DefaultFacetStrategy_Factory(provider, provider2, provider3, provider4);
    }

    public static DefaultFacetStrategy newDefaultFacetStrategy(Context context, Time time, DiningFacetStrategy diningFacetStrategy, ACPUtils aCPUtils) {
        return new DefaultFacetStrategy(context, time, diningFacetStrategy, aCPUtils);
    }

    public static DefaultFacetStrategy provideInstance(Provider<Context> provider, Provider<Time> provider2, Provider<DiningFacetStrategy> provider3, Provider<ACPUtils> provider4) {
        return new DefaultFacetStrategy(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public DefaultFacetStrategy get() {
        return provideInstance(this.contextProvider, this.timeProvider, this.diningFacetStrategyProvider, this.acpUtilsProvider);
    }
}
