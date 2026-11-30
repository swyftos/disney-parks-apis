package com.disney.wdpro.ma.orion.ui.di;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionUiModule_ProvideOrionSharedPreferences$orion_ui_releaseFactory implements tk0.e<SharedPreferences> {
    private final tk0.j<Context> contextProvider;
    private final OrionUiModule module;

    private OrionUiModule_ProvideOrionSharedPreferences$orion_ui_releaseFactory(OrionUiModule orionUiModule, tk0.j<Context> jVar) {
        this.module = orionUiModule;
        this.contextProvider = jVar;
    }

    public static OrionUiModule_ProvideOrionSharedPreferences$orion_ui_releaseFactory create(OrionUiModule orionUiModule, tk0.j<Context> jVar) {
        return new OrionUiModule_ProvideOrionSharedPreferences$orion_ui_releaseFactory(orionUiModule, jVar);
    }

    public static SharedPreferences provideOrionSharedPreferences$orion_ui_release(OrionUiModule orionUiModule, Context context) {
        return (SharedPreferences) tk0.i.e(orionUiModule.provideOrionSharedPreferences$orion_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SharedPreferences m216get() {
        return provideOrionSharedPreferences$orion_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
