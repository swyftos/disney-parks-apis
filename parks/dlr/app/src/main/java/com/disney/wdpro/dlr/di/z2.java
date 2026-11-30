package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.config.api.RemoteConfigProvider;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class z2 implements tk0.e<Vendomatic> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<lm.a> decryptionHandlerProvider;
    private final a1 module;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<com.disney.wdpro.park.settings.t> parkLibEnvironmentProvider;
    private final tk0.j<RemoteConfigProvider> remoteConfigProvider;

    private z2(a1 a1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2, tk0.j<com.disney.wdpro.park.settings.t> jVar3, tk0.j<com.disney.wdpro.commons.utils.a> jVar4, tk0.j<lm.a> jVar5, tk0.j<RemoteConfigProvider> jVar6) {
        this.module = a1Var;
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.parkLibEnvironmentProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
        this.decryptionHandlerProvider = jVar5;
        this.remoteConfigProvider = jVar6;
    }

    public static z2 a(a1 a1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2, tk0.j<com.disney.wdpro.park.settings.t> jVar3, tk0.j<com.disney.wdpro.commons.utils.a> jVar4, tk0.j<lm.a> jVar5, tk0.j<RemoteConfigProvider> jVar6) {
        return new z2(a1Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static Vendomatic c(a1 a1Var, Context context, com.disney.wdpro.commons.n nVar, com.disney.wdpro.park.settings.t tVar, com.disney.wdpro.commons.utils.a aVar, lm.a aVar2, RemoteConfigProvider remoteConfigProvider) {
        return (Vendomatic) tk0.i.e(a1Var.a0(context, nVar, tVar, aVar, aVar2, remoteConfigProvider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Vendomatic get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (com.disney.wdpro.park.settings.t) this.parkLibEnvironmentProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (lm.a) this.decryptionHandlerProvider.get(), (RemoteConfigProvider) this.remoteConfigProvider.get());
    }
}
