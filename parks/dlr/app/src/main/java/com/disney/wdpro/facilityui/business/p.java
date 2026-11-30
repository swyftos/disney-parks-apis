package com.disney.wdpro.facilityui.business;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class p implements tk0.e<o> {
    private final tk0.j<com.disney.wdpro.facilityui.manager.i> facetCategoryConfigProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private p(tk0.j<com.disney.wdpro.facilityui.manager.i> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.facetCategoryConfigProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static p a(tk0.j<com.disney.wdpro.facilityui.manager.i> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        return new p(jVar, jVar2);
    }

    public static o c(com.disney.wdpro.facilityui.manager.i iVar) {
        return new o(iVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        o oVarC = c((com.disney.wdpro.facilityui.manager.i) this.facetCategoryConfigProvider.get());
        q.a(oVarC, (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
        return oVarC;
    }
}
