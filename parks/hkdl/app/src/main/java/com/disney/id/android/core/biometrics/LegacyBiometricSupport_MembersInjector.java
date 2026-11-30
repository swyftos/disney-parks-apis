package com.disney.id.android.core.biometrics;

import bl0.b;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import dl0.j;
import javax.inject.Named;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class LegacyBiometricSupport_MembersInjector implements b<LegacyBiometricSupport> {
    private final j<IdentityConfig> identityConfigProvider;
    private final j<SiteConfigController> scalpControllerProvider;
    private final j<LocalStorage> secureStorageProvider;
    private final j<Stumper> stumperProvider;
    private final j<SWID> swidProvider;
    private final j<Telemetry> telemetryProvider;
    private final j<LocalStorage> unsecureStorageProvider;

    private LegacyBiometricSupport_MembersInjector(j<LocalStorage> jVar, j<LocalStorage> jVar2, j<Stumper> jVar3, j<SiteConfigController> jVar4, j<Telemetry> jVar5, j<SWID> jVar6, j<IdentityConfig> jVar7) {
        this.secureStorageProvider = jVar;
        this.unsecureStorageProvider = jVar2;
        this.stumperProvider = jVar3;
        this.scalpControllerProvider = jVar4;
        this.telemetryProvider = jVar5;
        this.swidProvider = jVar6;
        this.identityConfigProvider = jVar7;
    }

    public static b<LegacyBiometricSupport> create(j<LocalStorage> jVar, j<LocalStorage> jVar2, j<Stumper> jVar3, j<SiteConfigController> jVar4, j<Telemetry> jVar5, j<SWID> jVar6, j<IdentityConfig> jVar7) {
        return new LegacyBiometricSupport_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static void injectIdentityConfig(LegacyBiometricSupport legacyBiometricSupport, IdentityConfig identityConfig) {
        legacyBiometricSupport.identityConfig = identityConfig;
    }

    public static void injectScalpController(LegacyBiometricSupport legacyBiometricSupport, SiteConfigController siteConfigController) {
        legacyBiometricSupport.scalpController = siteConfigController;
    }

    @Named(DIModule.SECURE_STORAGE)
    public static void injectSecureStorage(LegacyBiometricSupport legacyBiometricSupport, LocalStorage localStorage) {
        legacyBiometricSupport.secureStorage = localStorage;
    }

    public static void injectStumper(LegacyBiometricSupport legacyBiometricSupport, Stumper stumper) {
        legacyBiometricSupport.stumper = stumper;
    }

    public static void injectSwid(LegacyBiometricSupport legacyBiometricSupport, SWID swid) {
        legacyBiometricSupport.swid = swid;
    }

    public static void injectTelemetry(LegacyBiometricSupport legacyBiometricSupport, Telemetry telemetry) {
        legacyBiometricSupport.telemetry = telemetry;
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static void injectUnsecureStorage(LegacyBiometricSupport legacyBiometricSupport, LocalStorage localStorage) {
        legacyBiometricSupport.unsecureStorage = localStorage;
    }

    public void injectMembers(LegacyBiometricSupport legacyBiometricSupport) {
        injectSecureStorage(legacyBiometricSupport, (LocalStorage) this.secureStorageProvider.get());
        injectUnsecureStorage(legacyBiometricSupport, (LocalStorage) this.unsecureStorageProvider.get());
        injectStumper(legacyBiometricSupport, (Stumper) this.stumperProvider.get());
        injectScalpController(legacyBiometricSupport, (SiteConfigController) this.scalpControllerProvider.get());
        injectTelemetry(legacyBiometricSupport, (Telemetry) this.telemetryProvider.get());
        injectSwid(legacyBiometricSupport, (SWID) this.swidProvider.get());
        injectIdentityConfig(legacyBiometricSupport, (IdentityConfig) this.identityConfigProvider.get());
    }
}
