package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class RequiredCardAdapter_Factory implements jm0.e<RequiredCardAdapter> {
    private final jm0.j<Context> contextProvider;

    private RequiredCardAdapter_Factory(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static RequiredCardAdapter_Factory create(jm0.j<Context> jVar) {
        return new RequiredCardAdapter_Factory(jVar);
    }

    public static RequiredCardAdapter newInstance(Context context) {
        return new RequiredCardAdapter(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequiredCardAdapter m181get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
