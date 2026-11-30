package com.disney.id.android.core.oidc;

import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.session.SessionProviderHolder;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.network.ConnectivityMonitor;
import com.disney.id.android.network.IdentityProviderService;
import com.disney.id.android.network.OrchestrationGraphService;
import com.disney.id.android.session.Session;
import com.disney.id.android.telemetry.Telemetry;
import com.google.gson.Gson;
import javax.inject.Provider;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class IdentityOIDCHandler_MembersInjector implements b<IdentityOIDCHandler> {
    private final j<ConnectivityMonitor> connectivityMonitorProvider;
    private final j<RegisteredDeviceHolder> deviceHolderProvider;
    private final j<OrchestrationGraphService> graphServiceProvider;
    private final j<Gson> gsonProvider;
    private final j<IdentityConfig> identityConfigProvider;
    private final j<IdentityProviderService> identityProviderServiceProvider;
    private final j<ServerTimeHolder> serverTimeHolderProvider;
    private final j<Session> sessionProvider;
    private final j<SessionProviderHolder> sessionProviderHolderProvider;
    private final j<SiteConfigHolder> siteConfigHolderProvider;
    private final j<Stumper> stumperProvider;
    private final j<SWID> swidProvider;
    private final j<Telemetry> telemetryProvider;

    private IdentityOIDCHandler_MembersInjector(j<IdentityConfig> jVar, j<Stumper> jVar2, j<Telemetry> jVar3, j<IdentityProviderService> jVar4, j<OrchestrationGraphService> jVar5, j<Session> jVar6, j<RegisteredDeviceHolder> jVar7, j<SiteConfigHolder> jVar8, j<SessionProviderHolder> jVar9, j<SWID> jVar10, j<Gson> jVar11, j<ConnectivityMonitor> jVar12, j<ServerTimeHolder> jVar13) {
        this.identityConfigProvider = jVar;
        this.stumperProvider = jVar2;
        this.telemetryProvider = jVar3;
        this.identityProviderServiceProvider = jVar4;
        this.graphServiceProvider = jVar5;
        this.sessionProvider = jVar6;
        this.deviceHolderProvider = jVar7;
        this.siteConfigHolderProvider = jVar8;
        this.sessionProviderHolderProvider = jVar9;
        this.swidProvider = jVar10;
        this.gsonProvider = jVar11;
        this.connectivityMonitorProvider = jVar12;
        this.serverTimeHolderProvider = jVar13;
    }

    public static b<IdentityOIDCHandler> create(j<IdentityConfig> jVar, j<Stumper> jVar2, j<Telemetry> jVar3, j<IdentityProviderService> jVar4, j<OrchestrationGraphService> jVar5, j<Session> jVar6, j<RegisteredDeviceHolder> jVar7, j<SiteConfigHolder> jVar8, j<SessionProviderHolder> jVar9, j<SWID> jVar10, j<Gson> jVar11, j<ConnectivityMonitor> jVar12, j<ServerTimeHolder> jVar13) {
        return new IdentityOIDCHandler_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectConnectivityMonitor(IdentityOIDCHandler identityOIDCHandler, ConnectivityMonitor connectivityMonitor) {
        identityOIDCHandler.connectivityMonitor = connectivityMonitor;
    }

    public static void injectDeviceHolder(IdentityOIDCHandler identityOIDCHandler, RegisteredDeviceHolder registeredDeviceHolder) {
        identityOIDCHandler.deviceHolder = registeredDeviceHolder;
    }

    public static void injectGraphService(IdentityOIDCHandler identityOIDCHandler, OrchestrationGraphService orchestrationGraphService) {
        identityOIDCHandler.graphService = orchestrationGraphService;
    }

    public static void injectGson(IdentityOIDCHandler identityOIDCHandler, Gson gson) {
        identityOIDCHandler.gson = gson;
    }

    public static void injectIdentityConfig(IdentityOIDCHandler identityOIDCHandler, IdentityConfig identityConfig) {
        identityOIDCHandler.identityConfig = identityConfig;
    }

    public static void injectIdentityProviderService(IdentityOIDCHandler identityOIDCHandler, IdentityProviderService identityProviderService) {
        identityOIDCHandler.identityProviderService = identityProviderService;
    }

    public static void injectServerTimeHolder(IdentityOIDCHandler identityOIDCHandler, ServerTimeHolder serverTimeHolder) {
        identityOIDCHandler.serverTimeHolder = serverTimeHolder;
    }

    public static void injectSession(IdentityOIDCHandler identityOIDCHandler, Provider<Session> provider) {
        identityOIDCHandler.session = provider;
    }

    public static void injectSessionProviderHolder(IdentityOIDCHandler identityOIDCHandler, SessionProviderHolder sessionProviderHolder) {
        identityOIDCHandler.sessionProviderHolder = sessionProviderHolder;
    }

    public static void injectSiteConfigHolder(IdentityOIDCHandler identityOIDCHandler, SiteConfigHolder siteConfigHolder) {
        identityOIDCHandler.siteConfigHolder = siteConfigHolder;
    }

    public static void injectStumper(IdentityOIDCHandler identityOIDCHandler, Stumper stumper) {
        identityOIDCHandler.stumper = stumper;
    }

    public static void injectSwid(IdentityOIDCHandler identityOIDCHandler, SWID swid) {
        identityOIDCHandler.swid = swid;
    }

    public static void injectTelemetry(IdentityOIDCHandler identityOIDCHandler, Telemetry telemetry) {
        identityOIDCHandler.telemetry = telemetry;
    }

    public void injectMembers(IdentityOIDCHandler identityOIDCHandler) {
        injectIdentityConfig(identityOIDCHandler, (IdentityConfig) this.identityConfigProvider.get());
        injectStumper(identityOIDCHandler, (Stumper) this.stumperProvider.get());
        injectTelemetry(identityOIDCHandler, (Telemetry) this.telemetryProvider.get());
        injectIdentityProviderService(identityOIDCHandler, (IdentityProviderService) this.identityProviderServiceProvider.get());
        injectGraphService(identityOIDCHandler, (OrchestrationGraphService) this.graphServiceProvider.get());
        injectSession(identityOIDCHandler, this.sessionProvider);
        injectDeviceHolder(identityOIDCHandler, (RegisteredDeviceHolder) this.deviceHolderProvider.get());
        injectSiteConfigHolder(identityOIDCHandler, (SiteConfigHolder) this.siteConfigHolderProvider.get());
        injectSessionProviderHolder(identityOIDCHandler, (SessionProviderHolder) this.sessionProviderHolderProvider.get());
        injectSwid(identityOIDCHandler, (SWID) this.swidProvider.get());
        injectGson(identityOIDCHandler, (Gson) this.gsonProvider.get());
        injectConnectivityMonitor(identityOIDCHandler, (ConnectivityMonitor) this.connectivityMonitorProvider.get());
        injectServerTimeHolder(identityOIDCHandler, (ServerTimeHolder) this.serverTimeHolderProvider.get());
    }
}
