package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RequiredIntroAdapter_Factory implements tk0.e<RequiredIntroAdapter> {
    private final tk0.j<Context> contextProvider;

    private RequiredIntroAdapter_Factory(tk0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static RequiredIntroAdapter_Factory create(tk0.j<Context> jVar) {
        return new RequiredIntroAdapter_Factory(jVar);
    }

    public static RequiredIntroAdapter newInstance(Context context) {
        return new RequiredIntroAdapter(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequiredIntroAdapter m281get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
