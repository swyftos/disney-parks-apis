package com.disney.wdpro.facilityui.business;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TimesGuideStatusStrategy_Factory implements Factory {
    private final Provider<Context> contextProvider;
    private final Provider<DiningFacetStrategy> diningFacetStrategyProvider;
    private final Provider<Time> timeProvider;

    public TimesGuideStatusStrategy_Factory(Provider<Context> provider, Provider<Time> provider2, Provider<DiningFacetStrategy> provider3) {
        this.contextProvider = provider;
        this.timeProvider = provider2;
        this.diningFacetStrategyProvider = provider3;
    }

    public static TimesGuideStatusStrategy_Factory create(Provider<Context> provider, Provider<Time> provider2, Provider<DiningFacetStrategy> provider3) {
        return new TimesGuideStatusStrategy_Factory(provider, provider2, provider3);
    }

    public static TimesGuideStatusStrategy newTimesGuideStatusStrategy(Context context, Time time, DiningFacetStrategy diningFacetStrategy) {
        return new TimesGuideStatusStrategy(context, time, diningFacetStrategy);
    }

    public static TimesGuideStatusStrategy provideInstance(Provider<Context> provider, Provider<Time> provider2, Provider<DiningFacetStrategy> provider3) {
        return new TimesGuideStatusStrategy(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public TimesGuideStatusStrategy get() {
        return provideInstance(this.contextProvider, this.timeProvider, this.diningFacetStrategyProvider);
    }
}
