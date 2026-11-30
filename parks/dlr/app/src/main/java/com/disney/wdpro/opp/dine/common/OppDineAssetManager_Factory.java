package com.disney.wdpro.opp.dine.common;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class OppDineAssetManager_Factory implements e<OppDineAssetManager> {
    private final j<Context> contextProvider;

    private OppDineAssetManager_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static OppDineAssetManager_Factory create(j<Context> jVar) {
        return new OppDineAssetManager_Factory(jVar);
    }

    public static OppDineAssetManager newInstance(Context context) {
        return new OppDineAssetManager(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppDineAssetManager m43get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
