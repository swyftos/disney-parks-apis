package com.disney.wdpro.park.deeplink;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class b implements tk0.e<a> {
    private final tk0.j<h> branchIoEnvironmentProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<com.disney.wdpro.park.settings.u> parkLibSecretConfigProvider;

    private b(tk0.j<com.disney.wdpro.commons.n> jVar, tk0.j<h> jVar2, tk0.j<com.disney.wdpro.park.settings.u> jVar3) {
        this.parkAppConfigurationProvider = jVar;
        this.branchIoEnvironmentProvider = jVar2;
        this.parkLibSecretConfigProvider = jVar3;
    }

    public static b a(tk0.j<com.disney.wdpro.commons.n> jVar, tk0.j<h> jVar2, tk0.j<com.disney.wdpro.park.settings.u> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(com.disney.wdpro.commons.n nVar, h hVar, com.disney.wdpro.park.settings.u uVar) {
        return new a(nVar, hVar, uVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (h) this.branchIoEnvironmentProvider.get(), (com.disney.wdpro.park.settings.u) this.parkLibSecretConfigProvider.get());
    }
}
