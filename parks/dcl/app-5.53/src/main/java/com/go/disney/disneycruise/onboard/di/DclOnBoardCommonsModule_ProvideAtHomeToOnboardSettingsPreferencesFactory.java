package com.go.disney.disneycruise.onboard.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideAtHomeToOnboardSettingsPreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideAtHomeToOnboardSettingsPreferencesFactory(DclOnBoardCommonsModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SharedPreferences m1373get() {
        return provideAtHomeToOnboardSettingsPreferences(this.module, (Context) this.contextProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideAtHomeToOnboardSettingsPreferencesFactory create(DclOnBoardCommonsModule module, Provider<Context> contextProvider) {
        return new DclOnBoardCommonsModule_ProvideAtHomeToOnboardSettingsPreferencesFactory(module, contextProvider);
    }

    public static SharedPreferences provideAtHomeToOnboardSettingsPreferences(DclOnBoardCommonsModule instance, Context context) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(instance.provideAtHomeToOnboardSettingsPreferences(context));
    }
}
