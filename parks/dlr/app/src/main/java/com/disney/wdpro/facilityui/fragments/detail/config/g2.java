package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class g2 implements tk0.e<f2> {
    private final tk0.j<ho.b> ctaProvider;
    private final tk0.j<ho.b> ctaProviderSecondRowProvider;
    private final tk0.j<go.a<?>> providerProvider;

    private g2(tk0.j<go.a<?>> jVar, tk0.j<ho.b> jVar2, tk0.j<ho.b> jVar3) {
        this.providerProvider = jVar;
        this.ctaProvider = jVar2;
        this.ctaProviderSecondRowProvider = jVar3;
    }

    public static g2 a(tk0.j<go.a<?>> jVar, tk0.j<ho.b> jVar2, tk0.j<ho.b> jVar3) {
        return new g2(jVar, jVar2, jVar3);
    }

    public static f2 c(go.a<?> aVar, ho.b bVar, ho.b bVar2) {
        return new f2(aVar, bVar, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f2 get() {
        return c((go.a) this.providerProvider.get(), (ho.b) this.ctaProvider.get(), (ho.b) this.ctaProviderSecondRowProvider.get());
    }
}
