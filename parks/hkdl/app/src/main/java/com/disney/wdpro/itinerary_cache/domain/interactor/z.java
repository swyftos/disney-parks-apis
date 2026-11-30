package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class z implements dl0.e<a> {
    private final dl0.j<g> dlrResortItemEntityInserterProvider;
    private final x module;

    private z(x xVar, dl0.j<g> jVar) {
        this.module = xVar;
        this.dlrResortItemEntityInserterProvider = jVar;
    }

    public static z a(x xVar, dl0.j<g> jVar) {
        return new z(xVar, jVar);
    }

    public static a c(x xVar, Object obj) {
        return (a) dl0.i.e(xVar.d((g) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.module, this.dlrResortItemEntityInserterProvider.get());
    }
}
