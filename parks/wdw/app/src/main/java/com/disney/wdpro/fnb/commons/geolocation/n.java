package com.disney.wdpro.fnb.commons.geolocation;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements jm0.e<rq.c> {
    private final jm0.j<rq.d> implProvider;
    private final l module;

    private n(l lVar, jm0.j<rq.d> jVar) {
        this.module = lVar;
        this.implProvider = jVar;
    }

    public static n a(l lVar, jm0.j<rq.d> jVar) {
        return new n(lVar, jVar);
    }

    public static rq.c c(l lVar, rq.d dVar) {
        return (rq.c) jm0.i.e(lVar.b(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public rq.c get() {
        return c(this.module, (rq.d) this.implProvider.get());
    }
}
