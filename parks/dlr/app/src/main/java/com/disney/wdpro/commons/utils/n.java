package com.disney.wdpro.commons.utils;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class n implements tk0.e<l> {
    private final tk0.j<com.disney.wdpro.commons.n> appConfigProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.repository.b> glueTextProvider;

    private n(tk0.j<com.disney.wdpro.commons.repository.b> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<com.disney.wdpro.commons.n> jVar3) {
        this.glueTextProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.appConfigProvider = jVar3;
    }

    public static n a(tk0.j<com.disney.wdpro.commons.repository.b> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<com.disney.wdpro.commons.n> jVar3) {
        return new n(jVar, jVar2, jVar3);
    }

    public static l c(com.disney.wdpro.commons.repository.b bVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.commons.n nVar) {
        return new l(bVar, oVar, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((com.disney.wdpro.commons.repository.b) this.glueTextProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.commons.n) this.appConfigProvider.get());
    }
}
