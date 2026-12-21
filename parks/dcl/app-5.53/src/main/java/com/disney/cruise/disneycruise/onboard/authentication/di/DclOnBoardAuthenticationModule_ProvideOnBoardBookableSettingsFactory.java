package com.disney.cruise.disneycruise.onboard.authentication.di;

import com.go.disney.disneycruise.onboard.settings.OnBoardBookableSettings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DclOnBoardAuthenticationModule_ProvideOnBoardBookableSettingsFactory implements Factory<OnBoardBookableSettings> {
    private final DclOnBoardAuthenticationModule module;

    private DclOnBoardAuthenticationModule_ProvideOnBoardBookableSettingsFactory(DclOnBoardAuthenticationModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public OnBoardBookableSettings get() {
        return provideOnBoardBookableSettings(this.module);
    }

    public static DclOnBoardAuthenticationModule_ProvideOnBoardBookableSettingsFactory create(DclOnBoardAuthenticationModule module) {
        return new DclOnBoardAuthenticationModule_ProvideOnBoardBookableSettingsFactory(module);
    }

    public static OnBoardBookableSettings provideOnBoardBookableSettings(DclOnBoardAuthenticationModule instance) {
        return (OnBoardBookableSettings) Preconditions.checkNotNullFromProvides(instance.provideOnBoardBookableSettings());
    }
}
