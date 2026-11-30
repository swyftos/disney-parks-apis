package com.disney.wdpro.facilityui.model.parkhours;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class d implements tk0.e<c> {
    private final tk0.j<Context> contextProvider;

    private d(tk0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static d a(tk0.j<Context> jVar) {
        return new d(jVar);
    }

    public static c c(Context context) {
        return new c(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Context) this.contextProvider.get());
    }
}
