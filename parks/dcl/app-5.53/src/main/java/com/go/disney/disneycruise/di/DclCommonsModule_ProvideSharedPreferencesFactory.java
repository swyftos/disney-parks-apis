package com.go.disney.disneycruise.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideSharedPreferencesFactory implements Factory<SharedPreferences> {
    public static SharedPreferences provideSharedPreferences(DclCommonsModule dclCommonsModule, Context context) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideSharedPreferences(context));
    }
}
