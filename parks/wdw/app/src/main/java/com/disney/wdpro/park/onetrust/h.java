package com.disney.wdpro.park.onetrust;

import android.content.Context;

/* JADX INFO: loaded from: classes22.dex */
public final class h implements jm0.e<g> {
    private final jm0.j<Context> contextProvider;

    private h(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static h a(jm0.j<Context> jVar) {
        return new h(jVar);
    }

    public static g c(Context context) {
        return new g(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((Context) this.contextProvider.get());
    }
}
