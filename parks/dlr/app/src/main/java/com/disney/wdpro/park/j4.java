package com.disney.wdpro.park;

import com.disney.wdpro.commons.config.api.RemoteConfigProvider;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class j4 implements tk0.e<RemoteConfigProvider> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<yn.i> experienceRepositoryProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDbProvider;
    private final n1 module;
    private final tk0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;

    private j4(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<com.disney.wdpro.park.settings.u> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<yn.i> jVar4) {
        this.module = n1Var;
        this.finderDbProvider = jVar;
        this.secretConfigProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.experienceRepositoryProvider = jVar4;
    }

    public static j4 a(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<com.disney.wdpro.park.settings.u> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<yn.i> jVar4) {
        return new j4(n1Var, jVar, jVar2, jVar3, jVar4);
    }

    public static RemoteConfigProvider c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.commons.utils.a aVar, yn.i iVar) {
        return (RemoteConfigProvider) tk0.i.e(n1Var.U0(wVar, uVar, aVar, iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteConfigProvider get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDbProvider.get(), (com.disney.wdpro.park.settings.u) this.secretConfigProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (yn.i) this.experienceRepositoryProvider.get());
    }
}
