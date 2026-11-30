package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.config.api.RemoteConfigProvider;

/* JADX INFO: loaded from: classes32.dex */
public final class v implements jm0.e<Vendomatic> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<en.a> decryptionHandlerProvider;
    private final d module;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<com.disney.wdpro.park.settings.t> parkLibEnvironmentProvider;
    private final jm0.j<RemoteConfigProvider> remoteConfigProvider;

    private v(d dVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2, jm0.j<com.disney.wdpro.park.settings.t> jVar3, jm0.j<com.disney.wdpro.commons.utils.a> jVar4, jm0.j<en.a> jVar5, jm0.j<RemoteConfigProvider> jVar6) {
        this.module = dVar;
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.parkLibEnvironmentProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
        this.decryptionHandlerProvider = jVar5;
        this.remoteConfigProvider = jVar6;
    }

    public static v a(d dVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2, jm0.j<com.disney.wdpro.park.settings.t> jVar3, jm0.j<com.disney.wdpro.commons.utils.a> jVar4, jm0.j<en.a> jVar5, jm0.j<RemoteConfigProvider> jVar6) {
        return new v(dVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static Vendomatic c(d dVar, Context context, com.disney.wdpro.commons.n nVar, com.disney.wdpro.park.settings.t tVar, com.disney.wdpro.commons.utils.a aVar, en.a aVar2, RemoteConfigProvider remoteConfigProvider) {
        return (Vendomatic) jm0.i.e(dVar.r(context, nVar, tVar, aVar, aVar2, remoteConfigProvider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Vendomatic get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (com.disney.wdpro.park.settings.t) this.parkLibEnvironmentProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (en.a) this.decryptionHandlerProvider.get(), (RemoteConfigProvider) this.remoteConfigProvider.get());
    }
}
