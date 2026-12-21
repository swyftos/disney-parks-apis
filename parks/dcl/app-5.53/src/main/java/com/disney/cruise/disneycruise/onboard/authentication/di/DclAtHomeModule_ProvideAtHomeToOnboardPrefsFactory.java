package com.disney.cruise.disneycruise.onboard.authentication.di;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DclAtHomeModule_ProvideAtHomeToOnboardPrefsFactory implements Factory<SharedPreferences> {
    private final DclAtHomeModule module;

    private DclAtHomeModule_ProvideAtHomeToOnboardPrefsFactory(DclAtHomeModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideAtHomeToOnboardPrefs(this.module);
    }

    public static DclAtHomeModule_ProvideAtHomeToOnboardPrefsFactory create(DclAtHomeModule module) {
        return new DclAtHomeModule_ProvideAtHomeToOnboardPrefsFactory(module);
    }

    public static SharedPreferences provideAtHomeToOnboardPrefs(DclAtHomeModule instance) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(instance.getAtHomeToOnboardPrefs());
    }
}
