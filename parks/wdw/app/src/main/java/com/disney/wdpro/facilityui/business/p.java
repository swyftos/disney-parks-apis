package com.disney.wdpro.facilityui.business;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements jm0.e<o> {
    private final jm0.j<com.disney.wdpro.facilityui.manager.k> facetCategoryConfigProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private p(jm0.j<com.disney.wdpro.facilityui.manager.k> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.facetCategoryConfigProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static p a(jm0.j<com.disney.wdpro.facilityui.manager.k> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        return new p(jVar, jVar2);
    }

    public static o c(com.disney.wdpro.facilityui.manager.k kVar) {
        return new o(kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        o oVarC = c((com.disney.wdpro.facilityui.manager.k) this.facetCategoryConfigProvider.get());
        q.a(oVarC, (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
        return oVarC;
    }
}
