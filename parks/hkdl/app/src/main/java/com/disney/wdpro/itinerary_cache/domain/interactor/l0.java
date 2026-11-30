package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class l0 implements dl0.e<a> {
    private final x module;
    private final dl0.j<m1> vqItemInserterProvider;

    private l0(x xVar, dl0.j<m1> jVar) {
        this.module = xVar;
        this.vqItemInserterProvider = jVar;
    }

    public static l0 a(x xVar, dl0.j<m1> jVar) {
        return new l0(xVar, jVar);
    }

    public static a c(x xVar, Object obj) {
        return (a) dl0.i.e(xVar.G((m1) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.module, this.vqItemInserterProvider.get());
    }
}
