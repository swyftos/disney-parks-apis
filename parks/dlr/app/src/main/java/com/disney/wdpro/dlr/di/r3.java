package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class r3 implements tk0.e<un.h> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<un.f> discoverySearchManagerProvider;
    private final tk0.j<yn.i> experienceRepositoryProvider;
    private final p3 module;
    private final tk0.j<un.k> searchManagerProvider;
    private final tk0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;

    private r3(p3 p3Var, tk0.j<com.disney.wdpro.commons.utils.a> jVar, tk0.j<com.disney.wdpro.park.settings.u> jVar2, tk0.j<yn.i> jVar3, tk0.j<un.f> jVar4, tk0.j<un.k> jVar5) {
        this.module = p3Var;
        this.appVersionUtilsProvider = jVar;
        this.secretConfigProvider = jVar2;
        this.experienceRepositoryProvider = jVar3;
        this.discoverySearchManagerProvider = jVar4;
        this.searchManagerProvider = jVar5;
    }

    public static r3 a(p3 p3Var, tk0.j<com.disney.wdpro.commons.utils.a> jVar, tk0.j<com.disney.wdpro.park.settings.u> jVar2, tk0.j<yn.i> jVar3, tk0.j<un.f> jVar4, tk0.j<un.k> jVar5) {
        return new r3(p3Var, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static un.h c(p3 p3Var, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.settings.u uVar, yn.i iVar, un.f fVar, un.k kVar) {
        return (un.h) tk0.i.e(p3Var.b(aVar, uVar, iVar, fVar, kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public un.h get() {
        return c(this.module, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.settings.u) this.secretConfigProvider.get(), (yn.i) this.experienceRepositoryProvider.get(), (un.f) this.discoverySearchManagerProvider.get(), (un.k) this.searchManagerProvider.get());
    }
}
