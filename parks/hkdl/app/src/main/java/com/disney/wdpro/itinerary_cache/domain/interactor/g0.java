package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class g0 implements dl0.e<a> {
    private final x module;
    private final dl0.j<x0> nonBookableItemEntityInserterProvider;

    private g0(x xVar, dl0.j<x0> jVar) {
        this.module = xVar;
        this.nonBookableItemEntityInserterProvider = jVar;
    }

    public static g0 a(x xVar, dl0.j<x0> jVar) {
        return new g0(xVar, jVar);
    }

    public static a c(x xVar, Object obj) {
        return (a) dl0.i.e(xVar.w((x0) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.module, this.nonBookableItemEntityInserterProvider.get());
    }
}
