package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class e0 implements dl0.e<a> {
    private final dl0.j<r0> lineEntitlementItemEntityInserterProvider;
    private final x module;

    private e0(x xVar, dl0.j<r0> jVar) {
        this.module = xVar;
        this.lineEntitlementItemEntityInserterProvider = jVar;
    }

    public static e0 a(x xVar, dl0.j<r0> jVar) {
        return new e0(xVar, jVar);
    }

    public static a c(x xVar, Object obj) {
        return (a) dl0.i.e(xVar.s((r0) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.module, this.lineEntitlementItemEntityInserterProvider.get());
    }
}
