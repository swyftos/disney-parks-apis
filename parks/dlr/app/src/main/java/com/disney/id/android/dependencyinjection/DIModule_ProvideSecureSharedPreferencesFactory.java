package com.disney.id.android.dependencyinjection;

import android.content.Context;
import android.content.SharedPreferences;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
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
    public SharedPreferences m89get() {
        return provideSecureSharedPreferences(this.module, (Context) this.appContextProvider.get());
    }
}
