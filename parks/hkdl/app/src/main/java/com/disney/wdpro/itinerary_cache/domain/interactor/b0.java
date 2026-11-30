package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class b0 implements dl0.e<a> {
    private final dl0.j<p> flexInserterProvider;
    private final x module;

    private b0(x xVar, dl0.j<p> jVar) {
        this.module = xVar;
        this.flexInserterProvider = jVar;
    }

    public static b0 a(x xVar, dl0.j<p> jVar) {
        return new b0(xVar, jVar);
    }

    public static a c(x xVar, Object obj) {
        return (a) dl0.i.e(xVar.h((p) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.module, this.flexInserterProvider.get());
    }
}
