package com.go.disney.disneycruise.di;

import android.app.Application;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideEntryPointPreferencesFactory implements Factory<SharedPreferences> {
    public static SharedPreferences provideEntryPointPreferences(DclCommonsModule dclCommonsModule, Application application) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideEntryPointPreferences(application));
    }
}
