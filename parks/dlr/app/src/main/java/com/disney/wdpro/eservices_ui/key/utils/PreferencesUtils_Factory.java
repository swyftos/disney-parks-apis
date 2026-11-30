package com.disney.wdpro.eservices_ui.key.utils;

import android.content.Context;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class PreferencesUtils_Factory implements e<PreferencesUtils> {
    private final j<Context> contextProvider;
    private final j<Gson> gsonProvider;

    private PreferencesUtils_Factory(j<Context> jVar, j<Gson> jVar2) {
        this.contextProvider = jVar;
        this.gsonProvider = jVar2;
    }

    public static PreferencesUtils_Factory create(j<Context> jVar, j<Gson> jVar2) {
        return new PreferencesUtils_Factory(jVar, jVar2);
    }

    public static PreferencesUtils newInstance(Context context, Gson gson) {
        return new PreferencesUtils(context, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreferencesUtils m93get() {
        return newInstance((Context) this.contextProvider.get(), (Gson) this.gsonProvider.get());
    }
}
