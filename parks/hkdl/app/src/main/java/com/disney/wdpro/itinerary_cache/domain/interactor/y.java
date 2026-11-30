package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class y implements dl0.e<a> {
    private final dl0.j<c> diningItemEntityInserterProvider;
    private final x module;

    private y(x xVar, dl0.j<c> jVar) {
        this.module = xVar;
        this.diningItemEntityInserterProvider = jVar;
    }

    public static y a(x xVar, dl0.j<c> jVar) {
        return new y(xVar, jVar);
    }

    public static a c(x xVar, Object obj) {
        return (a) dl0.i.e(xVar.b((c) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.module, this.diningItemEntityInserterProvider.get());
    }
}
