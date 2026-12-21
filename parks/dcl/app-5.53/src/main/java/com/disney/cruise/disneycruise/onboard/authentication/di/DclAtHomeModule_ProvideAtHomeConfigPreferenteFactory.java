package com.disney.cruise.disneycruise.onboard.authentication.di;

import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
