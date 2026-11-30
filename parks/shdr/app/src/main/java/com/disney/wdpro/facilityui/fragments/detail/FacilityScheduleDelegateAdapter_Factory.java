package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityScheduleDelegateAdapter_Factory implements Factory {
    private final Provider<Context> contextProvider;
    private final Provider<Time> timeProvider;

    public FacilityScheduleDelegateAdapter_Factory(Provider<Context> provider, Provider<Time> provider2) {
        this.contextProvider = provider;
        this.timeProvider = provider2;
    }

    public static FacilityScheduleDelegateAdapter_Factory create(Provider<Context> provider, Provider<Time> provider2) {
        return new FacilityScheduleDelegateAdapter_Factory(provider, provider2);
    }

    public static FacilityScheduleDelegateAdapter newFacilityScheduleDelegateAdapter(Context context, Time time) {
        return new FacilityScheduleDelegateAdapter(context, time);
    }

    public static FacilityScheduleDelegateAdapter provideInstance(Provider<Context> provider, Provider<Time> provider2) {
        return new FacilityScheduleDelegateAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public FacilityScheduleDelegateAdapter get() {
        return provideInstance(this.contextProvider, this.timeProvider);
    }
}
