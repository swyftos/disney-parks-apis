package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class RequiredArrivalAdapter_Factory implements jm0.e<RequiredArrivalAdapter> {
    private final jm0.j<Context> contextProvider;

    private RequiredArrivalAdapter_Factory(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static RequiredArrivalAdapter_Factory create(jm0.j<Context> jVar) {
        return new RequiredArrivalAdapter_Factory(jVar);
    }

    public static RequiredArrivalAdapter newInstance(Context context) {
        return new RequiredArrivalAdapter(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequiredArrivalAdapter m180get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
