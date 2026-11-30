package com.disney.wdpro.sag.util;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class SagSharedPreferencesManager_Factory implements e<SagSharedPreferencesManager> {
    private final j<Context> contextProvider;

    private SagSharedPreferencesManager_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static SagSharedPreferencesManager_Factory create(j<Context> jVar) {
        return new SagSharedPreferencesManager_Factory(jVar);
    }

    public static SagSharedPreferencesManager newInstance(Context context) {
        return new SagSharedPreferencesManager(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SagSharedPreferencesManager m329get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
