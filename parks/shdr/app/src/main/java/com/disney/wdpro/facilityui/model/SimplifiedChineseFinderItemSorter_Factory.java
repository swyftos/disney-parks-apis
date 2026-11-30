package com.disney.wdpro.facilityui.model;

import android.content.Context;
import com.disney.wdpro.facilityui.fragments.FacilityConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SimplifiedChineseFinderItemSorter_Factory implements Factory {
    private final Provider<Context> contextProvider;
    private final Provider<FacilityConfig> facilityConfigProvider;

    public SimplifiedChineseFinderItemSorter_Factory(Provider<Context> provider, Provider<FacilityConfig> provider2) {
        this.contextProvider = provider;
        this.facilityConfigProvider = provider2;
    }

    public static SimplifiedChineseFinderItemSorter_Factory create(Provider<Context> provider, Provider<FacilityConfig> provider2) {
        return new SimplifiedChineseFinderItemSorter_Factory(provider, provider2);
    }

    public static SimplifiedChineseFinderItemSorter newSimplifiedChineseFinderItemSorter(Context context, FacilityConfig facilityConfig) {
        return new SimplifiedChineseFinderItemSorter(context, facilityConfig);
    }

    public static SimplifiedChineseFinderItemSorter provideInstance(Provider<Context> provider, Provider<FacilityConfig> provider2) {
        return new SimplifiedChineseFinderItemSorter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public SimplifiedChineseFinderItemSorter get() {
        return provideInstance(this.contextProvider, this.facilityConfigProvider);
    }
}
