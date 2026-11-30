package com.disney.wdpro.facilityui.business;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class OperatingStatusStrategy_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Context> contextProvider;
    private final Provider<DiningFacetStrategy> diningFacetStrategyProvider;
    private final Provider<Time> timeProvider;

    public OperatingStatusStrategy_Factory(Provider<Context> provider, Provider<Time> provider2, Provider<DiningFacetStrategy> provider3, Provider<ACPUtils> provider4) {
        this.contextProvider = provider;
        this.timeProvider = provider2;
        this.diningFacetStrategyProvider = provider3;
        this.acpUtilsProvider = provider4;
    }

    public static OperatingStatusStrategy_Factory create(Provider<Context> provider, Provider<Time> provider2, Provider<DiningFacetStrategy> provider3, Provider<ACPUtils> provider4) {
        return new OperatingStatusStrategy_Factory(provider, provider2, provider3, provider4);
    }

    public static OperatingStatusStrategy newOperatingStatusStrategy(Context context, Time time, DiningFacetStrategy diningFacetStrategy, ACPUtils aCPUtils) {
        return new OperatingStatusStrategy(context, time, diningFacetStrategy, aCPUtils);
    }

    public static OperatingStatusStrategy provideInstance(Provider<Context> provider, Provider<Time> provider2, Provider<DiningFacetStrategy> provider3, Provider<ACPUtils> provider4) {
        return new OperatingStatusStrategy(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public OperatingStatusStrategy get() {
        return provideInstance(this.contextProvider, this.timeProvider, this.diningFacetStrategyProvider, this.acpUtilsProvider);
    }
}
