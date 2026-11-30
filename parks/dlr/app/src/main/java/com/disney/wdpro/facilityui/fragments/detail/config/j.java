package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class j implements tk0.e<i> {
    private final tk0.j<ho.b> ctaProvider;
    private final tk0.j<ho.b> ctaProviderSecondRowProvider;
    private final tk0.j<e2> mobileOrderFinderConfigProvider;
    private final tk0.j<go.a<?>> providerProvider;

    private j(tk0.j<go.a<?>> jVar, tk0.j<e2> jVar2, tk0.j<ho.b> jVar3, tk0.j<ho.b> jVar4) {
        this.providerProvider = jVar;
        this.mobileOrderFinderConfigProvider = jVar2;
        this.ctaProvider = jVar3;
        this.ctaProviderSecondRowProvider = jVar4;
    }

    public static j a(tk0.j<go.a<?>> jVar, tk0.j<e2> jVar2, tk0.j<ho.b> jVar3, tk0.j<ho.b> jVar4) {
        return new j(jVar, jVar2, jVar3, jVar4);
    }

    public static i c(go.a<?> aVar, e2 e2Var, ho.b bVar, ho.b bVar2) {
        return new i(aVar, e2Var, bVar, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((go.a) this.providerProvider.get(), (e2) this.mobileOrderFinderConfigProvider.get(), (ho.b) this.ctaProvider.get(), (ho.b) this.ctaProviderSecondRowProvider.get());
    }
}
