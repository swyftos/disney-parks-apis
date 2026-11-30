package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 implements jm0.e<g> {
    private final jm0.j<a2> hotelDetailConfigProvider;
    private final m module;

    private p0(m mVar, jm0.j<a2> jVar) {
        this.module = mVar;
        this.hotelDetailConfigProvider = jVar;
    }

    public static p0 a(m mVar, jm0.j<a2> jVar) {
        return new p0(mVar, jVar);
    }

    public static g c(m mVar, a2 a2Var) {
        return (g) jm0.i.e(mVar.C(a2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (a2) this.hotelDetailConfigProvider.get());
    }
}
