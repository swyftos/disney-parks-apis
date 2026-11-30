package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

/* JADX INFO: loaded from: classes3.dex */
public final class g1 implements jm0.e<f1> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private g1(jm0.j<com.disney.wdpro.analytics.k> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static g1 a(jm0.j<com.disney.wdpro.analytics.k> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        return new g1(jVar, jVar2);
    }

    public static f1 c(com.disney.wdpro.analytics.k kVar, com.disney.wdpro.commons.utils.l lVar) {
        return new f1(kVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f1 get() {
        return c((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
