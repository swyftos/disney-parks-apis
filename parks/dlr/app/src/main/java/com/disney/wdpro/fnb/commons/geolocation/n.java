package com.disney.wdpro.fnb.commons.geolocation;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class n implements tk0.e<bq.c> {
    private final tk0.j<bq.d> implProvider;
    private final l module;

    private n(l lVar, tk0.j<bq.d> jVar) {
        this.module = lVar;
        this.implProvider = jVar;
    }

    public static n a(l lVar, tk0.j<bq.d> jVar) {
        return new n(lVar, jVar);
    }

    public static bq.c c(l lVar, bq.d dVar) {
        return (bq.c) tk0.i.e(lVar.b(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bq.c get() {
        return c(this.module, (bq.d) this.implProvider.get());
    }
}
