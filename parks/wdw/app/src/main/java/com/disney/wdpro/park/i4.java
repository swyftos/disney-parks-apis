package com.disney.wdpro.park;

import com.disney.wdpro.commons.config.api.RemoteConfigProvider;

/* JADX INFO: loaded from: classes22.dex */
public final class i4 implements jm0.e<RemoteConfigProvider> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<oo.j> experienceRepositoryProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDbProvider;
    private final n1 module;
    private final jm0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;

    private i4(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<com.disney.wdpro.park.settings.u> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3, jm0.j<oo.j> jVar4) {
        this.module = n1Var;
        this.finderDbProvider = jVar;
        this.secretConfigProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.experienceRepositoryProvider = jVar4;
    }

    public static i4 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<com.disney.wdpro.park.settings.u> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3, jm0.j<oo.j> jVar4) {
        return new i4(n1Var, jVar, jVar2, jVar3, jVar4);
    }

    public static RemoteConfigProvider c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.commons.utils.a aVar, oo.j jVar) {
        return (RemoteConfigProvider) jm0.i.e(n1Var.T0(wVar, uVar, aVar, jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteConfigProvider get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDbProvider.get(), (com.disney.wdpro.park.settings.u) this.secretConfigProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (oo.j) this.experienceRepositoryProvider.get());
    }
}
