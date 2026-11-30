package com.disney.wdpro.facilityui.viewmodels;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class e0 implements tk0.e<d0> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.i> facetCategoryConfigProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> facilityUIManagerProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private e0(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar3, tk0.j<com.disney.wdpro.facilityui.manager.i> jVar4, tk0.j<com.disney.wdpro.commons.utils.l> jVar5) {
        this.contextProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.facilityUIManagerProvider = jVar3;
        this.facetCategoryConfigProvider = jVar4;
        this.glueTextUtilProvider = jVar5;
    }

    public static e0 a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar3, tk0.j<com.disney.wdpro.facilityui.manager.i> jVar4, tk0.j<com.disney.wdpro.commons.utils.l> jVar5) {
        return new e0(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static d0 c(Context context, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.facilityui.manager.n nVar, com.disney.wdpro.facilityui.manager.i iVar, com.disney.wdpro.commons.utils.l lVar) {
        return new d0(context, kVar, nVar, iVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.facilityui.manager.n) this.facilityUIManagerProvider.get(), (com.disney.wdpro.facilityui.manager.i) this.facetCategoryConfigProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
