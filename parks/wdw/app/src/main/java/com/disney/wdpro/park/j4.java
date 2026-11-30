package com.disney.wdpro.park;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.config.api.RemoteConfigProvider;

/* JADX INFO: loaded from: classes22.dex */
public final class j4 implements jm0.e<RemoteConfiguration> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDbProvider;
    private final jm0.j<com.disney.wdpro.park.feature_flags.a> launchDarklyClientManagerProvider;
    private final n1 module;
    private final jm0.j<RemoteConfigProvider> remoteConfigProvider;
    private final jm0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;
    private final jm0.j<Vendomatic> vendomaticProvider;

    private j4(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<RemoteConfigProvider> jVar2, jm0.j<Vendomatic> jVar3, jm0.j<com.disney.wdpro.park.settings.u> jVar4, jm0.j<com.disney.wdpro.park.feature_flags.a> jVar5) {
        this.module = n1Var;
        this.finderDbProvider = jVar;
        this.remoteConfigProvider = jVar2;
        this.vendomaticProvider = jVar3;
        this.secretConfigProvider = jVar4;
        this.launchDarklyClientManagerProvider = jVar5;
    }

    public static j4 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<RemoteConfigProvider> jVar2, jm0.j<Vendomatic> jVar3, jm0.j<com.disney.wdpro.park.settings.u> jVar4, jm0.j<com.disney.wdpro.park.feature_flags.a> jVar5) {
        return new j4(n1Var, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static RemoteConfiguration c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar, RemoteConfigProvider remoteConfigProvider, Vendomatic vendomatic, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.park.feature_flags.a aVar) {
        return (RemoteConfiguration) jm0.i.e(n1Var.U0(wVar, remoteConfigProvider, vendomatic, uVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteConfiguration get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDbProvider.get(), (RemoteConfigProvider) this.remoteConfigProvider.get(), (Vendomatic) this.vendomaticProvider.get(), (com.disney.wdpro.park.settings.u) this.secretConfigProvider.get(), (com.disney.wdpro.park.feature_flags.a) this.launchDarklyClientManagerProvider.get());
    }
}
