package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class h0 implements dl0.e<a> {
    private final x module;
    private final dl0.j<a1> personalScheduleItemEntityInserterProvider;

    private h0(x xVar, dl0.j<a1> jVar) {
        this.module = xVar;
        this.personalScheduleItemEntityInserterProvider = jVar;
    }

    public static h0 a(x xVar, dl0.j<a1> jVar) {
        return new h0(xVar, jVar);
    }

    public static a c(x xVar, Object obj) {
        return (a) dl0.i.e(xVar.y((a1) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.module, this.personalScheduleItemEntityInserterProvider.get());
    }
}
