package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class a0 implements dl0.e<a> {
    private final dl0.j<m> fastPassItemEntityInserterProvider;
    private final x module;

    private a0(x xVar, dl0.j<m> jVar) {
        this.module = xVar;
        this.fastPassItemEntityInserterProvider = jVar;
    }

    public static a0 a(x xVar, dl0.j<m> jVar) {
        return new a0(xVar, jVar);
    }

    public static a c(x xVar, Object obj) {
        return (a) dl0.i.e(xVar.f((m) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.module, this.fastPassItemEntityInserterProvider.get());
    }
}
