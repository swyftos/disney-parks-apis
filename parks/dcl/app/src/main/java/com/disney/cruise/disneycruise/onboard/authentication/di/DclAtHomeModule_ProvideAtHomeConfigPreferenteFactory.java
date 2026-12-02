package com.disney.cruise.disneycruise.onboard.authentication.di;

import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DclAtHomeModule_ProvideAtHomeConfigPreferenteFactory implements Factory<AtHomeConfigPreference> {
    private final DclAtHomeModule module;

    private DclAtHomeModule_ProvideAtHomeConfigPreferenteFactory(DclAtHomeModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public AtHomeConfigPreference get() {
        return provideAtHomeConfigPreferente(this.module);
    }

    public static DclAtHomeModule_ProvideAtHomeConfigPreferenteFactory create(DclAtHomeModule module) {
        return new DclAtHomeModule_ProvideAtHomeConfigPreferenteFactory(module);
    }

    public static AtHomeConfigPreference provideAtHomeConfigPreferente(DclAtHomeModule instance) {
        return (AtHomeConfigPreference) Preconditions.checkNotNullFromProvides(instance.getAtHomeConfigPreference());
    }
}
