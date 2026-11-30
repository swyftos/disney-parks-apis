package com.disney.wdpro.ma.das.ui.di;

import android.content.Context;
import android.content.SharedPreferences;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasUiModule_ProvideSharedPreferences$ma_das_ui_releaseFactory implements e<SharedPreferences> {
    private final j<Context> contextProvider;
    private final DasUiModule module;

    private DasUiModule_ProvideSharedPreferences$ma_das_ui_releaseFactory(DasUiModule dasUiModule, j<Context> jVar) {
        this.module = dasUiModule;
        this.contextProvider = jVar;
    }

    public static DasUiModule_ProvideSharedPreferences$ma_das_ui_releaseFactory create(DasUiModule dasUiModule, j<Context> jVar) {
        return new DasUiModule_ProvideSharedPreferences$ma_das_ui_releaseFactory(dasUiModule, jVar);
    }

    public static SharedPreferences provideSharedPreferences$ma_das_ui_release(DasUiModule dasUiModule, Context context) {
        return (SharedPreferences) i.e(dasUiModule.provideSharedPreferences$ma_das_ui_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SharedPreferences m182get() {
        return provideSharedPreferences$ma_das_ui_release(this.module, (Context) this.contextProvider.get());
    }
}
