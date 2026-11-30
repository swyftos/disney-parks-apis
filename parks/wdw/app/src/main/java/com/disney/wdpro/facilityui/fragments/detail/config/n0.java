package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 implements jm0.e<g> {
    private final jm0.j<y1> guestServiceDetailConfigProvider;
    private final m module;

    private n0(m mVar, jm0.j<y1> jVar) {
        this.module = mVar;
        this.guestServiceDetailConfigProvider = jVar;
    }

    public static n0 a(m mVar, jm0.j<y1> jVar) {
        return new n0(mVar, jVar);
    }

    public static g c(m mVar, y1 y1Var) {
        return (g) jm0.i.e(mVar.A(y1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (y1) this.guestServiceDetailConfigProvider.get());
    }
}
