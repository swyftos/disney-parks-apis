package com.disney.id.android.bridge;

import android.content.Context;
import com.disney.id.android.core.biometrics.BiometricSupport;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.session.Session;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import javax.inject.Named;
import kotlinx.coroutines.p0;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class IdentityBridge_MembersInjector implements b<IdentityBridge> {
    private final j<BiometricSupport> biometricsProvider;
    private final j<Context> contextProvider;
    private final j<p0> defaultScopeProvider;
    private final j<IdentityConfig> identityConfigProvider;
    private final j<RegisteredDeviceHolder> registeredDeviceHolderProvider;
    private final j<LocalStorage> secureStorageProvider;
    private final j<ServerTimeHolder> serverTimeHolderProvider;
    private final j<Session> sessionProvider;
    private final j<SiteConfigHolder> siteConfigHolderProvider;
    private final j<Stumper> stumperProvider;
    private final j<SWID> swidProvider;
    private final j<Telemetry> telemetryProvider;

    private IdentityBridge_MembersInjector(j<LocalStorage> jVar, j<Context> jVar2, j<Stumper> jVar3, j<p0> jVar4, j<RegisteredDeviceHolder> jVar5, j<IdentityConfig> jVar6, j<Telemetry> jVar7, j<Session> jVar8, j<SWID> jVar9, j<BiometricSupport> jVar10, j<SiteConfigHolder> jVar11, j<ServerTimeHolder> jVar12) {
        this.secureStorageProvider = jVar;
        this.contextProvider = jVar2;
        this.stumperProvider = jVar3;
        this.defaultScopeProvider = jVar4;
        this.registeredDeviceHolderProvider = jVar5;
        this.identityConfigProvider = jVar6;
        this.telemetryProvider = jVar7;
        this.sessionProvider = jVar8;
        this.swidProvider = jVar9;
        this.biometricsProvider = jVar10;
        this.siteConfigHolderProvider = jVar11;
        this.serverTimeHolderProvider = jVar12;
    }

    public static b<IdentityBridge> create(j<LocalStorage> jVar, j<Context> jVar2, j<Stumper> jVar3, j<p0> jVar4, j<RegisteredDeviceHolder> jVar5, j<IdentityConfig> jVar6, j<Telemetry> jVar7, j<Session> jVar8, j<SWID> jVar9, j<BiometricSupport> jVar10, j<SiteConfigHolder> jVar11, j<ServerTimeHolder> jVar12) {
        return new IdentityBridge_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectBiometrics(IdentityBridge identityBridge, BiometricSupport biometricSupport) {
        identityBridge.biometrics = biometricSupport;
    }

    public static void injectContext(IdentityBridge identityBridge, Context context) {
        identityBridge.context = context;
    }

    public static void injectDefaultScope(IdentityBridge identityBridge, p0 p0Var) {
        identityBridge.defaultScope = p0Var;
    }

    public static void injectIdentityConfig(IdentityBridge identityBridge, IdentityConfig identityConfig) {
        identityBridge.identityConfig = identityConfig;
    }

    public static void injectRegisteredDeviceHolder(IdentityBridge identityBridge, RegisteredDeviceHolder registeredDeviceHolder) {
        identityBridge.registeredDeviceHolder = registeredDeviceHolder;
    }

    @Named(DIModule.SECURE_STORAGE)
    public static void injectSecureStorage(IdentityBridge identityBridge, LocalStorage localStorage) {
        identityBridge.secureStorage = localStorage;
    }

    public static void injectServerTimeHolder(IdentityBridge identityBridge, ServerTimeHolder serverTimeHolder) {
        identityBridge.serverTimeHolder = serverTimeHolder;
    }

    public static void injectSession(IdentityBridge identityBridge, Session session) {
        identityBridge.session = session;
    }

    public static void injectSiteConfigHolder(IdentityBridge identityBridge, SiteConfigHolder siteConfigHolder) {
        identityBridge.siteConfigHolder = siteConfigHolder;
    }

    public static void injectStumper(IdentityBridge identityBridge, Stumper stumper) {
        identityBridge.stumper = stumper;
    }

    public static void injectSwid(IdentityBridge identityBridge, SWID swid) {
        identityBridge.swid = swid;
    }

    public static void injectTelemetry(IdentityBridge identityBridge, Telemetry telemetry) {
        identityBridge.telemetry = telemetry;
    }

    public void injectMembers(IdentityBridge identityBridge) {
        injectSecureStorage(identityBridge, (LocalStorage) this.secureStorageProvider.get());
        injectContext(identityBridge, (Context) this.contextProvider.get());
        injectStumper(identityBridge, (Stumper) this.stumperProvider.get());
        injectDefaultScope(identityBridge, (p0) this.defaultScopeProvider.get());
        injectRegisteredDeviceHolder(identityBridge, (RegisteredDeviceHolder) this.registeredDeviceHolderProvider.get());
        injectIdentityConfig(identityBridge, (IdentityConfig) this.identityConfigProvider.get());
        injectTelemetry(identityBridge, (Telemetry) this.telemetryProvider.get());
        injectSession(identityBridge, (Session) this.sessionProvider.get());
        injectSwid(identityBridge, (SWID) this.swidProvider.get());
        injectBiometrics(identityBridge, (BiometricSupport) this.biometricsProvider.get());
        injectSiteConfigHolder(identityBridge, (SiteConfigHolder) this.siteConfigHolderProvider.get());
        injectServerTimeHolder(identityBridge, (ServerTimeHolder) this.serverTimeHolderProvider.get());
    }
}
