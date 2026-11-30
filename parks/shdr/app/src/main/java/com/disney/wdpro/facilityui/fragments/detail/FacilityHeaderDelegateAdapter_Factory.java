package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityHeaderDelegateAdapter_Factory implements Factory {
    private final Provider<Context> contextProvider;

    public FacilityHeaderDelegateAdapter_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    public static FacilityHeaderDelegateAdapter_Factory create(Provider<Context> provider) {
        return new FacilityHeaderDelegateAdapter_Factory(provider);
    }

    public static FacilityHeaderDelegateAdapter newFacilityHeaderDelegateAdapter(Context context) {
        return new FacilityHeaderDelegateAdapter(context);
    }

    public static FacilityHeaderDelegateAdapter provideInstance(Provider<Context> provider) {
        return new FacilityHeaderDelegateAdapter(provider.get());
    }

    @Override // javax.inject.Provider
    public FacilityHeaderDelegateAdapter get() {
        return provideInstance(this.contextProvider);
    }
}
