package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class e implements tk0.e<com.disney.wdpro.analytics.a> {
    private final d module;

    private e(d dVar) {
        this.module = dVar;
    }

    public static e a(d dVar) {
        return new e(dVar);
    }

    public static com.disney.wdpro.analytics.a c(d dVar) {
        return (com.disney.wdpro.analytics.a) tk0.i.e(dVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.analytics.a get() {
        return c(this.module);
    }
}
