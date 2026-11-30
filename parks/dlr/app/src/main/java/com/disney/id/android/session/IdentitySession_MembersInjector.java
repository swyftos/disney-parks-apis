package com.disney.id.android.session;

import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.oidc.OIDCHandler;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.session.SessionProviderHolder;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.core.token.TokenHolder;
import com.disney.id.android.core.user.UserHolder;
import com.disney.id.android.core.utilities.DeviceClock;
import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.network.ConnectivityMonitor;
import com.disney.id.android.network.IdentityProviderService;
import com.disney.id.android.network.OrchestrationGraphService;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import com.google.gson.Gson;
import javax.inject.Named;
import kotlinx.coroutines.p0;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class IdentitySession_MembersInjector implements sk0.b<IdentitySession> {
    private final j<ConnectivityMonitor> connectivityMonitorProvider;
    private final j<p0> defaultScopeProvider;
    private final j<DeviceClock> deviceClockProvider;
    private final j<p0> enrichScopeProvider;
    private final j<OrchestrationGraphService> graphServiceProvider;
    private final j<Gson> gsonProvider;
    private final j<IdentityConfig> identityConfigProvider;
    private final j<IdentityProviderService> identityProviderServiceProvider;
    private final j<OIDCHandler> oidcHandlerProvider;
    private final j<p0> refreshTokenScopeProvider;
    private final j<RegisteredDeviceHolder> registeredDeviceHolderProvider;
    private final j<LocalStorage> secureStorageProvider;
    private final j<ServerTimeHolder> serverTimeHolderProvider;
    private final j<SessionProviderHolder> sessionProviderHolderProvider;
    private final j<SiteConfigHolder> siteConfigHolderProvider;
    private final j<Stumper> stumperProvider;
    private final j<SWID> swidProvider;
    private final j<Telemetry> telemetryProvider;
    private final j<TokenHolder> tokenHolderProvider;
    private final j<LocalStorage> unsecureStorageProvider;
    private final j<UserHolder> userHolderProvider;

    private IdentitySession_MembersInjector(j<UserHolder> jVar, j<Gson> jVar2, j<LocalStorage> jVar3, j<LocalStorage> jVar4, j<SWID> jVar5, j<Stumper> jVar6, j<Telemetry> jVar7, j<IdentityConfig> jVar8, j<p0> jVar9, j<IdentityProviderService> jVar10, j<OrchestrationGraphService> jVar11, j<SiteConfigHolder> jVar12, j<p0> jVar13, j<p0> jVar14, j<RegisteredDeviceHolder> jVar15, j<TokenHolder> jVar16, j<SessionProviderHolder> jVar17, j<OIDCHandler> jVar18, j<ConnectivityMonitor> jVar19, j<ServerTimeHolder> jVar20, j<DeviceClock> jVar21) {
        this.userHolderProvider = jVar;
        this.gsonProvider = jVar2;
        this.secureStorageProvider = jVar3;
        this.unsecureStorageProvider = jVar4;
        this.swidProvider = jVar5;
        this.stumperProvider = jVar6;
        this.telemetryProvider = jVar7;
        this.identityConfigProvider = jVar8;
        this.defaultScopeProvider = jVar9;
        this.identityProviderServiceProvider = jVar10;
        this.graphServiceProvider = jVar11;
        this.siteConfigHolderProvider = jVar12;
        this.refreshTokenScopeProvider = jVar13;
        this.enrichScopeProvider = jVar14;
        this.registeredDeviceHolderProvider = jVar15;
        this.tokenHolderProvider = jVar16;
        this.sessionProviderHolderProvider = jVar17;
        this.oidcHandlerProvider = jVar18;
        this.connectivityMonitorProvider = jVar19;
        this.serverTimeHolderProvider = jVar20;
        this.deviceClockProvider = jVar21;
    }

    public static sk0.b<IdentitySession> create(j<UserHolder> jVar, j<Gson> jVar2, j<LocalStorage> jVar3, j<LocalStorage> jVar4, j<SWID> jVar5, j<Stumper> jVar6, j<Telemetry> jVar7, j<IdentityConfig> jVar8, j<p0> jVar9, j<IdentityProviderService> jVar10, j<OrchestrationGraphService> jVar11, j<SiteConfigHolder> jVar12, j<p0> jVar13, j<p0> jVar14, j<RegisteredDeviceHolder> jVar15, j<TokenHolder> jVar16, j<SessionProviderHolder> jVar17, j<OIDCHandler> jVar18, j<ConnectivityMonitor> jVar19, j<ServerTimeHolder> jVar20, j<DeviceClock> jVar21) {
        return new IdentitySession_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21);
    }

    public static void injectConnectivityMonitor(IdentitySession identitySession, ConnectivityMonitor connectivityMonitor) {
        identitySession.connectivityMonitor = connectivityMonitor;
    }

    public static void injectDefaultScope(IdentitySession identitySession, p0 p0Var) {
        identitySession.defaultScope = p0Var;
    }

    public static void injectDeviceClock(IdentitySession identitySession, DeviceClock deviceClock) {
        identitySession.deviceClock = deviceClock;
    }

    @Named(DIModule.ENRICH_SCOPE)
    public static void injectEnrichScope(IdentitySession identitySession, p0 p0Var) {
        identitySession.enrichScope = p0Var;
    }

    public static void injectGraphService(IdentitySession identitySession, OrchestrationGraphService orchestrationGraphService) {
        identitySession.graphService = orchestrationGraphService;
    }

    @Named(DIModule.STANDARD_GSON)
    public static void injectGson(IdentitySession identitySession, Gson gson) {
        identitySession.gson = gson;
    }

    public static void injectIdentityConfig(IdentitySession identitySession, IdentityConfig identityConfig) {
        identitySession.identityConfig = identityConfig;
    }

    public static void injectIdentityProviderService(IdentitySession identitySession, IdentityProviderService identityProviderService) {
        identitySession.identityProviderService = identityProviderService;
    }

    public static void injectOidcHandler(IdentitySession identitySession, OIDCHandler oIDCHandler) {
        identitySession.oidcHandler = oIDCHandler;
    }

    @Named(DIModule.REFRESH_TOKEN_SCOPE)
    public static void injectRefreshTokenScope(IdentitySession identitySession, p0 p0Var) {
        identitySession.refreshTokenScope = p0Var;
    }

    public static void injectRegisteredDeviceHolder(IdentitySession identitySession, RegisteredDeviceHolder registeredDeviceHolder) {
        identitySession.registeredDeviceHolder = registeredDeviceHolder;
    }

    @Named(DIModule.SECURE_STORAGE)
    public static void injectSecureStorage(IdentitySession identitySession, LocalStorage localStorage) {
        identitySession.secureStorage = localStorage;
    }

    public static void injectServerTimeHolder(IdentitySession identitySession, ServerTimeHolder serverTimeHolder) {
        identitySession.serverTimeHolder = serverTimeHolder;
    }

    public static void injectSessionProviderHolder(IdentitySession identitySession, SessionProviderHolder sessionProviderHolder) {
        identitySession.sessionProviderHolder = sessionProviderHolder;
    }

    public static void injectSiteConfigHolder(IdentitySession identitySession, SiteConfigHolder siteConfigHolder) {
        identitySession.siteConfigHolder = siteConfigHolder;
    }

    public static void injectStumper(IdentitySession identitySession, Stumper stumper) {
        identitySession.stumper = stumper;
    }

    public static void injectSwid(IdentitySession identitySession, SWID swid) {
        identitySession.swid = swid;
    }

    public static void injectTelemetry(IdentitySession identitySession, Telemetry telemetry) {
        identitySession.telemetry = telemetry;
    }

    public static void injectTokenHolder(IdentitySession identitySession, TokenHolder tokenHolder) {
        identitySession.tokenHolder = tokenHolder;
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static void injectUnsecureStorage(IdentitySession identitySession, LocalStorage localStorage) {
        identitySession.unsecureStorage = localStorage;
    }

    public static void injectUserHolder(IdentitySession identitySession, UserHolder userHolder) {
        identitySession.userHolder = userHolder;
    }

    public void injectMembers(IdentitySession identitySession) {
        injectUserHolder(identitySession, (UserHolder) this.userHolderProvider.get());
        injectGson(identitySession, (Gson) this.gsonProvider.get());
        injectSecureStorage(identitySession, (LocalStorage) this.secureStorageProvider.get());
        injectUnsecureStorage(identitySession, (LocalStorage) this.unsecureStorageProvider.get());
        injectSwid(identitySession, (SWID) this.swidProvider.get());
        injectStumper(identitySession, (Stumper) this.stumperProvider.get());
        injectTelemetry(identitySession, (Telemetry) this.telemetryProvider.get());
        injectIdentityConfig(identitySession, (IdentityConfig) this.identityConfigProvider.get());
        injectDefaultScope(identitySession, (p0) this.defaultScopeProvider.get());
        injectIdentityProviderService(identitySession, (IdentityProviderService) this.identityProviderServiceProvider.get());
        injectGraphService(identitySession, (OrchestrationGraphService) this.graphServiceProvider.get());
        injectSiteConfigHolder(identitySession, (SiteConfigHolder) this.siteConfigHolderProvider.get());
        injectRefreshTokenScope(identitySession, (p0) this.refreshTokenScopeProvider.get());
        injectEnrichScope(identitySession, (p0) this.enrichScopeProvider.get());
        injectRegisteredDeviceHolder(identitySession, (RegisteredDeviceHolder) this.registeredDeviceHolderProvider.get());
        injectTokenHolder(identitySession, (TokenHolder) this.tokenHolderProvider.get());
        injectSessionProviderHolder(identitySession, (SessionProviderHolder) this.sessionProviderHolderProvider.get());
        injectOidcHandler(identitySession, (OIDCHandler) this.oidcHandlerProvider.get());
        injectConnectivityMonitor(identitySession, (ConnectivityMonitor) this.connectivityMonitorProvider.get());
        injectServerTimeHolder(identitySession, (ServerTimeHolder) this.serverTimeHolderProvider.get());
        injectDeviceClock(identitySession, (DeviceClock) this.deviceClockProvider.get());
    }
}
