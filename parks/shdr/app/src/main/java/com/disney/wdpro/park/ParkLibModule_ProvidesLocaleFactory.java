package com.disney.wdpro.park;

import android.content.Context;
import com.disney.wdpro.facility.i18n.DisneyLocale;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvidesLocaleFactory implements Factory {
    private final Provider<Context> contextProvider;
    private final ParkLibModule module;

    public ParkLibModule_ProvidesLocaleFactory(ParkLibModule parkLibModule, Provider<Context> provider) {
        this.module = parkLibModule;
        this.contextProvider = provider;
    }

    public static ParkLibModule_ProvidesLocaleFactory create(ParkLibModule parkLibModule, Provider<Context> provider) {
        return new ParkLibModule_ProvidesLocaleFactory(parkLibModule, provider);
    }

    public static DisneyLocale provideInstance(ParkLibModule parkLibModule, Provider<Context> provider) {
        return proxyProvidesLocale(parkLibModule, provider.get());
    }

    public static DisneyLocale proxyProvidesLocale(ParkLibModule parkLibModule, Context context) {
        return (DisneyLocale) Preconditions.checkNotNull(parkLibModule.providesLocale(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DisneyLocale get() {
        return provideInstance(this.module, this.contextProvider);
    }
}
