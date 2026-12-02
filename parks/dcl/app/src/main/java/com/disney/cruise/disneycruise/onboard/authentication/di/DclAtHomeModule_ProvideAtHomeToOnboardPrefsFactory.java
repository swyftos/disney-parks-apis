package com.disney.cruise.disneycruise.onboard.authentication.di;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
