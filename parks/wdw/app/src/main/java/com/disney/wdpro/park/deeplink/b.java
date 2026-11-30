package com.disney.wdpro.park.deeplink;

/* JADX INFO: loaded from: classes22.dex */
public final class b implements jm0.e<a> {
    private final jm0.j<h> branchIoEnvironmentProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<com.disney.wdpro.park.settings.u> parkLibSecretConfigProvider;

    private b(jm0.j<com.disney.wdpro.commons.n> jVar, jm0.j<h> jVar2, jm0.j<com.disney.wdpro.park.settings.u> jVar3) {
        this.parkAppConfigurationProvider = jVar;
        this.branchIoEnvironmentProvider = jVar2;
        this.parkLibSecretConfigProvider = jVar3;
    }

    public static b a(jm0.j<com.disney.wdpro.commons.n> jVar, jm0.j<h> jVar2, jm0.j<com.disney.wdpro.park.settings.u> jVar3) {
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
