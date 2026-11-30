package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class k0 implements dl0.e<a> {
    private final x module;
    private final dl0.j<j1> resortItemEntityInserterProvider;

    private k0(x xVar, dl0.j<j1> jVar) {
        this.module = xVar;
        this.resortItemEntityInserterProvider = jVar;
    }

    public static k0 a(x xVar, dl0.j<j1> jVar) {
        return new k0(xVar, jVar);
    }

    public static a c(x xVar, Object obj) {
        return (a) dl0.i.e(xVar.E((j1) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.module, this.resortItemEntityInserterProvider.get());
    }
}
