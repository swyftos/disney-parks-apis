package com.disney.wdpro.dlr.di;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class o2 implements tk0.e<com.disney.wdpro.park.settings.x> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<FlutterParkEngineManager> flutterParkEngineManagerProvider;
    private final a1 module;
    private final tk0.j<com.disney.wdpro.park.settings.u> parkLibSecretConfigProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<com.disney.wdpro.park.settings.a0> tripExploreNavBarOmnibusConfigProvider;

    private o2(a1 a1Var, tk0.j<com.disney.wdpro.park.settings.u> jVar, tk0.j<FlutterParkEngineManager> jVar2, tk0.j<RemoteConfiguration> jVar3, tk0.j<com.disney.wdpro.park.settings.a0> jVar4, tk0.j<com.disney.wdpro.commons.utils.a> jVar5) {
        this.module = a1Var;
        this.parkLibSecretConfigProvider = jVar;
        this.flutterParkEngineManagerProvider = jVar2;
        this.remoteConfigurationProvider = jVar3;
        this.tripExploreNavBarOmnibusConfigProvider = jVar4;
        this.appVersionUtilsProvider = jVar5;
    }

    public static o2 a(a1 a1Var, tk0.j<com.disney.wdpro.park.settings.u> jVar, tk0.j<FlutterParkEngineManager> jVar2, tk0.j<RemoteConfiguration> jVar3, tk0.j<com.disney.wdpro.park.settings.a0> jVar4, tk0.j<com.disney.wdpro.commons.utils.a> jVar5) {
        return new o2(a1Var, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.park.settings.x c(a1 a1Var, com.disney.wdpro.park.settings.u uVar, FlutterParkEngineManager flutterParkEngineManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.park.settings.a0 a0Var, com.disney.wdpro.commons.utils.a aVar) {
        return (com.disney.wdpro.park.settings.x) tk0.i.e(a1Var.P(uVar, flutterParkEngineManager, remoteConfiguration, a0Var, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.settings.x get() {
        return c(this.module, (com.disney.wdpro.park.settings.u) this.parkLibSecretConfigProvider.get(), (FlutterParkEngineManager) this.flutterParkEngineManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.park.settings.a0) this.tripExploreNavBarOmnibusConfigProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
