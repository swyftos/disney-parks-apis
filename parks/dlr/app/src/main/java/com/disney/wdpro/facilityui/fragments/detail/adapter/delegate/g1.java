package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class g1 implements tk0.e<f1> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private g1(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static g1 a(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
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
