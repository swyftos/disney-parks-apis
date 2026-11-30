package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityFacetHeightDelegateAdapter_Factory implements Factory {
    private final Provider<Context> contextProvider;

    public FacilityFacetHeightDelegateAdapter_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    public static FacilityFacetHeightDelegateAdapter_Factory create(Provider<Context> provider) {
        return new FacilityFacetHeightDelegateAdapter_Factory(provider);
    }

    public static FacilityFacetHeightDelegateAdapter newFacilityFacetHeightDelegateAdapter(Context context) {
        return new FacilityFacetHeightDelegateAdapter(context);
    }

    public static FacilityFacetHeightDelegateAdapter provideInstance(Provider<Context> provider) {
        return new FacilityFacetHeightDelegateAdapter(provider.get());
    }

    @Override // javax.inject.Provider
    public FacilityFacetHeightDelegateAdapter get() {
        return provideInstance(this.contextProvider);
    }
}
