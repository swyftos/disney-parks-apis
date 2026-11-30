package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class v9 implements jm0.e<ko.h> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<ko.f> discoverySearchManagerProvider;
    private final jm0.j<oo.j> experienceRepositoryProvider;
    private final t9 module;
    private final jm0.j<ko.k> searchManagerProvider;
    private final jm0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;

    private v9(t9 t9Var, jm0.j<com.disney.wdpro.commons.utils.a> jVar, jm0.j<com.disney.wdpro.park.settings.u> jVar2, jm0.j<oo.j> jVar3, jm0.j<ko.f> jVar4, jm0.j<ko.k> jVar5) {
        this.module = t9Var;
        this.appVersionUtilsProvider = jVar;
        this.secretConfigProvider = jVar2;
        this.experienceRepositoryProvider = jVar3;
        this.discoverySearchManagerProvider = jVar4;
        this.searchManagerProvider = jVar5;
    }

    public static v9 a(t9 t9Var, jm0.j<com.disney.wdpro.commons.utils.a> jVar, jm0.j<com.disney.wdpro.park.settings.u> jVar2, jm0.j<oo.j> jVar3, jm0.j<ko.f> jVar4, jm0.j<ko.k> jVar5) {
        return new v9(t9Var, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ko.h c(t9 t9Var, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.settings.u uVar, oo.j jVar, ko.f fVar, ko.k kVar) {
        return (ko.h) jm0.i.e(t9Var.b(aVar, uVar, jVar, fVar, kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ko.h get() {
        return c(this.module, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.settings.u) this.secretConfigProvider.get(), (oo.j) this.experienceRepositoryProvider.get(), (ko.f) this.discoverySearchManagerProvider.get(), (ko.k) this.searchManagerProvider.get());
    }
}
