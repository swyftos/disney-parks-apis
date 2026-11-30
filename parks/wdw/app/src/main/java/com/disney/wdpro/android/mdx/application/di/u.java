package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;

/* JADX INFO: loaded from: classes32.dex */
public final class u implements jm0.e<com.disney.wdpro.park.settings.x> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<FlutterParkEngineManager> flutterParkEngineManagerProvider;
    private final d module;
    private final jm0.j<com.disney.wdpro.park.settings.u> parkLibSecretConfigProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<com.disney.wdpro.park.settings.b0> tripExploreNavBarOmnibusConfigProvider;

    private u(d dVar, jm0.j<com.disney.wdpro.park.settings.u> jVar, jm0.j<FlutterParkEngineManager> jVar2, jm0.j<RemoteConfiguration> jVar3, jm0.j<com.disney.wdpro.park.settings.b0> jVar4, jm0.j<com.disney.wdpro.commons.utils.a> jVar5) {
        this.module = dVar;
        this.parkLibSecretConfigProvider = jVar;
        this.flutterParkEngineManagerProvider = jVar2;
        this.remoteConfigurationProvider = jVar3;
        this.tripExploreNavBarOmnibusConfigProvider = jVar4;
        this.appVersionUtilsProvider = jVar5;
    }

    public static u a(d dVar, jm0.j<com.disney.wdpro.park.settings.u> jVar, jm0.j<FlutterParkEngineManager> jVar2, jm0.j<RemoteConfiguration> jVar3, jm0.j<com.disney.wdpro.park.settings.b0> jVar4, jm0.j<com.disney.wdpro.commons.utils.a> jVar5) {
        return new u(dVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.park.settings.x c(d dVar, com.disney.wdpro.park.settings.u uVar, FlutterParkEngineManager flutterParkEngineManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.park.settings.b0 b0Var, com.disney.wdpro.commons.utils.a aVar) {
        return (com.disney.wdpro.park.settings.x) jm0.i.e(dVar.q(uVar, flutterParkEngineManager, remoteConfiguration, b0Var, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.settings.x get() {
        return c(this.module, (com.disney.wdpro.park.settings.u) this.parkLibSecretConfigProvider.get(), (FlutterParkEngineManager) this.flutterParkEngineManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.park.settings.b0) this.tripExploreNavBarOmnibusConfigProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
