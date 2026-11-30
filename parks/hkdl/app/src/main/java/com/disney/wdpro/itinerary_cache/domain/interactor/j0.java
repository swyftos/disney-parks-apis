package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class j0 implements dl0.e<a> {
    private final dl0.j<f1> inserterProvider;
    private final x module;

    private j0(x xVar, dl0.j<f1> jVar) {
        this.module = xVar;
        this.inserterProvider = jVar;
    }

    public static j0 a(x xVar, dl0.j<f1> jVar) {
        return new j0(xVar, jVar);
    }

    public static a c(x xVar, Object obj) {
        return (a) dl0.i.e(xVar.B((f1) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.module, this.inserterProvider.get());
    }
}
