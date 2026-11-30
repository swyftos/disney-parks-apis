package com.disney.wdpro.async_messaging.salesforce;

import android.content.Context;

/* JADX INFO: loaded from: classes33.dex */
public final class o implements jm0.e<n> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<gm.a> repositoryProvider;

    private o(jm0.j<Context> jVar, jm0.j<gm.a> jVar2) {
        this.contextProvider = jVar;
        this.repositoryProvider = jVar2;
    }

    public static o a(jm0.j<Context> jVar, jm0.j<gm.a> jVar2) {
        return new o(jVar, jVar2);
    }

    public static n c(Context context, gm.a aVar) {
        return new n(context, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((Context) this.contextProvider.get(), (gm.a) this.repositoryProvider.get());
    }
}
