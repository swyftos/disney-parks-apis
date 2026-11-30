package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class r implements tk0.e<com.disney.wdpro.facilityui.fragments.detail.n.e> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final d module;
    private final tk0.j<yn.q> repositoryProvider;

    private r(d dVar, tk0.j<yn.q> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2) {
        this.module = dVar;
        this.repositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static r a(d dVar, tk0.j<yn.q> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2) {
        return new r(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.facilityui.fragments.detail.n.e c(d dVar, yn.q qVar, com.disney.wdpro.commons.utils.a aVar) {
        return (com.disney.wdpro.facilityui.fragments.detail.n.e) tk0.i.e(dVar.o(qVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.detail.n.e get() {
        return c(this.module, (yn.q) this.repositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
