package com.disney.id.android.uxproxy;

import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.network.ConnectivityMonitor;
import com.disney.id.android.network.DSLService;
import com.disney.id.android.session.Session;
import com.disney.id.android.telemetry.Telemetry;
import com.google.gson.Gson;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class IdentityDSLProvider_MembersInjector implements sk0.b<IdentityDSLProvider> {
    private final j<ConnectivityMonitor> connectivityMonitorProvider;
    private final j<DSLService> dslServiceProvider;
    private final j<Gson> gsonProvider;
    private final j<IdentityConfig> identityConfigProvider;
    private final j<Session> sessionProvider;
    private final j<SiteConfigController> siteConfigControllerProvider;
    private final j<SiteConfigHolder> siteConfigHolderProvider;
    private final j<Stumper> stumperProvider;
    private final j<Telemetry> telemetryProvider;

    private IdentityDSLProvider_MembersInjector(j<Telemetry> jVar, j<Stumper> jVar2, j<DSLService> jVar3, j<IdentityConfig> jVar4, j<Session> jVar5, j<SiteConfigHolder> jVar6, j<SiteConfigController> jVar7, j<Gson> jVar8, j<ConnectivityMonitor> jVar9) {
        this.telemetryProvider = jVar;
        this.stumperProvider = jVar2;
        this.dslServiceProvider = jVar3;
        this.identityConfigProvider = jVar4;
        this.sessionProvider = jVar5;
        this.siteConfigHolderProvider = jVar6;
        this.siteConfigControllerProvider = jVar7;
        this.gsonProvider = jVar8;
        this.connectivityMonitorProvider = jVar9;
    }

    public static sk0.b<IdentityDSLProvider> create(j<Telemetry> jVar, j<Stumper> jVar2, j<DSLService> jVar3, j<IdentityConfig> jVar4, j<Session> jVar5, j<SiteConfigHolder> jVar6, j<SiteConfigController> jVar7, j<Gson> jVar8, j<ConnectivityMonitor> jVar9) {
        return new IdentityDSLProvider_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectConnectivityMonitor(IdentityDSLProvider identityDSLProvider, ConnectivityMonitor connectivityMonitor) {
        identityDSLProvider.connectivityMonitor = connectivityMonitor;
    }

    public static void injectDslService(IdentityDSLProvider identityDSLProvider, DSLService dSLService) {
        identityDSLProvider.dslService = dSLService;
    }

    public static void injectGson(IdentityDSLProvider identityDSLProvider, Gson gson) {
        identityDSLProvider.gson = gson;
    }

    public static void injectIdentityConfig(IdentityDSLProvider identityDSLProvider, IdentityConfig identityConfig) {
        identityDSLProvider.identityConfig = identityConfig;
    }

    public static void injectSession(IdentityDSLProvider identityDSLProvider, Session session) {
        identityDSLProvider.session = session;
    }

    public static void injectSiteConfigController(IdentityDSLProvider identityDSLProvider, SiteConfigController siteConfigController) {
        identityDSLProvider.siteConfigController = siteConfigController;
    }

    public static void injectSiteConfigHolder(IdentityDSLProvider identityDSLProvider, SiteConfigHolder siteConfigHolder) {
        identityDSLProvider.siteConfigHolder = siteConfigHolder;
    }

    public static void injectStumper(IdentityDSLProvider identityDSLProvider, Stumper stumper) {
        identityDSLProvider.stumper = stumper;
    }

    public static void injectTelemetry(IdentityDSLProvider identityDSLProvider, Telemetry telemetry) {
        identityDSLProvider.telemetry = telemetry;
    }

    public void injectMembers(IdentityDSLProvider identityDSLProvider) {
        injectTelemetry(identityDSLProvider, (Telemetry) this.telemetryProvider.get());
        injectStumper(identityDSLProvider, (Stumper) this.stumperProvider.get());
        injectDslService(identityDSLProvider, (DSLService) this.dslServiceProvider.get());
        injectIdentityConfig(identityDSLProvider, (IdentityConfig) this.identityConfigProvider.get());
        injectSession(identityDSLProvider, (Session) this.sessionProvider.get());
        injectSiteConfigHolder(identityDSLProvider, (SiteConfigHolder) this.siteConfigHolderProvider.get());
        injectSiteConfigController(identityDSLProvider, (SiteConfigController) this.siteConfigControllerProvider.get());
        injectGson(identityDSLProvider, (Gson) this.gsonProvider.get());
        injectConnectivityMonitor(identityDSLProvider, (ConnectivityMonitor) this.connectivityMonitorProvider.get());
    }
}
