package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class f0 implements dl0.e<a> {
    private final x module;
    private final dl0.j<u0> ndreItemEntityInserterProvider;

    private f0(x xVar, dl0.j<u0> jVar) {
        this.module = xVar;
        this.ndreItemEntityInserterProvider = jVar;
    }

    public static f0 a(x xVar, dl0.j<u0> jVar) {
        return new f0(xVar, jVar);
    }

    public static a c(x xVar, Object obj) {
        return (a) dl0.i.e(xVar.u((u0) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.module, this.ndreItemEntityInserterProvider.get());
    }
}
