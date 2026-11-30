package com.disney.id.android;

import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.oidc.OIDCHandler;
import com.disney.id.android.core.recaptcha.RecaptchaProvider;
import com.disney.id.android.core.recovery.RecoveryHandler;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.session.SessionProviderHolder;
import com.disney.id.android.core.token.TokenHolder;
import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.streaminginterface.IdentityTokenProvider;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryHolder;
import com.disney.id.android.uxproxy.DSLProvider;
import javax.inject.Named;
import kotlinx.coroutines.p0;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class Identity_MembersInjector implements sk0.b<Identity> {
    private final j<com.disney.id.android.core.biometrics.BiometricSupport> biometricsProvider;
    private final j<p0> defaultScopeProvider;
    private final j<RegisteredDeviceHolder> deviceHolderProvider;
    private final j<DSLProvider> dslProvider;
    private final j<IdentityConfig> identityConfigProvider;
    private final j<com.disney.id.android.core.migration.MigrationHandler> migrationHandlerProvider;
    private final j<OIDCHandler> oidcHandlerProvider;
    private final j<RecaptchaProvider> recaptchaProvider;
    private final j<RecoveryHandler> recoveryHandlerLazyProvider;
    private final j<LocalStorage> secureStorageProvider;
    private final j<ServerTimeHolder> serverTimeHolderProvider;
    private final j<com.disney.id.android.session.Session> sessionProvider;
    private final j<SessionProviderHolder> sessionProviderHolderProvider;
    private final j<SiteConfigController> siteConfigControllerProvider;
    private final j<SiteConfigHolder> siteConfigHolderProvider;
    private final j<Stumper> stumperProvider;
    private final j<com.disney.id.android.core.swid.SWID> swidProvider;
    private final j<TelemetryHolder> telemetryHolderProvider;
    private final j<Telemetry> telemetryProvider;
    private final j<TokenHolder> tokenHolderProvider;
    private final j<IdentityTokenProvider> tokenProvider;
    private final j<LocalStorage> unsecureStorageProvider;

    private Identity_MembersInjector(j<com.disney.id.android.core.swid.SWID> jVar, j<SiteConfigController> jVar2, j<com.disney.id.android.session.Session> jVar3, j<SiteConfigHolder> jVar4, j<Telemetry> jVar5, j<p0> jVar6, j<Stumper> jVar7, j<IdentityConfig> jVar8, j<TelemetryHolder> jVar9, j<com.disney.id.android.core.migration.MigrationHandler> jVar10, j<RegisteredDeviceHolder> jVar11, j<SessionProviderHolder> jVar12, j<LocalStorage> jVar13, j<LocalStorage> jVar14, j<com.disney.id.android.core.biometrics.BiometricSupport> jVar15, j<DSLProvider> jVar16, j<OIDCHandler> jVar17, j<IdentityTokenProvider> jVar18, j<TokenHolder> jVar19, j<RecaptchaProvider> jVar20, j<ServerTimeHolder> jVar21, j<RecoveryHandler> jVar22) {
        this.swidProvider = jVar;
        this.siteConfigControllerProvider = jVar2;
        this.sessionProvider = jVar3;
        this.siteConfigHolderProvider = jVar4;
        this.telemetryProvider = jVar5;
        this.defaultScopeProvider = jVar6;
        this.stumperProvider = jVar7;
        this.identityConfigProvider = jVar8;
        this.telemetryHolderProvider = jVar9;
        this.migrationHandlerProvider = jVar10;
        this.deviceHolderProvider = jVar11;
        this.sessionProviderHolderProvider = jVar12;
        this.unsecureStorageProvider = jVar13;
        this.secureStorageProvider = jVar14;
        this.biometricsProvider = jVar15;
        this.dslProvider = jVar16;
        this.oidcHandlerProvider = jVar17;
        this.tokenProvider = jVar18;
        this.tokenHolderProvider = jVar19;
        this.recaptchaProvider = jVar20;
        this.serverTimeHolderProvider = jVar21;
        this.recoveryHandlerLazyProvider = jVar22;
    }

    public static sk0.b<Identity> create(j<com.disney.id.android.core.swid.SWID> jVar, j<SiteConfigController> jVar2, j<com.disney.id.android.session.Session> jVar3, j<SiteConfigHolder> jVar4, j<Telemetry> jVar5, j<p0> jVar6, j<Stumper> jVar7, j<IdentityConfig> jVar8, j<TelemetryHolder> jVar9, j<com.disney.id.android.core.migration.MigrationHandler> jVar10, j<RegisteredDeviceHolder> jVar11, j<SessionProviderHolder> jVar12, j<LocalStorage> jVar13, j<LocalStorage> jVar14, j<com.disney.id.android.core.biometrics.BiometricSupport> jVar15, j<DSLProvider> jVar16, j<OIDCHandler> jVar17, j<IdentityTokenProvider> jVar18, j<TokenHolder> jVar19, j<RecaptchaProvider> jVar20, j<ServerTimeHolder> jVar21, j<RecoveryHandler> jVar22) {
        return new Identity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22);
    }

    public static void injectBiometrics(Identity identity, com.disney.id.android.core.biometrics.BiometricSupport biometricSupport) {
        identity.biometrics = biometricSupport;
    }

    public static void injectDefaultScope(Identity identity, p0 p0Var) {
        identity.defaultScope = p0Var;
    }

    public static void injectDeviceHolder(Identity identity, RegisteredDeviceHolder registeredDeviceHolder) {
        identity.deviceHolder = registeredDeviceHolder;
    }

    public static void injectDslProvider(Identity identity, DSLProvider dSLProvider) {
        identity.dslProvider = dSLProvider;
    }

    public static void injectIdentityConfig(Identity identity, IdentityConfig identityConfig) {
        identity.identityConfig = identityConfig;
    }

    public static void injectMigrationHandler(Identity identity, com.disney.id.android.core.migration.MigrationHandler migrationHandler) {
        identity.migrationHandler = migrationHandler;
    }

    public static void injectOidcHandler(Identity identity, OIDCHandler oIDCHandler) {
        identity.oidcHandler = oIDCHandler;
    }

    public static void injectRecaptchaProvider(Identity identity, RecaptchaProvider recaptchaProvider) {
        identity.recaptchaProvider = recaptchaProvider;
    }

    public static void injectRecoveryHandlerLazy(Identity identity, sk0.a<RecoveryHandler> aVar) {
        identity.recoveryHandlerLazy = aVar;
    }

    @Named(DIModule.SECURE_STORAGE)
    public static void injectSecureStorage(Identity identity, LocalStorage localStorage) {
        identity.secureStorage = localStorage;
    }

    public static void injectServerTimeHolder(Identity identity, ServerTimeHolder serverTimeHolder) {
        identity.serverTimeHolder = serverTimeHolder;
    }

    public static void injectSession(Identity identity, com.disney.id.android.session.Session session) {
        identity.session = session;
    }

    public static void injectSessionProviderHolder(Identity identity, SessionProviderHolder sessionProviderHolder) {
        identity.sessionProviderHolder = sessionProviderHolder;
    }

    public static void injectSiteConfigController(Identity identity, SiteConfigController siteConfigController) {
        identity.siteConfigController = siteConfigController;
    }

    public static void injectSiteConfigHolder(Identity identity, SiteConfigHolder siteConfigHolder) {
        identity.siteConfigHolder = siteConfigHolder;
    }

    public static void injectStumper(Identity identity, Stumper stumper) {
        identity.stumper = stumper;
    }

    public static void injectSwid(Identity identity, com.disney.id.android.core.swid.SWID swid) {
        identity.swid = swid;
    }

    public static void injectTelemetry(Identity identity, Telemetry telemetry) {
        identity.telemetry = telemetry;
    }

    public static void injectTelemetryHolder(Identity identity, TelemetryHolder telemetryHolder) {
        identity.telemetryHolder = telemetryHolder;
    }

    public static void injectTokenHolder(Identity identity, TokenHolder tokenHolder) {
        identity.tokenHolder = tokenHolder;
    }

    public static void injectTokenProvider(Identity identity, IdentityTokenProvider identityTokenProvider) {
        identity.tokenProvider = identityTokenProvider;
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static void injectUnsecureStorage(Identity identity, LocalStorage localStorage) {
        identity.unsecureStorage = localStorage;
    }

    public void injectMembers(Identity identity) {
        injectSwid(identity, (com.disney.id.android.core.swid.SWID) this.swidProvider.get());
        injectSiteConfigController(identity, (SiteConfigController) this.siteConfigControllerProvider.get());
        injectSession(identity, (com.disney.id.android.session.Session) this.sessionProvider.get());
        injectSiteConfigHolder(identity, (SiteConfigHolder) this.siteConfigHolderProvider.get());
        injectTelemetry(identity, (Telemetry) this.telemetryProvider.get());
        injectDefaultScope(identity, (p0) this.defaultScopeProvider.get());
        injectStumper(identity, (Stumper) this.stumperProvider.get());
        injectIdentityConfig(identity, (IdentityConfig) this.identityConfigProvider.get());
        injectTelemetryHolder(identity, (TelemetryHolder) this.telemetryHolderProvider.get());
        injectMigrationHandler(identity, (com.disney.id.android.core.migration.MigrationHandler) this.migrationHandlerProvider.get());
        injectDeviceHolder(identity, (RegisteredDeviceHolder) this.deviceHolderProvider.get());
        injectSessionProviderHolder(identity, (SessionProviderHolder) this.sessionProviderHolderProvider.get());
        injectUnsecureStorage(identity, (LocalStorage) this.unsecureStorageProvider.get());
        injectSecureStorage(identity, (LocalStorage) this.secureStorageProvider.get());
        injectBiometrics(identity, (com.disney.id.android.core.biometrics.BiometricSupport) this.biometricsProvider.get());
        injectDslProvider(identity, (DSLProvider) this.dslProvider.get());
        injectOidcHandler(identity, (OIDCHandler) this.oidcHandlerProvider.get());
        injectTokenProvider(identity, (IdentityTokenProvider) this.tokenProvider.get());
        injectTokenHolder(identity, (TokenHolder) this.tokenHolderProvider.get());
        injectRecaptchaProvider(identity, (RecaptchaProvider) this.recaptchaProvider.get());
        injectServerTimeHolder(identity, (ServerTimeHolder) this.serverTimeHolderProvider.get());
        injectRecoveryHandlerLazy(identity, tk0.d.c(this.recoveryHandlerLazyProvider));
    }
}
