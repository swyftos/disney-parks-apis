package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class c0 implements dl0.e<a> {
    private final dl0.j<s> geniePlusItemEntityInserterProvider;
    private final x module;

    private c0(x xVar, dl0.j<s> jVar) {
        this.module = xVar;
        this.geniePlusItemEntityInserterProvider = jVar;
    }

    public static c0 a(x xVar, dl0.j<s> jVar) {
        return new c0(xVar, jVar);
    }

    public static a c(x xVar, Object obj) {
        return (a) dl0.i.e(xVar.j((s) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.module, this.geniePlusItemEntityInserterProvider.get());
    }
}
