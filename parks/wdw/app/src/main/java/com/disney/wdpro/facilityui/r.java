package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements jm0.e<com.disney.wdpro.facilityui.fragments.detail.n.e> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final d module;
    private final jm0.j<oo.r> repositoryProvider;

    private r(d dVar, jm0.j<oo.r> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2) {
        this.module = dVar;
        this.repositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static r a(d dVar, jm0.j<oo.r> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2) {
        return new r(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.facilityui.fragments.detail.n.e c(d dVar, oo.r rVar, com.disney.wdpro.commons.utils.a aVar) {
        return (com.disney.wdpro.facilityui.fragments.detail.n.e) jm0.i.e(dVar.o(rVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.detail.n.e get() {
        return c(this.module, (oo.r) this.repositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
