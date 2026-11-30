package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class l implements tk0.e<go.a<?>> {
    private final tk0.j<go.a.C0025a> defaultProvider;
    private final d module;

    private l(d dVar, tk0.j<go.a.C0025a> jVar) {
        this.module = dVar;
        this.defaultProvider = jVar;
    }

    public static l a(d dVar, tk0.j<go.a.C0025a> jVar) {
        return new l(dVar, jVar);
    }

    public static go.a<?> c(d dVar, go.a.C0025a c0025a) {
        return (go.a) tk0.i.e(dVar.i(c0025a));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public go.a<?> get() {
        return c(this.module, (go.a.C0025a) this.defaultProvider.get());
    }
}
