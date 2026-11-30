package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements jm0.e<i> {
    private final jm0.j<wo.b> ctaProvider;
    private final jm0.j<wo.b> ctaProviderSecondRowProvider;
    private final jm0.j<vo.a<?>> providerProvider;

    private j(jm0.j<vo.a<?>> jVar, jm0.j<wo.b> jVar2, jm0.j<wo.b> jVar3) {
        this.providerProvider = jVar;
        this.ctaProvider = jVar2;
        this.ctaProviderSecondRowProvider = jVar3;
    }

    public static j a(jm0.j<vo.a<?>> jVar, jm0.j<wo.b> jVar2, jm0.j<wo.b> jVar3) {
        return new j(jVar, jVar2, jVar3);
    }

    public static i c(vo.a<?> aVar, wo.b bVar, wo.b bVar2) {
        return new i(aVar, bVar, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((vo.a) this.providerProvider.get(), (wo.b) this.ctaProvider.get(), (wo.b) this.ctaProviderSecondRowProvider.get());
    }
}
