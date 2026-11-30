package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityImageDelegateAdapter_Factory implements Factory {
    private final Provider<Context> contextProvider;

    public FacilityImageDelegateAdapter_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    public static FacilityImageDelegateAdapter_Factory create(Provider<Context> provider) {
        return new FacilityImageDelegateAdapter_Factory(provider);
    }

    public static FacilityImageDelegateAdapter newFacilityImageDelegateAdapter(Context context) {
        return new FacilityImageDelegateAdapter(context);
    }

    public static FacilityImageDelegateAdapter provideInstance(Provider<Context> provider) {
        return new FacilityImageDelegateAdapter(provider.get());
    }

    @Override // javax.inject.Provider
    public FacilityImageDelegateAdapter get() {
        return provideInstance(this.contextProvider);
    }
}
