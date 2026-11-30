package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class RequiredPinsAdapter_Factory implements jm0.e<RequiredPinsAdapter> {
    private final jm0.j<Context> contextProvider;

    private RequiredPinsAdapter_Factory(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static RequiredPinsAdapter_Factory create(jm0.j<Context> jVar) {
        return new RequiredPinsAdapter_Factory(jVar);
    }

    public static RequiredPinsAdapter newInstance(Context context) {
        return new RequiredPinsAdapter(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequiredPinsAdapter m186get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
