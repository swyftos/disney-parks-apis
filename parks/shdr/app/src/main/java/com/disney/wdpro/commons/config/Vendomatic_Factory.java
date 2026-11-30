package com.disney.wdpro.commons.config;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class Vendomatic_Factory implements Factory {
    private final Provider<Context> contextProvider;

    public Vendomatic_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    public static Vendomatic_Factory create(Provider<Context> provider) {
        return new Vendomatic_Factory(provider);
    }

    public static Vendomatic newVendomatic(Context context) {
        return new Vendomatic(context);
    }

    public static Vendomatic provideInstance(Provider<Context> provider) {
        return new Vendomatic(provider.get());
    }

    @Override // javax.inject.Provider
    public Vendomatic get() {
        return provideInstance(this.contextProvider);
    }
}
