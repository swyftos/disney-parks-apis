package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class e0 implements tk0.e<d0> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private e0(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static e0 a(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        return new e0(jVar, jVar2);
    }

    public static d0 c(com.disney.wdpro.analytics.k kVar) {
        return new d0(kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d0 get() {
        d0 d0VarC = c((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        f0.a(d0VarC, (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
        return d0VarC;
    }
}
