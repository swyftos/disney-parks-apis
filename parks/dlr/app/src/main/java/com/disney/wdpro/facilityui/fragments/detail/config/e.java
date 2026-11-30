package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class e implements tk0.e<d> {
    private final tk0.j<ho.b> ctaProvider;
    private final tk0.j<ho.b> ctaProviderSecondRowProvider;
    private final tk0.j<go.a<?>> providerProvider;

    private e(tk0.j<go.a<?>> jVar, tk0.j<ho.b> jVar2, tk0.j<ho.b> jVar3) {
        this.providerProvider = jVar;
        this.ctaProvider = jVar2;
        this.ctaProviderSecondRowProvider = jVar3;
    }

    public static e a(tk0.j<go.a<?>> jVar, tk0.j<ho.b> jVar2, tk0.j<ho.b> jVar3) {
        return new e(jVar, jVar2, jVar3);
    }

    public static d c(go.a<?> aVar, ho.b bVar, ho.b bVar2) {
        return new d(aVar, bVar, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((go.a) this.providerProvider.get(), (ho.b) this.ctaProvider.get(), (ho.b) this.ctaProviderSecondRowProvider.get());
    }
}
