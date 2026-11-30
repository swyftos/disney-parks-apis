package com.go.disney.disneycruise.onboard.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideAtHomeToOnboardSettingsPreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideAtHomeToOnboardSettingsPreferencesFactory(DclOnBoardCommonsModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideAtHomeToOnboardSettingsPreferences(this.module, this.contextProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideAtHomeToOnboardSettingsPreferencesFactory create(DclOnBoardCommonsModule module, Provider<Context> contextProvider) {
        return new DclOnBoardCommonsModule_ProvideAtHomeToOnboardSettingsPreferencesFactory(module, contextProvider);
    }

    public static SharedPreferences provideAtHomeToOnboardSettingsPreferences(DclOnBoardCommonsModule instance, Context context) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(instance.provideAtHomeToOnboardSettingsPreferences(context));
    }
}
