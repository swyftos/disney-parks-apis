package com.disney.wdpro.support.util;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class SHDRTime_Factory implements Factory {
    private final Provider<Context> contextProvider;

    public SHDRTime_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    public static SHDRTime_Factory create(Provider<Context> provider) {
        return new SHDRTime_Factory(provider);
    }

    public static SHDRTime newSHDRTime(Context context) {
        return new SHDRTime(context);
    }

    public static SHDRTime provideInstance(Provider<Context> provider) {
        return new SHDRTime(provider.get());
    }

    @Override // javax.inject.Provider
    public SHDRTime get() {
        return provideInstance(this.contextProvider);
    }
}
