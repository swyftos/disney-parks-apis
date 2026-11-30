package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class h0 implements tk0.e<h> {
    private final tk0.j<m> eventDetailConfigProvider;
    private final o module;

    private h0(o oVar, tk0.j<m> jVar) {
        this.module = oVar;
        this.eventDetailConfigProvider = jVar;
    }

    public static h0 a(o oVar, tk0.j<m> jVar) {
        return new h0(oVar, jVar);
    }

    public static h c(o oVar, m mVar) {
        return (h) tk0.i.e(oVar.s(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.module, (m) this.eventDetailConfigProvider.get());
    }
}
