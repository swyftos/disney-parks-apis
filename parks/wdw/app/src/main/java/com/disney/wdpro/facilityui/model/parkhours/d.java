package com.disney.wdpro.facilityui.model.parkhours;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements jm0.e<c> {
    private final jm0.j<Context> contextProvider;

    private d(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static d a(jm0.j<Context> jVar) {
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
