package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class p implements tk0.e<ro.y> {
    private final tk0.j<ro.f> defaultFinderItemSorterProvider;
    private final d module;

    private p(d dVar, tk0.j<ro.f> jVar) {
        this.module = dVar;
        this.defaultFinderItemSorterProvider = jVar;
    }

    public static p a(d dVar, tk0.j<ro.f> jVar) {
        return new p(dVar, jVar);
    }

    public static ro.y c(d dVar, ro.f fVar) {
        return (ro.y) tk0.i.e(dVar.m(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ro.y get() {
        return c(this.module, (ro.f) this.defaultFinderItemSorterProvider.get());
    }
}
