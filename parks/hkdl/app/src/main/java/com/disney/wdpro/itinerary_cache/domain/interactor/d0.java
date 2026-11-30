package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class d0 implements dl0.e<a> {
    private final dl0.j<j> fdsItemEntityInserterProvider;
    private final x module;

    private d0(x xVar, dl0.j<j> jVar) {
        this.module = xVar;
        this.fdsItemEntityInserterProvider = jVar;
    }

    public static d0 a(x xVar, dl0.j<j> jVar) {
        return new d0(xVar, jVar);
    }

    public static a c(x xVar, Object obj) {
        return (a) dl0.i.e(xVar.p((j) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.module, this.fdsItemEntityInserterProvider.get());
    }
}
