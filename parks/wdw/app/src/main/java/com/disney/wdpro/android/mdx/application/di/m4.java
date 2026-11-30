package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class m4 implements jm0.e<com.disney.wdpro.facilityui.fragments.detail.config.h> {
    private final jm0.j<wo.b> ctaProvider;
    private final jm0.j<wo.b> ctaProviderSecondRowProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.config.c2> mobileOrderFinderConfigProvider;
    private final k3 module;
    private final jm0.j<vo.a.a> providerProvider;

    private m4(k3 k3Var, jm0.j<vo.a.a> jVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.config.c2> jVar2, jm0.j<wo.b> jVar3, jm0.j<wo.b> jVar4) {
        this.module = k3Var;
        this.providerProvider = jVar;
        this.mobileOrderFinderConfigProvider = jVar2;
        this.ctaProvider = jVar3;
        this.ctaProviderSecondRowProvider = jVar4;
    }

    public static m4 a(k3 k3Var, jm0.j<vo.a.a> jVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.config.c2> jVar2, jm0.j<wo.b> jVar3, jm0.j<wo.b> jVar4) {
        return new m4(k3Var, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.facilityui.fragments.detail.config.h c(k3 k3Var, vo.a.a aVar, com.disney.wdpro.facilityui.fragments.detail.config.c2 c2Var, wo.b bVar, wo.b bVar2) {
        return (com.disney.wdpro.facilityui.fragments.detail.config.h) jm0.i.e(k3Var.F(aVar, c2Var, bVar, bVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.detail.config.h get() {
        return c(this.module, (vo.a.a) this.providerProvider.get(), (com.disney.wdpro.facilityui.fragments.detail.config.c2) this.mobileOrderFinderConfigProvider.get(), (wo.b) this.ctaProvider.get(), (wo.b) this.ctaProviderSecondRowProvider.get());
    }
}
