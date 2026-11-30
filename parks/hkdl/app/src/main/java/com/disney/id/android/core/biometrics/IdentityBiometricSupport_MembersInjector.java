package com.disney.id.android.core.biometrics;

import bl0.b;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.session.Session;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import dl0.j;
import javax.inject.Named;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class IdentityBiometricSupport_MembersInjector implements b<IdentityBiometricSupport> {
    private final j<IdentityConfig> identityConfigProvider;
    private final j<V4BiometricSupport> legacyBiometricsProvider;
    private final j<LocalStorage> secureStorageProvider;
    private final j<Session> sessionProvider;
    private final j<SiteConfigController> siteConfigControllerProvider;
    private final j<Stumper> stumperProvider;
    private final j<SWID> swidProvider;
    private final j<Telemetry> telemetryProvider;
    private final j<LocalStorage> unsecureStorageProvider;

    private IdentityBiometricSupport_MembersInjector(j<LocalStorage> jVar, j<LocalStorage> jVar2, j<Stumper> jVar3, j<SiteConfigController> jVar4, j<Telemetry> jVar5, j<SWID> jVar6, j<Session> jVar7, j<IdentityConfig> jVar8, j<V4BiometricSupport> jVar9) {
        this.secureStorageProvider = jVar;
        this.unsecureStorageProvider = jVar2;
        this.stumperProvider = jVar3;
        this.siteConfigControllerProvider = jVar4;
        this.telemetryProvider = jVar5;
        this.swidProvider = jVar6;
        this.sessionProvider = jVar7;
        this.identityConfigProvider = jVar8;
        this.legacyBiometricsProvider = jVar9;
    }

    public static b<IdentityBiometricSupport> create(j<LocalStorage> jVar, j<LocalStorage> jVar2, j<Stumper> jVar3, j<SiteConfigController> jVar4, j<Telemetry> jVar5, j<SWID> jVar6, j<Session> jVar7, j<IdentityConfig> jVar8, j<V4BiometricSupport> jVar9) {
        return new IdentityBiometricSupport_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectIdentityConfig(IdentityBiometricSupport identityBiometricSupport, IdentityConfig identityConfig) {
        identityBiometricSupport.identityConfig = identityConfig;
    }

    public static void injectLegacyBiometrics(IdentityBiometricSupport identityBiometricSupport, V4BiometricSupport v4BiometricSupport) {
        identityBiometricSupport.legacyBiometrics = v4BiometricSupport;
    }

    @Named(DIModule.SECURE_STORAGE)
    public static void injectSecureStorage(IdentityBiometricSupport identityBiometricSupport, LocalStorage localStorage) {
        identityBiometricSupport.secureStorage = localStorage;
    }

    public static void injectSession(IdentityBiometricSupport identityBiometricSupport, Session session) {
        identityBiometricSupport.session = session;
    }

    public static void injectSiteConfigController(IdentityBiometricSupport identityBiometricSupport, SiteConfigController siteConfigController) {
        identityBiometricSupport.siteConfigController = siteConfigController;
    }

    public static void injectStumper(IdentityBiometricSupport identityBiometricSupport, Stumper stumper) {
        identityBiometricSupport.stumper = stumper;
    }

    public static void injectSwid(IdentityBiometricSupport identityBiometricSupport, SWID swid) {
        identityBiometricSupport.swid = swid;
    }

    public static void injectTelemetry(IdentityBiometricSupport identityBiometricSupport, Telemetry telemetry) {
        identityBiometricSupport.telemetry = telemetry;
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static void injectUnsecureStorage(IdentityBiometricSupport identityBiometricSupport, LocalStorage localStorage) {
        identityBiometricSupport.unsecureStorage = localStorage;
    }

    public void injectMembers(IdentityBiometricSupport identityBiometricSupport) {
        injectSecureStorage(identityBiometricSupport, (LocalStorage) this.secureStorageProvider.get());
        injectUnsecureStorage(identityBiometricSupport, (LocalStorage) this.unsecureStorageProvider.get());
        injectStumper(identityBiometricSupport, (Stumper) this.stumperProvider.get());
        injectSiteConfigController(identityBiometricSupport, (SiteConfigController) this.siteConfigControllerProvider.get());
        injectTelemetry(identityBiometricSupport, (Telemetry) this.telemetryProvider.get());
        injectSwid(identityBiometricSupport, (SWID) this.swidProvider.get());
        injectSession(identityBiometricSupport, (Session) this.sessionProvider.get());
        injectIdentityConfig(identityBiometricSupport, (IdentityConfig) this.identityConfigProvider.get());
        injectLegacyBiometrics(identityBiometricSupport, (V4BiometricSupport) this.legacyBiometricsProvider.get());
    }
}
