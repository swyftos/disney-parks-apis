package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class EntertainmentDurationDelegateAdapter_Factory implements Factory {
    private final Provider<Context> contextProvider;

    public EntertainmentDurationDelegateAdapter_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    public static EntertainmentDurationDelegateAdapter_Factory create(Provider<Context> provider) {
        return new EntertainmentDurationDelegateAdapter_Factory(provider);
    }

    public static EntertainmentDurationDelegateAdapter newEntertainmentDurationDelegateAdapter(Context context) {
        return new EntertainmentDurationDelegateAdapter(context);
    }

    public static EntertainmentDurationDelegateAdapter provideInstance(Provider<Context> provider) {
        return new EntertainmentDurationDelegateAdapter(provider.get());
    }

    @Override // javax.inject.Provider
    public EntertainmentDurationDelegateAdapter get() {
        return provideInstance(this.contextProvider);
    }
}
