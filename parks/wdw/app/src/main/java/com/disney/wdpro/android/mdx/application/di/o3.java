package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class o3 implements jm0.e<com.disney.wdpro.facilityui.fragments.detail.config.a> {
    private final jm0.j<wo.b> ctaProvider;
    private final jm0.j<wo.b> ctaProviderSecondRowProvider;
    private final k3 module;
    private final jm0.j<vo.a.a> providerProvider;

    private o3(k3 k3Var, jm0.j<vo.a.a> jVar, jm0.j<wo.b> jVar2, jm0.j<wo.b> jVar3) {
        this.module = k3Var;
        this.providerProvider = jVar;
        this.ctaProvider = jVar2;
        this.ctaProviderSecondRowProvider = jVar3;
    }

    public static o3 a(k3 k3Var, jm0.j<vo.a.a> jVar, jm0.j<wo.b> jVar2, jm0.j<wo.b> jVar3) {
        return new o3(k3Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.facilityui.fragments.detail.config.a c(k3 k3Var, vo.a.a aVar, wo.b bVar, wo.b bVar2) {
        return (com.disney.wdpro.facilityui.fragments.detail.config.a) jm0.i.e(k3Var.h(aVar, bVar, bVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.detail.config.a get() {
        return c(this.module, (vo.a.a) this.providerProvider.get(), (wo.b) this.ctaProvider.get(), (wo.b) this.ctaProviderSecondRowProvider.get());
    }
}
