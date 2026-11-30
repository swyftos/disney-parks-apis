package com.disney.wdpro.facilityui.viewmodels;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements jm0.e<d0> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.k> facetCategoryConfigProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.p> facilityUIManagerProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private e0(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar3, jm0.j<com.disney.wdpro.facilityui.manager.k> jVar4, jm0.j<com.disney.wdpro.commons.utils.l> jVar5) {
        this.contextProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.facilityUIManagerProvider = jVar3;
        this.facetCategoryConfigProvider = jVar4;
        this.glueTextUtilProvider = jVar5;
    }

    public static e0 a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar3, jm0.j<com.disney.wdpro.facilityui.manager.k> jVar4, jm0.j<com.disney.wdpro.commons.utils.l> jVar5) {
        return new e0(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static d0 c(Context context, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.facilityui.manager.p pVar, com.disney.wdpro.facilityui.manager.k kVar2, com.disney.wdpro.commons.utils.l lVar) {
        return new d0(context, kVar, pVar, kVar2, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.facilityui.manager.p) this.facilityUIManagerProvider.get(), (com.disney.wdpro.facilityui.manager.k) this.facetCategoryConfigProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
