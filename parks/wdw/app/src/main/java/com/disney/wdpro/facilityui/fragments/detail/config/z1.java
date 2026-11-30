package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class z1 implements jm0.e<y1> {
    private final jm0.j<wo.b> ctaProvider;
    private final jm0.j<wo.b> ctaProviderSecondRowProvider;
    private final jm0.j<vo.a<?>> providerProvider;

    private z1(jm0.j<vo.a<?>> jVar, jm0.j<wo.b> jVar2, jm0.j<wo.b> jVar3) {
        this.providerProvider = jVar;
        this.ctaProvider = jVar2;
        this.ctaProviderSecondRowProvider = jVar3;
    }

    public static z1 a(jm0.j<vo.a<?>> jVar, jm0.j<wo.b> jVar2, jm0.j<wo.b> jVar3) {
        return new z1(jVar, jVar2, jVar3);
    }

    public static y1 c(vo.a<?> aVar, wo.b bVar, wo.b bVar2) {
        return new y1(aVar, bVar, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y1 get() {
        return c((vo.a) this.providerProvider.get(), (wo.b) this.ctaProvider.get(), (wo.b) this.ctaProviderSecondRowProvider.get());
    }
}
