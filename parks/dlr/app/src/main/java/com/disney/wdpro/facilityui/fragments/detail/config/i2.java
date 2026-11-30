package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class i2 implements tk0.e<h2> {
    private final tk0.j<ho.b> ctaProvider;
    private final tk0.j<ho.b> ctaProviderSecondRowProvider;
    private final tk0.j<go.a<?>> providerProvider;

    private i2(tk0.j<go.a<?>> jVar, tk0.j<ho.b> jVar2, tk0.j<ho.b> jVar3) {
        this.providerProvider = jVar;
        this.ctaProvider = jVar2;
        this.ctaProviderSecondRowProvider = jVar3;
    }

    public static i2 a(tk0.j<go.a<?>> jVar, tk0.j<ho.b> jVar2, tk0.j<ho.b> jVar3) {
        return new i2(jVar, jVar2, jVar3);
    }

    public static h2 c(go.a<?> aVar, ho.b bVar, ho.b bVar2) {
        return new h2(aVar, bVar, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h2 get() {
        return c((go.a) this.providerProvider.get(), (ho.b) this.ctaProvider.get(), (ho.b) this.ctaProviderSecondRowProvider.get());
    }
}
