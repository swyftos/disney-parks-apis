package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class i0 implements dl0.e<a> {
    private final x module;
    private final dl0.j<d1> premiumInserterProvider;

    private i0(x xVar, dl0.j<d1> jVar) {
        this.module = xVar;
        this.premiumInserterProvider = jVar;
    }

    public static i0 a(x xVar, dl0.j<d1> jVar) {
        return new i0(xVar, jVar);
    }

    public static a c(x xVar, Object obj) {
        return (a) dl0.i.e(xVar.A((d1) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.module, this.premiumInserterProvider.get());
    }
}
