package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements jm0.e<gp.y> {
    private final jm0.j<gp.f> defaultFinderItemSorterProvider;
    private final d module;

    private p(d dVar, jm0.j<gp.f> jVar) {
        this.module = dVar;
        this.defaultFinderItemSorterProvider = jVar;
    }

    public static p a(d dVar, jm0.j<gp.f> jVar) {
        return new p(dVar, jVar);
    }

    public static gp.y c(d dVar, gp.f fVar) {
        return (gp.y) jm0.i.e(dVar.m(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public gp.y get() {
        return c(this.module, (gp.f) this.defaultFinderItemSorterProvider.get());
    }
}
