package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class k implements tk0.e<com.disney.wdpro.facilityui.fragments.finder.d> {
    private final d module;

    private k(d dVar) {
        this.module = dVar;
    }

    public static k a(d dVar) {
        return new k(dVar);
    }

    public static com.disney.wdpro.facilityui.fragments.finder.d c(d dVar) {
        return (com.disney.wdpro.facilityui.fragments.finder.d) tk0.i.e(dVar.h());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.finder.d get() {
        return c(this.module);
    }
}
