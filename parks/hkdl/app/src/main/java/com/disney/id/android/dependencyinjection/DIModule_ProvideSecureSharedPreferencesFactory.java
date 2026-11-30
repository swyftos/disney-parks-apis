package com.disney.id.android.dependencyinjection;

import android.content.Context;
import android.content.SharedPreferences;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideSecureSharedPreferencesFactory implements e<SharedPreferences> {
    private final j<Context> appContextProvider;
    private final DIModule module;

    private DIModule_ProvideSecureSharedPreferencesFactory(DIModule dIModule, j<Context> jVar) {
        this.module = dIModule;
        this.appContextProvider = jVar;
    }

    public static DIModule_ProvideSecureSharedPreferencesFactory create(DIModule dIModule, j<Context> jVar) {
        return new DIModule_ProvideSecureSharedPreferencesFactory(dIModule, jVar);
    }

    public static SharedPreferences provideSecureSharedPreferences(DIModule dIModule, Context context) {
        return (SharedPreferences) i.e(dIModule.provideSecureSharedPreferences(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SharedPreferences m195get() {
        return provideSecureSharedPreferences(this.module, (Context) this.appContextProvider.get());
    }
}
