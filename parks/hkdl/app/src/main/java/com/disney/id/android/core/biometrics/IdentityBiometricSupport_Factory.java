package com.disney.id.android.core.biometrics;

import android.content.Context;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.session.Session;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class IdentityBiometricSupport_Factory implements e<IdentityBiometricSupport> {
    private final j<Context> appContextProvider;
    private final j<IdentityConfig> identityConfigProvider;
    private final j<V4BiometricSupport> legacyBiometricsProvider;
    private final j<LocalStorage> secureStorageProvider;
    private final j<Session> sessionProvider;
    private final j<SiteConfigController> siteConfigControllerProvider;
    private final j<Stumper> stumperProvider;
    private final j<SWID> swidProvider;
    private final j<Telemetry> telemetryProvider;
    private final j<LocalStorage> unsecureStorageProvider;

    private IdentityBiometricSupport_Factory(j<Context> jVar, j<LocalStorage> jVar2, j<LocalStorage> jVar3, j<Stumper> jVar4, j<SiteConfigController> jVar5, j<Telemetry> jVar6, j<SWID> jVar7, j<Session> jVar8, j<IdentityConfig> jVar9, j<V4BiometricSupport> jVar10) {
        this.appContextProvider = jVar;
        this.secureStorageProvider = jVar2;
        this.unsecureStorageProvider = jVar3;
        this.stumperProvider = jVar4;
        this.siteConfigControllerProvider = jVar5;
        this.telemetryProvider = jVar6;
        this.swidProvider = jVar7;
        this.sessionProvider = jVar8;
        this.identityConfigProvider = jVar9;
        this.legacyBiometricsProvider = jVar10;
    }

    public static IdentityBiometricSupport_Factory create(j<Context> jVar, j<LocalStorage> jVar2, j<LocalStorage> jVar3, j<Stumper> jVar4, j<SiteConfigController> jVar5, j<Telemetry> jVar6, j<SWID> jVar7, j<Session> jVar8, j<IdentityConfig> jVar9, j<V4BiometricSupport> jVar10) {
        return new IdentityBiometricSupport_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static IdentityBiometricSupport newInstance(Context context) {
        return new IdentityBiometricSupport(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IdentityBiometricSupport m125get() {
        IdentityBiometricSupport identityBiometricSupportNewInstance = newInstance((Context) this.appContextProvider.get());
        IdentityBiometricSupport_MembersInjector.injectSecureStorage(identityBiometricSupportNewInstance, (LocalStorage) this.secureStorageProvider.get());
        IdentityBiometricSupport_MembersInjector.injectUnsecureStorage(identityBiometricSupportNewInstance, (LocalStorage) this.unsecureStorageProvider.get());
        IdentityBiometricSupport_MembersInjector.injectStumper(identityBiometricSupportNewInstance, (Stumper) this.stumperProvider.get());
        IdentityBiometricSupport_MembersInjector.injectSiteConfigController(identityBiometricSupportNewInstance, (SiteConfigController) this.siteConfigControllerProvider.get());
        IdentityBiometricSupport_MembersInjector.injectTelemetry(identityBiometricSupportNewInstance, (Telemetry) this.telemetryProvider.get());
        IdentityBiometricSupport_MembersInjector.injectSwid(identityBiometricSupportNewInstance, (SWID) this.swidProvider.get());
        IdentityBiometricSupport_MembersInjector.injectSession(identityBiometricSupportNewInstance, (Session) this.sessionProvider.get());
        IdentityBiometricSupport_MembersInjector.injectIdentityConfig(identityBiometricSupportNewInstance, (IdentityConfig) this.identityConfigProvider.get());
        IdentityBiometricSupport_MembersInjector.injectLegacyBiometrics(identityBiometricSupportNewInstance, (V4BiometricSupport) this.legacyBiometricsProvider.get());
        return identityBiometricSupportNewInstance;
    }
}
