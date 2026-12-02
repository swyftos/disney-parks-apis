package com.disney.cruise.disneycruise.onboard.authentication.di;

import com.go.disney.disneycruise.onboard.settings.OnBoardBookableSettings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
