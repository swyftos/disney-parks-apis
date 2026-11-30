package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class m2 implements jm0.e<l2> {
    private final jm0.j<wo.b> ctaProvider;
    private final jm0.j<wo.b> ctaProviderSecondRowProvider;
    private final jm0.j<vo.a<?>> providerProvider;

    private m2(jm0.j<vo.a<?>> jVar, jm0.j<wo.b> jVar2, jm0.j<wo.b> jVar3) {
        this.providerProvider = jVar;
        this.ctaProvider = jVar2;
        this.ctaProviderSecondRowProvider = jVar3;
    }

    public static m2 a(jm0.j<vo.a<?>> jVar, jm0.j<wo.b> jVar2, jm0.j<wo.b> jVar3) {
        return new m2(jVar, jVar2, jVar3);
    }

    public static l2 c(vo.a<?> aVar, wo.b bVar, wo.b bVar2) {
        return new l2(aVar, bVar, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l2 get() {
        return c((vo.a) this.providerProvider.get(), (wo.b) this.ctaProvider.get(), (wo.b) this.ctaProviderSecondRowProvider.get());
    }
}
