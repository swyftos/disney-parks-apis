package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements jm0.e<vo.a<?>> {
    private final jm0.j<vo.a.C0205a> defaultProvider;
    private final d module;

    private l(d dVar, jm0.j<vo.a.C0205a> jVar) {
        this.module = dVar;
        this.defaultProvider = jVar;
    }

    public static l a(d dVar, jm0.j<vo.a.C0205a> jVar) {
        return new l(dVar, jVar);
    }

    public static vo.a<?> c(d dVar, vo.a.C0205a c0205a) {
        return (vo.a) jm0.i.e(dVar.i(c0205a));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public vo.a<?> get() {
        return c(this.module, (vo.a.C0205a) this.defaultProvider.get());
    }
}
