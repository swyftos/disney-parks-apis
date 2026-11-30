package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.dine.host.DineItineraryCacheManager;

/* JADX INFO: loaded from: classes32.dex */
public final class b3 implements jm0.e<DineItineraryCacheManager> {
    private final jm0.j<tl.c> implProvider;
    private final w2 module;

    private b3(w2 w2Var, jm0.j<tl.c> jVar) {
        this.module = w2Var;
        this.implProvider = jVar;
    }

    public static b3 a(w2 w2Var, jm0.j<tl.c> jVar) {
        return new b3(w2Var, jVar);
    }

    public static DineItineraryCacheManager c(w2 w2Var, tl.c cVar) {
        return (DineItineraryCacheManager) jm0.i.e(w2Var.e(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DineItineraryCacheManager get() {
        return c(this.module, (tl.c) this.implProvider.get());
    }
}
