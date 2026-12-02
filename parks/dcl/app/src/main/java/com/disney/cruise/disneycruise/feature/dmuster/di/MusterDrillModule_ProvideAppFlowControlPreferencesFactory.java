package com.disney.cruise.disneycruise.feature.dmuster.di;

import com.disney.cruise.disneycruise.cache.AppFlowControlPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MusterDrillModule_ProvideAppFlowControlPreferencesFactory implements Factory<AppFlowControlPreferences> {
    private final MusterDrillModule module;

    private MusterDrillModule_ProvideAppFlowControlPreferencesFactory(MusterDrillModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public AppFlowControlPreferences get() {
        return provideAppFlowControlPreferences(this.module);
    }

    public static MusterDrillModule_ProvideAppFlowControlPreferencesFactory create(MusterDrillModule module) {
        return new MusterDrillModule_ProvideAppFlowControlPreferencesFactory(module);
    }

    public static AppFlowControlPreferences provideAppFlowControlPreferences(MusterDrillModule instance) {
        return (AppFlowControlPreferences) Preconditions.checkNotNullFromProvides(instance.getAppFlowControlPreferences());
    }
}
