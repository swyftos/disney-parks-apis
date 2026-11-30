package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.network.ConnectivityMonitor;
import com.disney.id.android.network.OrchestrationGraphService;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import dl0.e;
import dl0.i;
import dl0.j;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideSiteConfigControllerFactory implements e<SiteConfigController> {
    private final j<Context> appContextProvider;
    private final j<ConnectivityMonitor> connectivityMonitorProvider;
    private final j<p0> defaultScopeProvider;
    private final j<OrchestrationGraphService> graphServiceProvider;
    private final j<IdentityConfig> identityConfigProvider;
    private final DIModule module;
    private final j<SiteConfigHolder> siteConfigHolderProvider;
    private final j<Stumper> stumperProvider;
    private final j<Telemetry> telemetryProvider;
    private final j<LocalStorage> unsecureStorageProvider;

    private DIModule_ProvideSiteConfigControllerFactory(DIModule dIModule, j<Context> jVar, j<LocalStorage> jVar2, j<IdentityConfig> jVar3, j<OrchestrationGraphService> jVar4, j<SiteConfigHolder> jVar5, j<Telemetry> jVar6, j<Stumper> jVar7, j<p0> jVar8, j<ConnectivityMonitor> jVar9) {
        this.module = dIModule;
        this.appContextProvider = jVar;
        this.unsecureStorageProvider = jVar2;
        this.identityConfigProvider = jVar3;
        this.graphServiceProvider = jVar4;
        this.siteConfigHolderProvider = jVar5;
        this.telemetryProvider = jVar6;
        this.stumperProvider = jVar7;
        this.defaultScopeProvider = jVar8;
        this.connectivityMonitorProvider = jVar9;
    }

    public static DIModule_ProvideSiteConfigControllerFactory create(DIModule dIModule, j<Context> jVar, j<LocalStorage> jVar2, j<IdentityConfig> jVar3, j<OrchestrationGraphService> jVar4, j<SiteConfigHolder> jVar5, j<Telemetry> jVar6, j<Stumper> jVar7, j<p0> jVar8, j<ConnectivityMonitor> jVar9) {
        return new DIModule_ProvideSiteConfigControllerFactory(dIModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static SiteConfigController provideSiteConfigController(DIModule dIModule, Context context, LocalStorage localStorage, IdentityConfig identityConfig, OrchestrationGraphService orchestrationGraphService, SiteConfigHolder siteConfigHolder, Telemetry telemetry, Stumper stumper, p0 p0Var, ConnectivityMonitor connectivityMonitor) {
        return (SiteConfigController) i.e(dIModule.provideSiteConfigController(context, localStorage, identityConfig, orchestrationGraphService, siteConfigHolder, telemetry, stumper, p0Var, connectivityMonitor));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SiteConfigController m201get() {
        return provideSiteConfigController(this.module, (Context) this.appContextProvider.get(), (LocalStorage) this.unsecureStorageProvider.get(), (IdentityConfig) this.identityConfigProvider.get(), (OrchestrationGraphService) this.graphServiceProvider.get(), (SiteConfigHolder) this.siteConfigHolderProvider.get(), (Telemetry) this.telemetryProvider.get(), (Stumper) this.stumperProvider.get(), (p0) this.defaultScopeProvider.get(), (ConnectivityMonitor) this.connectivityMonitorProvider.get());
    }
}
