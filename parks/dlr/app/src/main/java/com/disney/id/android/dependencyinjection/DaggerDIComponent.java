package com.disney.id.android.dependencyinjection;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.id.android.Identity;
import com.disney.id.android.Identity_MembersInjector;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.bridge.IdentityBridge_MembersInjector;
import com.disney.id.android.core.biometrics.BiometricSupport;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport_MembersInjector;
import com.disney.id.android.core.biometrics.LegacyBiometricSupport;
import com.disney.id.android.core.biometrics.LegacyBiometricSupport_MembersInjector;
import com.disney.id.android.core.biometrics.V4BiometricSupport;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.configuration.IdentityOptions_IdentityOptionsBuilder_MembersInjector;
import com.disney.id.android.core.deviceregistration.DeviceRegistrationHandler;
import com.disney.id.android.core.deviceregistration.DeviceRegistrationHandler_Factory;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.NetworkStumper;
import com.disney.id.android.core.logging.NetworkStumper_MembersInjector;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.logging.Stumper_MembersInjector;
import com.disney.id.android.core.migration.LegacyEncryptedSharedPreferences;
import com.disney.id.android.core.migration.LegacyEncryptedSharedPreferences_MembersInjector;
import com.disney.id.android.core.migration.MigrationHandler;
import com.disney.id.android.core.migration.crypto.BasicCrypto;
import com.disney.id.android.core.migration.crypto.BasicCrypto_MembersInjector;
import com.disney.id.android.core.oidc.IdentityOIDCHandler;
import com.disney.id.android.core.oidc.IdentityOIDCHandler_MembersInjector;
import com.disney.id.android.core.oidc.OIDCHandler;
import com.disney.id.android.core.recaptcha.RecaptchaProvider;
import com.disney.id.android.core.recovery.RecoveryHandler;
import com.disney.id.android.core.recovery.RecoveryHandler_Factory;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.session.SessionProviderHolder;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.core.swid.SWIDController;
import com.disney.id.android.core.swid.SWIDController_MembersInjector;
import com.disney.id.android.core.token.ClaimAnomalyReporter;
import com.disney.id.android.core.token.JWTBuilder;
import com.disney.id.android.core.token.JWTBuilder_MembersInjector;
import com.disney.id.android.core.token.TokenHolder;
import com.disney.id.android.core.user.UserHolder;
import com.disney.id.android.core.utilities.DeviceClock;
import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.network.ConnectivityMonitor;
import com.disney.id.android.network.DSLService;
import com.disney.id.android.network.FEETService;
import com.disney.id.android.network.IdentityProviderService;
import com.disney.id.android.network.OrchestrationGraphService;
import com.disney.id.android.network.interceptors.AuthorizationInterceptor;
import com.disney.id.android.network.interceptors.AuthorizationInterceptor_MembersInjector;
import com.disney.id.android.network.interceptors.GraphAuthorizationInterceptor;
import com.disney.id.android.network.interceptors.GraphAuthorizationInterceptor_MembersInjector;
import com.disney.id.android.network.interceptors.IdentityConfigHeaderOverrideInterceptor;
import com.disney.id.android.network.interceptors.IdentityConfigHeaderOverrideInterceptor_MembersInjector;
import com.disney.id.android.network.interceptors.NetworkLoggingInterceptor;
import com.disney.id.android.network.interceptors.NetworkLoggingInterceptor_MembersInjector;
import com.disney.id.android.network.interceptors.OrchestrationInterceptor;
import com.disney.id.android.network.interceptors.OrchestrationInterceptor_MembersInjector;
import com.disney.id.android.session.IdentitySession;
import com.disney.id.android.session.IdentitySession_MembersInjector;
import com.disney.id.android.session.Session;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.storage.SharedPreferencesStorage;
import com.disney.id.android.streaminginterface.IdentityTokenProvider;
import com.disney.id.android.telemetry.EventQueue;
import com.disney.id.android.telemetry.FEETSender;
import com.disney.id.android.telemetry.FEETSender_MembersInjector;
import com.disney.id.android.telemetry.IdentityTelemetry;
import com.disney.id.android.telemetry.IdentityTelemetry_MembersInjector;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventQueue;
import com.disney.id.android.telemetry.TelemetryEventQueue_MembersInjector;
import com.disney.id.android.telemetry.TelemetryHolder;
import com.disney.id.android.telemetry.persistence.TelemetryDatabase;
import com.disney.id.android.ui.IdentityActivity;
import com.disney.id.android.ui.IdentityActivity_MembersInjector;
import com.disney.id.android.ui.viewmodel.IdentityViewModel;
import com.disney.id.android.ui.viewmodel.IdentityViewModel_MembersInjector;
import com.disney.id.android.uxproxy.DSLProvider;
import com.disney.id.android.uxproxy.IdentityDSLProvider;
import com.disney.id.android.uxproxy.IdentityDSLProvider_MembersInjector;
import com.google.gson.Gson;
import kotlinx.coroutines.p0;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import tk0.d;
import tk0.e;
import tk0.f;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DaggerDIComponent {

    private static final class Builder implements DIComponent.Builder {
        private Context appContext;
        private DIModule dIModule;
        private p0 defaultScope;
        private IdentityConfig identityConfig;

        @Override // com.disney.id.android.dependencyinjection.DIComponent.Builder
        public DIComponent build() {
            i.a(this.appContext, Context.class);
            i.a(this.identityConfig, IdentityConfig.class);
            i.a(this.defaultScope, p0.class);
            if (this.dIModule == null) {
                this.dIModule = new DIModule();
            }
            return new DIComponentImpl(this.dIModule, this.appContext, this.identityConfig, this.defaultScope);
        }

        private Builder() {
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent.Builder
        public Builder appContext(Context context) {
            this.appContext = (Context) i.b(context);
            return this;
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent.Builder
        public Builder dIModule(DIModule dIModule) {
            this.dIModule = (DIModule) i.b(dIModule);
            return this;
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent.Builder
        public Builder defaultScope(p0 p0Var) {
            this.defaultScope = (p0) i.b(p0Var);
            return this;
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent.Builder
        public Builder identityConfig(IdentityConfig identityConfig) {
            this.identityConfig = (IdentityConfig) i.b(identityConfig);
            return this;
        }
    }

    private static final class DIComponentImpl implements DIComponent {
        private final Context appContext;
        j<Context> appContextProvider;
        private final DIComponentImpl dIComponentImpl = this;
        private final DIModule dIModule;
        private final p0 defaultScope;
        j<p0> defaultScopeProvider;
        j<DeviceRegistrationHandler> deviceRegistrationHandlerProvider;
        private final IdentityConfig identityConfig;
        j<IdentityConfig> identityConfigProvider;
        j<BiometricSupport> provideBiometricSupportProvider;
        j<ConnectivityMonitor> provideConnectivityMonitorProvider;
        j<OkHttpClient> provideDSLOkHttpClientProvider;
        j<DSLProvider> provideDSLProvider;
        j<DSLService> provideDSLServiceProvider;
        j<String> provideDSLURLProvider;
        j<DeviceClock> provideDeviceClockProvider;
        j<p0> provideEnrichScopeProvider;
        j<EventQueue> provideEventQueueProvider;
        j<OkHttpClient> provideFEETOkHttpClientProvider;
        j<FEETService> provideFEETServiceProvider;
        j<HttpUrl> provideFEETUrlProvider;
        j<Gson> provideGsonProvider;
        j<OkHttpClient> provideIdPOkHttpClientProvider;
        j<IdentityProviderService> provideIdPServiceProvider;
        j<String> provideIdPURLProvider;
        j<V4BiometricSupport> provideLegacyBiometricSupportProvider;
        j<MigrationHandler> provideMigrationHandlerProvider;
        j<NetworkStumper> provideNetworkStumperProvider;
        j<OIDCHandler> provideOIDCLoginProvider;
        j<OkHttpClient> provideOrchestrationGraphOkHttpClientProvider;
        j<OrchestrationGraphService> provideOrchestrationGraphServiceProvider;
        j<String> provideOrchestrationGraphURLProvider;
        j<RecaptchaProvider> provideRecaptchaProvider;
        j<p0> provideRefreshTokenScopeProvider;
        j<RegisteredDeviceHolder> provideRegisteredDeviceHolderProvider;
        j<SWID> provideSWIDProvider;
        j<SharedPreferences> provideSecureSharedPreferencesProvider;
        j<LocalStorage> provideSecureStorageProvider;
        j<p0> provideSenderScopeProvider;
        j<ServerTimeHolder> provideServerTimeHolderProvider;
        j<Session> provideSessionProvider;
        j<SessionProviderHolder> provideSessionProviderHolderProvider;
        j<SiteConfigController> provideSiteConfigControllerProvider;
        j<SiteConfigHolder> provideSiteConfigHolderProvider;
        j<Gson> provideStandardGsonProvider;
        j<Stumper> provideStumperProvider;
        j<TelemetryDatabase> provideTelemetryDatabaseProvider;
        j<TelemetryHolder> provideTelemetryHolderProvider;
        j<Telemetry> provideTelemetryProvider;
        j<p0> provideTelemetryScopeProvider;
        j<TokenHolder> provideTokenHolderProvider;
        j<SharedPreferences> provideUnsecureSharedPreferencesProvider;
        j<LocalStorage> provideUnsecureStorageProvider;
        j<UserHolder> provideUserHolderProvider;
        j<RecoveryHandler> recoveryHandlerProvider;

        DIComponentImpl(DIModule dIModule, Context context, IdentityConfig identityConfig, p0 p0Var) {
            this.defaultScope = p0Var;
            this.identityConfig = identityConfig;
            this.appContext = context;
            this.dIModule = dIModule;
            initialize(dIModule, context, identityConfig, p0Var);
            initialize2(dIModule, context, identityConfig, p0Var);
        }

        private void initialize(DIModule dIModule, Context context, IdentityConfig identityConfig, p0 p0Var) {
            e eVarA = f.a(identityConfig);
            this.identityConfigProvider = eVarA;
            this.provideSWIDProvider = d.e(DIModule_ProvideSWIDFactory.create(dIModule, eVarA));
            e eVarA2 = f.a(context);
            this.appContextProvider = eVarA2;
            this.provideUnsecureSharedPreferencesProvider = d.e(DIModule_ProvideUnsecureSharedPreferencesFactory.create(dIModule, eVarA2));
            this.provideStumperProvider = d.e(DIModule_ProvideStumperFactory.create(dIModule));
            j<TelemetryHolder> jVarE = d.e(DIModule_ProvideTelemetryHolderFactory.create(dIModule));
            this.provideTelemetryHolderProvider = jVarE;
            this.provideUnsecureStorageProvider = d.e(DIModule_ProvideUnsecureStorageFactory.create(dIModule, this.provideUnsecureSharedPreferencesProvider, this.provideStumperProvider, jVarE));
            j<Session> jVarE2 = d.e(DIModule_ProvideSessionFactory.create(dIModule));
            this.provideSessionProvider = jVarE2;
            this.provideOrchestrationGraphOkHttpClientProvider = d.e(DIModule_ProvideOrchestrationGraphOkHttpClientFactory.create(dIModule, this.appContextProvider, jVarE2));
            this.provideOrchestrationGraphURLProvider = d.e(DIModule_ProvideOrchestrationGraphURLFactory.create(dIModule, this.identityConfigProvider));
            this.provideGsonProvider = d.e(DIModule_ProvideGsonFactory.create(dIModule));
            j<DeviceClock> jVarE3 = d.e(DIModule_ProvideDeviceClockFactory.create(dIModule, this.appContextProvider));
            this.provideDeviceClockProvider = jVarE3;
            j<ServerTimeHolder> jVarE4 = d.e(DIModule_ProvideServerTimeHolderFactory.create(dIModule, jVarE3, this.provideUnsecureStorageProvider));
            this.provideServerTimeHolderProvider = jVarE4;
            this.provideOrchestrationGraphServiceProvider = d.e(DIModule_ProvideOrchestrationGraphServiceFactory.create(dIModule, this.provideOrchestrationGraphOkHttpClientProvider, this.provideOrchestrationGraphURLProvider, this.provideGsonProvider, jVarE4));
            this.provideSiteConfigHolderProvider = d.e(DIModule_ProvideSiteConfigHolderFactory.create(dIModule));
            this.provideTelemetryProvider = d.e(DIModule_ProvideTelemetryFactory.create(dIModule));
            this.defaultScopeProvider = f.a(p0Var);
            j<ConnectivityMonitor> jVarE5 = d.e(DIModule_ProvideConnectivityMonitorFactory.create(dIModule, this.appContextProvider));
            this.provideConnectivityMonitorProvider = jVarE5;
            this.provideSiteConfigControllerProvider = d.e(DIModule_ProvideSiteConfigControllerFactory.create(dIModule, this.appContextProvider, this.provideUnsecureStorageProvider, this.identityConfigProvider, this.provideOrchestrationGraphServiceProvider, this.provideSiteConfigHolderProvider, this.provideTelemetryProvider, this.provideStumperProvider, this.defaultScopeProvider, jVarE5));
            j<SharedPreferences> jVarE6 = d.e(DIModule_ProvideSecureSharedPreferencesFactory.create(dIModule, this.appContextProvider));
            this.provideSecureSharedPreferencesProvider = jVarE6;
            j<LocalStorage> jVarE7 = d.e(DIModule_ProvideSecureStorageFactory.create(dIModule, jVarE6, this.provideStumperProvider, this.provideTelemetryHolderProvider));
            this.provideSecureStorageProvider = jVarE7;
            this.provideMigrationHandlerProvider = d.e(DIModule_ProvideMigrationHandlerFactory.create(dIModule, this.appContextProvider, this.provideOrchestrationGraphServiceProvider, jVarE7, this.provideUnsecureStorageProvider, this.identityConfigProvider, this.provideTelemetryProvider, this.provideStumperProvider, this.provideConnectivityMonitorProvider, this.provideServerTimeHolderProvider));
            this.provideRegisteredDeviceHolderProvider = d.e(DIModule_ProvideRegisteredDeviceHolderFactory.create(dIModule));
            this.provideSessionProviderHolderProvider = d.e(DIModule_ProvideSessionProviderHolderFactory.create(dIModule));
            this.provideBiometricSupportProvider = d.e(DIModule_ProvideBiometricSupportFactory.create(dIModule, this.appContextProvider));
        }

        private void initialize2(DIModule dIModule, Context context, IdentityConfig identityConfig, p0 p0Var) {
            this.provideDSLProvider = d.e(DIModule_ProvideDSLProviderFactory.create(dIModule));
            this.provideOIDCLoginProvider = d.e(DIModule_ProvideOIDCLoginFactory.create(dIModule));
            this.provideTokenHolderProvider = d.e(DIModule_ProvideTokenHolderFactory.create(dIModule));
            this.provideRecaptchaProvider = d.e(DIModule_ProvideRecaptchaProviderFactory.create(dIModule, this.appContextProvider, this.provideStumperProvider, this.provideTelemetryProvider));
            DeviceRegistrationHandler_Factory deviceRegistrationHandler_FactoryCreate = DeviceRegistrationHandler_Factory.create(this.provideSessionProvider, this.provideStumperProvider, this.provideTelemetryProvider);
            this.deviceRegistrationHandlerProvider = deviceRegistrationHandler_FactoryCreate;
            this.recoveryHandlerProvider = RecoveryHandler_Factory.create(this.provideStumperProvider, this.provideTelemetryProvider, this.provideSiteConfigControllerProvider, this.provideSiteConfigHolderProvider, this.provideRegisteredDeviceHolderProvider, deviceRegistrationHandler_FactoryCreate, this.provideRecaptchaProvider, this.provideSessionProviderHolderProvider, this.defaultScopeProvider);
            this.provideTelemetryScopeProvider = d.e(DIModule_ProvideTelemetryScopeFactory.create(dIModule, this.provideStumperProvider, this.defaultScopeProvider));
            j<p0> jVarE = d.e(DIModule_ProvideSenderScopeFactory.create(dIModule, this.provideStumperProvider, this.defaultScopeProvider));
            this.provideSenderScopeProvider = jVarE;
            this.provideEventQueueProvider = d.e(DIModule_ProvideEventQueueFactory.create(dIModule, this.appContextProvider, this.provideTelemetryScopeProvider, jVarE));
            this.provideTelemetryDatabaseProvider = d.e(DIModule_ProvideTelemetryDatabaseFactory.create(dIModule, this.appContextProvider));
            this.provideFEETOkHttpClientProvider = d.e(DIModule_ProvideFEETOkHttpClientFactory.create(dIModule, this.appContextProvider));
            DIModule_ProvideFEETUrlFactory dIModule_ProvideFEETUrlFactoryCreate = DIModule_ProvideFEETUrlFactory.create(dIModule, this.identityConfigProvider);
            this.provideFEETUrlProvider = dIModule_ProvideFEETUrlFactoryCreate;
            this.provideFEETServiceProvider = d.e(DIModule_ProvideFEETServiceFactory.create(dIModule, this.provideFEETOkHttpClientProvider, dIModule_ProvideFEETUrlFactoryCreate, this.provideGsonProvider));
            this.provideUserHolderProvider = d.e(DIModule_ProvideUserHolderFactory.create(dIModule));
            this.provideStandardGsonProvider = d.e(DIModule_ProvideStandardGsonFactory.create(dIModule));
            this.provideIdPOkHttpClientProvider = d.e(DIModule_ProvideIdPOkHttpClientFactory.create(dIModule, this.appContextProvider, this.provideSessionProvider));
            DIModule_ProvideIdPURLFactory dIModule_ProvideIdPURLFactoryCreate = DIModule_ProvideIdPURLFactory.create(dIModule, this.identityConfigProvider);
            this.provideIdPURLProvider = dIModule_ProvideIdPURLFactoryCreate;
            this.provideIdPServiceProvider = d.e(DIModule_ProvideIdPServiceFactory.create(dIModule, this.provideIdPOkHttpClientProvider, dIModule_ProvideIdPURLFactoryCreate, this.provideGsonProvider, this.provideServerTimeHolderProvider));
            this.provideRefreshTokenScopeProvider = d.e(DIModule_ProvideRefreshTokenScopeFactory.create(dIModule, this.defaultScopeProvider));
            this.provideEnrichScopeProvider = d.e(DIModule_ProvideEnrichScopeFactory.create(dIModule, this.defaultScopeProvider));
            this.provideNetworkStumperProvider = d.e(DIModule_ProvideNetworkStumperFactory.create(dIModule));
            this.provideLegacyBiometricSupportProvider = d.e(DIModule_ProvideLegacyBiometricSupportFactory.create(dIModule));
            this.provideDSLOkHttpClientProvider = d.e(DIModule_ProvideDSLOkHttpClientFactory.create(dIModule, this.appContextProvider, this.provideSessionProvider));
            DIModule_ProvideDSLURLFactory dIModule_ProvideDSLURLFactoryCreate = DIModule_ProvideDSLURLFactory.create(dIModule, this.identityConfigProvider);
            this.provideDSLURLProvider = dIModule_ProvideDSLURLFactoryCreate;
            this.provideDSLServiceProvider = d.e(DIModule_ProvideDSLServiceFactory.create(dIModule, this.provideDSLOkHttpClientProvider, dIModule_ProvideDSLURLFactoryCreate, this.provideGsonProvider, this.provideServerTimeHolderProvider));
        }

        private AuthorizationInterceptor injectAuthorizationInterceptor(AuthorizationInterceptor authorizationInterceptor) {
            AuthorizationInterceptor_MembersInjector.injectStumper(authorizationInterceptor, (Stumper) this.provideStumperProvider.get());
            AuthorizationInterceptor_MembersInjector.injectDeviceHolder(authorizationInterceptor, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            AuthorizationInterceptor_MembersInjector.injectSiteConfigHolder(authorizationInterceptor, (SiteConfigHolder) this.provideSiteConfigHolderProvider.get());
            AuthorizationInterceptor_MembersInjector.injectSessionProviderHolder(authorizationInterceptor, (SessionProviderHolder) this.provideSessionProviderHolderProvider.get());
            AuthorizationInterceptor_MembersInjector.injectServerTimeHolder(authorizationInterceptor, (ServerTimeHolder) this.provideServerTimeHolderProvider.get());
            return authorizationInterceptor;
        }

        private BasicCrypto injectBasicCrypto(BasicCrypto basicCrypto) {
            BasicCrypto_MembersInjector.injectStumper(basicCrypto, (Stumper) this.provideStumperProvider.get());
            return basicCrypto;
        }

        private FEETSender injectFEETSender(FEETSender fEETSender) {
            FEETSender_MembersInjector.injectFeetService(fEETSender, (FEETService) this.provideFEETServiceProvider.get());
            FEETSender_MembersInjector.injectGson(fEETSender, (Gson) this.provideGsonProvider.get());
            FEETSender_MembersInjector.injectStumper(fEETSender, (Stumper) this.provideStumperProvider.get());
            FEETSender_MembersInjector.injectConnectivityMonitor(fEETSender, (ConnectivityMonitor) this.provideConnectivityMonitorProvider.get());
            return fEETSender;
        }

        private GraphAuthorizationInterceptor injectGraphAuthorizationInterceptor(GraphAuthorizationInterceptor graphAuthorizationInterceptor) {
            GraphAuthorizationInterceptor_MembersInjector.injectStumper(graphAuthorizationInterceptor, (Stumper) this.provideStumperProvider.get());
            GraphAuthorizationInterceptor_MembersInjector.injectDeviceHolder(graphAuthorizationInterceptor, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            GraphAuthorizationInterceptor_MembersInjector.injectSiteConfigHolder(graphAuthorizationInterceptor, (SiteConfigHolder) this.provideSiteConfigHolderProvider.get());
            GraphAuthorizationInterceptor_MembersInjector.injectSessionProviderHolder(graphAuthorizationInterceptor, (SessionProviderHolder) this.provideSessionProviderHolderProvider.get());
            GraphAuthorizationInterceptor_MembersInjector.injectServerTimeHolder(graphAuthorizationInterceptor, (ServerTimeHolder) this.provideServerTimeHolderProvider.get());
            return graphAuthorizationInterceptor;
        }

        private Identity injectIdentity(Identity identity) {
            Identity_MembersInjector.injectSwid(identity, (SWID) this.provideSWIDProvider.get());
            Identity_MembersInjector.injectSiteConfigController(identity, (SiteConfigController) this.provideSiteConfigControllerProvider.get());
            Identity_MembersInjector.injectSession(identity, (Session) this.provideSessionProvider.get());
            Identity_MembersInjector.injectSiteConfigHolder(identity, (SiteConfigHolder) this.provideSiteConfigHolderProvider.get());
            Identity_MembersInjector.injectTelemetry(identity, (Telemetry) this.provideTelemetryProvider.get());
            Identity_MembersInjector.injectDefaultScope(identity, this.defaultScope);
            Identity_MembersInjector.injectStumper(identity, (Stumper) this.provideStumperProvider.get());
            Identity_MembersInjector.injectIdentityConfig(identity, this.identityConfig);
            Identity_MembersInjector.injectTelemetryHolder(identity, (TelemetryHolder) this.provideTelemetryHolderProvider.get());
            Identity_MembersInjector.injectMigrationHandler(identity, (MigrationHandler) this.provideMigrationHandlerProvider.get());
            Identity_MembersInjector.injectDeviceHolder(identity, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            Identity_MembersInjector.injectSessionProviderHolder(identity, (SessionProviderHolder) this.provideSessionProviderHolderProvider.get());
            Identity_MembersInjector.injectUnsecureStorage(identity, (LocalStorage) this.provideUnsecureStorageProvider.get());
            Identity_MembersInjector.injectSecureStorage(identity, (LocalStorage) this.provideSecureStorageProvider.get());
            Identity_MembersInjector.injectBiometrics(identity, (BiometricSupport) this.provideBiometricSupportProvider.get());
            Identity_MembersInjector.injectDslProvider(identity, (DSLProvider) this.provideDSLProvider.get());
            Identity_MembersInjector.injectOidcHandler(identity, (OIDCHandler) this.provideOIDCLoginProvider.get());
            Identity_MembersInjector.injectTokenProvider(identity, identityTokenProvider());
            Identity_MembersInjector.injectTokenHolder(identity, (TokenHolder) this.provideTokenHolderProvider.get());
            Identity_MembersInjector.injectRecaptchaProvider(identity, (RecaptchaProvider) this.provideRecaptchaProvider.get());
            Identity_MembersInjector.injectServerTimeHolder(identity, (ServerTimeHolder) this.provideServerTimeHolderProvider.get());
            Identity_MembersInjector.injectRecoveryHandlerLazy(identity, d.c(this.recoveryHandlerProvider));
            return identity;
        }

        private IdentityActivity injectIdentityActivity(IdentityActivity identityActivity) {
            IdentityActivity_MembersInjector.injectIdentityConfig(identityActivity, this.identityConfig);
            IdentityActivity_MembersInjector.injectTelemetry(identityActivity, (Telemetry) this.provideTelemetryProvider.get());
            IdentityActivity_MembersInjector.injectStumper(identityActivity, (Stumper) this.provideStumperProvider.get());
            return identityActivity;
        }

        private IdentityBiometricSupport injectIdentityBiometricSupport(IdentityBiometricSupport identityBiometricSupport) {
            IdentityBiometricSupport_MembersInjector.injectSecureStorage(identityBiometricSupport, (LocalStorage) this.provideSecureStorageProvider.get());
            IdentityBiometricSupport_MembersInjector.injectUnsecureStorage(identityBiometricSupport, (LocalStorage) this.provideUnsecureStorageProvider.get());
            IdentityBiometricSupport_MembersInjector.injectStumper(identityBiometricSupport, (Stumper) this.provideStumperProvider.get());
            IdentityBiometricSupport_MembersInjector.injectSiteConfigController(identityBiometricSupport, (SiteConfigController) this.provideSiteConfigControllerProvider.get());
            IdentityBiometricSupport_MembersInjector.injectTelemetry(identityBiometricSupport, (Telemetry) this.provideTelemetryProvider.get());
            IdentityBiometricSupport_MembersInjector.injectSwid(identityBiometricSupport, (SWID) this.provideSWIDProvider.get());
            IdentityBiometricSupport_MembersInjector.injectSession(identityBiometricSupport, (Session) this.provideSessionProvider.get());
            IdentityBiometricSupport_MembersInjector.injectIdentityConfig(identityBiometricSupport, this.identityConfig);
            IdentityBiometricSupport_MembersInjector.injectLegacyBiometrics(identityBiometricSupport, (V4BiometricSupport) this.provideLegacyBiometricSupportProvider.get());
            return identityBiometricSupport;
        }

        private IdentityBridge injectIdentityBridge(IdentityBridge identityBridge) {
            IdentityBridge_MembersInjector.injectSecureStorage(identityBridge, (LocalStorage) this.provideSecureStorageProvider.get());
            IdentityBridge_MembersInjector.injectContext(identityBridge, this.appContext);
            IdentityBridge_MembersInjector.injectStumper(identityBridge, (Stumper) this.provideStumperProvider.get());
            IdentityBridge_MembersInjector.injectDefaultScope(identityBridge, this.defaultScope);
            IdentityBridge_MembersInjector.injectRegisteredDeviceHolder(identityBridge, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            IdentityBridge_MembersInjector.injectIdentityConfig(identityBridge, this.identityConfig);
            IdentityBridge_MembersInjector.injectTelemetry(identityBridge, (Telemetry) this.provideTelemetryProvider.get());
            IdentityBridge_MembersInjector.injectSession(identityBridge, (Session) this.provideSessionProvider.get());
            IdentityBridge_MembersInjector.injectSwid(identityBridge, (SWID) this.provideSWIDProvider.get());
            IdentityBridge_MembersInjector.injectBiometrics(identityBridge, (BiometricSupport) this.provideBiometricSupportProvider.get());
            IdentityBridge_MembersInjector.injectSiteConfigHolder(identityBridge, (SiteConfigHolder) this.provideSiteConfigHolderProvider.get());
            IdentityBridge_MembersInjector.injectServerTimeHolder(identityBridge, (ServerTimeHolder) this.provideServerTimeHolderProvider.get());
            return identityBridge;
        }

        private IdentityConfigHeaderOverrideInterceptor injectIdentityConfigHeaderOverrideInterceptor(IdentityConfigHeaderOverrideInterceptor identityConfigHeaderOverrideInterceptor) {
            IdentityConfigHeaderOverrideInterceptor_MembersInjector.injectIdentityConfig(identityConfigHeaderOverrideInterceptor, this.identityConfig);
            IdentityConfigHeaderOverrideInterceptor_MembersInjector.injectStumper(identityConfigHeaderOverrideInterceptor, (Stumper) this.provideStumperProvider.get());
            return identityConfigHeaderOverrideInterceptor;
        }

        private IdentityDSLProvider injectIdentityDSLProvider(IdentityDSLProvider identityDSLProvider) {
            IdentityDSLProvider_MembersInjector.injectTelemetry(identityDSLProvider, (Telemetry) this.provideTelemetryProvider.get());
            IdentityDSLProvider_MembersInjector.injectStumper(identityDSLProvider, (Stumper) this.provideStumperProvider.get());
            IdentityDSLProvider_MembersInjector.injectDslService(identityDSLProvider, (DSLService) this.provideDSLServiceProvider.get());
            IdentityDSLProvider_MembersInjector.injectIdentityConfig(identityDSLProvider, this.identityConfig);
            IdentityDSLProvider_MembersInjector.injectSession(identityDSLProvider, (Session) this.provideSessionProvider.get());
            IdentityDSLProvider_MembersInjector.injectSiteConfigHolder(identityDSLProvider, (SiteConfigHolder) this.provideSiteConfigHolderProvider.get());
            IdentityDSLProvider_MembersInjector.injectSiteConfigController(identityDSLProvider, (SiteConfigController) this.provideSiteConfigControllerProvider.get());
            IdentityDSLProvider_MembersInjector.injectGson(identityDSLProvider, (Gson) this.provideGsonProvider.get());
            IdentityDSLProvider_MembersInjector.injectConnectivityMonitor(identityDSLProvider, (ConnectivityMonitor) this.provideConnectivityMonitorProvider.get());
            return identityDSLProvider;
        }

        private IdentityOIDCHandler injectIdentityOIDCHandler(IdentityOIDCHandler identityOIDCHandler) {
            IdentityOIDCHandler_MembersInjector.injectIdentityConfig(identityOIDCHandler, this.identityConfig);
            IdentityOIDCHandler_MembersInjector.injectStumper(identityOIDCHandler, (Stumper) this.provideStumperProvider.get());
            IdentityOIDCHandler_MembersInjector.injectTelemetry(identityOIDCHandler, (Telemetry) this.provideTelemetryProvider.get());
            IdentityOIDCHandler_MembersInjector.injectIdentityProviderService(identityOIDCHandler, (IdentityProviderService) this.provideIdPServiceProvider.get());
            IdentityOIDCHandler_MembersInjector.injectGraphService(identityOIDCHandler, (OrchestrationGraphService) this.provideOrchestrationGraphServiceProvider.get());
            IdentityOIDCHandler_MembersInjector.injectSession(identityOIDCHandler, this.provideSessionProvider);
            IdentityOIDCHandler_MembersInjector.injectDeviceHolder(identityOIDCHandler, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            IdentityOIDCHandler_MembersInjector.injectSiteConfigHolder(identityOIDCHandler, (SiteConfigHolder) this.provideSiteConfigHolderProvider.get());
            IdentityOIDCHandler_MembersInjector.injectSessionProviderHolder(identityOIDCHandler, (SessionProviderHolder) this.provideSessionProviderHolderProvider.get());
            IdentityOIDCHandler_MembersInjector.injectSwid(identityOIDCHandler, (SWID) this.provideSWIDProvider.get());
            IdentityOIDCHandler_MembersInjector.injectGson(identityOIDCHandler, (Gson) this.provideGsonProvider.get());
            IdentityOIDCHandler_MembersInjector.injectConnectivityMonitor(identityOIDCHandler, (ConnectivityMonitor) this.provideConnectivityMonitorProvider.get());
            IdentityOIDCHandler_MembersInjector.injectServerTimeHolder(identityOIDCHandler, (ServerTimeHolder) this.provideServerTimeHolderProvider.get());
            return identityOIDCHandler;
        }

        private IdentityOptions.IdentityOptionsBuilder injectIdentityOptionsBuilder(IdentityOptions.IdentityOptionsBuilder identityOptionsBuilder) {
            IdentityOptions_IdentityOptionsBuilder_MembersInjector.injectStumper(identityOptionsBuilder, (Stumper) this.provideStumperProvider.get());
            return identityOptionsBuilder;
        }

        private IdentitySession injectIdentitySession(IdentitySession identitySession) {
            IdentitySession_MembersInjector.injectUserHolder(identitySession, (UserHolder) this.provideUserHolderProvider.get());
            IdentitySession_MembersInjector.injectGson(identitySession, (Gson) this.provideStandardGsonProvider.get());
            IdentitySession_MembersInjector.injectSecureStorage(identitySession, (LocalStorage) this.provideSecureStorageProvider.get());
            IdentitySession_MembersInjector.injectUnsecureStorage(identitySession, (LocalStorage) this.provideUnsecureStorageProvider.get());
            IdentitySession_MembersInjector.injectSwid(identitySession, (SWID) this.provideSWIDProvider.get());
            IdentitySession_MembersInjector.injectStumper(identitySession, (Stumper) this.provideStumperProvider.get());
            IdentitySession_MembersInjector.injectTelemetry(identitySession, (Telemetry) this.provideTelemetryProvider.get());
            IdentitySession_MembersInjector.injectIdentityConfig(identitySession, this.identityConfig);
            IdentitySession_MembersInjector.injectDefaultScope(identitySession, this.defaultScope);
            IdentitySession_MembersInjector.injectIdentityProviderService(identitySession, (IdentityProviderService) this.provideIdPServiceProvider.get());
            IdentitySession_MembersInjector.injectGraphService(identitySession, (OrchestrationGraphService) this.provideOrchestrationGraphServiceProvider.get());
            IdentitySession_MembersInjector.injectSiteConfigHolder(identitySession, (SiteConfigHolder) this.provideSiteConfigHolderProvider.get());
            IdentitySession_MembersInjector.injectRefreshTokenScope(identitySession, (p0) this.provideRefreshTokenScopeProvider.get());
            IdentitySession_MembersInjector.injectEnrichScope(identitySession, (p0) this.provideEnrichScopeProvider.get());
            IdentitySession_MembersInjector.injectRegisteredDeviceHolder(identitySession, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            IdentitySession_MembersInjector.injectTokenHolder(identitySession, (TokenHolder) this.provideTokenHolderProvider.get());
            IdentitySession_MembersInjector.injectSessionProviderHolder(identitySession, (SessionProviderHolder) this.provideSessionProviderHolderProvider.get());
            IdentitySession_MembersInjector.injectOidcHandler(identitySession, (OIDCHandler) this.provideOIDCLoginProvider.get());
            IdentitySession_MembersInjector.injectConnectivityMonitor(identitySession, (ConnectivityMonitor) this.provideConnectivityMonitorProvider.get());
            IdentitySession_MembersInjector.injectServerTimeHolder(identitySession, (ServerTimeHolder) this.provideServerTimeHolderProvider.get());
            IdentitySession_MembersInjector.injectDeviceClock(identitySession, (DeviceClock) this.provideDeviceClockProvider.get());
            return identitySession;
        }

        private IdentityTelemetry injectIdentityTelemetry(IdentityTelemetry identityTelemetry) {
            IdentityTelemetry_MembersInjector.injectUnsecureStorage(identityTelemetry, (LocalStorage) this.provideUnsecureStorageProvider.get());
            IdentityTelemetry_MembersInjector.injectRegisteredDeviceHolder(identityTelemetry, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            IdentityTelemetry_MembersInjector.injectSwid(identityTelemetry, (SWID) this.provideSWIDProvider.get());
            IdentityTelemetry_MembersInjector.injectContext(identityTelemetry, this.appContext);
            IdentityTelemetry_MembersInjector.injectEventQueue(identityTelemetry, (EventQueue) this.provideEventQueueProvider.get());
            IdentityTelemetry_MembersInjector.injectIdentityConfig(identityTelemetry, this.identityConfig);
            IdentityTelemetry_MembersInjector.injectSiteConfigHolder(identityTelemetry, (SiteConfigHolder) this.provideSiteConfigHolderProvider.get());
            return identityTelemetry;
        }

        private IdentityViewModel injectIdentityViewModel(IdentityViewModel identityViewModel) {
            IdentityViewModel_MembersInjector.injectStumper(identityViewModel, (Stumper) this.provideStumperProvider.get());
            IdentityViewModel_MembersInjector.injectTelemetry(identityViewModel, (Telemetry) this.provideTelemetryProvider.get());
            IdentityViewModel_MembersInjector.injectRegisteredDevice(identityViewModel, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            IdentityViewModel_MembersInjector.injectUnsecureStorage(identityViewModel, (LocalStorage) this.provideUnsecureStorageProvider.get());
            IdentityViewModel_MembersInjector.injectSecureStorage(identityViewModel, (LocalStorage) this.provideSecureStorageProvider.get());
            return identityViewModel;
        }

        private JWTBuilder injectJWTBuilder(JWTBuilder jWTBuilder) {
            JWTBuilder_MembersInjector.injectStumper(jWTBuilder, (Stumper) this.provideStumperProvider.get());
            JWTBuilder_MembersInjector.injectTelemetry(jWTBuilder, (Telemetry) this.provideTelemetryProvider.get());
            JWTBuilder_MembersInjector.injectClaimAnomalyReporter(jWTBuilder, claimAnomalyReporter());
            return jWTBuilder;
        }

        private LegacyBiometricSupport injectLegacyBiometricSupport(LegacyBiometricSupport legacyBiometricSupport) {
            LegacyBiometricSupport_MembersInjector.injectSecureStorage(legacyBiometricSupport, (LocalStorage) this.provideSecureStorageProvider.get());
            LegacyBiometricSupport_MembersInjector.injectUnsecureStorage(legacyBiometricSupport, (LocalStorage) this.provideUnsecureStorageProvider.get());
            LegacyBiometricSupport_MembersInjector.injectStumper(legacyBiometricSupport, (Stumper) this.provideStumperProvider.get());
            LegacyBiometricSupport_MembersInjector.injectScalpController(legacyBiometricSupport, (SiteConfigController) this.provideSiteConfigControllerProvider.get());
            LegacyBiometricSupport_MembersInjector.injectTelemetry(legacyBiometricSupport, (Telemetry) this.provideTelemetryProvider.get());
            LegacyBiometricSupport_MembersInjector.injectSwid(legacyBiometricSupport, (SWID) this.provideSWIDProvider.get());
            LegacyBiometricSupport_MembersInjector.injectIdentityConfig(legacyBiometricSupport, this.identityConfig);
            return legacyBiometricSupport;
        }

        private LegacyEncryptedSharedPreferences injectLegacyEncryptedSharedPreferences(LegacyEncryptedSharedPreferences legacyEncryptedSharedPreferences) {
            LegacyEncryptedSharedPreferences_MembersInjector.injectStumper(legacyEncryptedSharedPreferences, (Stumper) this.provideStumperProvider.get());
            return legacyEncryptedSharedPreferences;
        }

        private NetworkLoggingInterceptor injectNetworkLoggingInterceptor(NetworkLoggingInterceptor networkLoggingInterceptor) {
            NetworkLoggingInterceptor_MembersInjector.injectStumper(networkLoggingInterceptor, (NetworkStumper) this.provideNetworkStumperProvider.get());
            return networkLoggingInterceptor;
        }

        private NetworkStumper injectNetworkStumper(NetworkStumper networkStumper) {
            NetworkStumper_MembersInjector.injectStumper(networkStumper, (Stumper) this.provideStumperProvider.get());
            return networkStumper;
        }

        private OrchestrationInterceptor injectOrchestrationInterceptor(OrchestrationInterceptor orchestrationInterceptor) {
            OrchestrationInterceptor_MembersInjector.injectStumper(orchestrationInterceptor, (Stumper) this.provideStumperProvider.get());
            return orchestrationInterceptor;
        }

        private SWIDController injectSWIDController(SWIDController sWIDController) {
            SWIDController_MembersInjector.injectUnsecureStorage(sWIDController, (LocalStorage) this.provideUnsecureStorageProvider.get());
            return sWIDController;
        }

        private Stumper injectStumper(Stumper stumper) {
            Stumper_MembersInjector.injectDefaultScope(stumper, this.defaultScope);
            return stumper;
        }

        private TelemetryEventQueue injectTelemetryEventQueue(TelemetryEventQueue telemetryEventQueue) {
            TelemetryEventQueue_MembersInjector.injectSender(telemetryEventQueue, DIModule_ProvideSenderFactory.provideSender(this.dIModule));
            TelemetryEventQueue_MembersInjector.injectEventDatabase(telemetryEventQueue, (TelemetryDatabase) this.provideTelemetryDatabaseProvider.get());
            TelemetryEventQueue_MembersInjector.injectSiteConfigHolder(telemetryEventQueue, (SiteConfigHolder) this.provideSiteConfigHolderProvider.get());
            TelemetryEventQueue_MembersInjector.injectStumper(telemetryEventQueue, (Stumper) this.provideStumperProvider.get());
            TelemetryEventQueue_MembersInjector.injectUnsecureStorage(telemetryEventQueue, (LocalStorage) this.provideUnsecureStorageProvider.get());
            TelemetryEventQueue_MembersInjector.injectRegisteredDeviceHolder(telemetryEventQueue, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            return telemetryEventQueue;
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public ClaimAnomalyReporter claimAnomalyReporter() {
            return new ClaimAnomalyReporter((Stumper) this.provideStumperProvider.get(), (Telemetry) this.provideTelemetryProvider.get());
        }

        IdentityTokenProvider identityTokenProvider() {
            return new IdentityTokenProvider(this.identityConfig, (Session) this.provideSessionProvider.get(), (Telemetry) this.provideTelemetryProvider.get(), (Stumper) this.provideStumperProvider.get(), (TokenHolder) this.provideTokenHolderProvider.get(), (LocalStorage) this.provideSecureStorageProvider.get(), (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get(), (SiteConfigHolder) this.provideSiteConfigHolderProvider.get(), (SWID) this.provideSWIDProvider.get(), (ServerTimeHolder) this.provideServerTimeHolderProvider.get());
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(SharedPreferencesStorage sharedPreferencesStorage) {
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(IdentityTokenProvider identityTokenProvider) {
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(Identity identity) {
            injectIdentity(identity);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(IdentityTelemetry identityTelemetry) {
            injectIdentityTelemetry(identityTelemetry);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(SWIDController sWIDController) {
            injectSWIDController(sWIDController);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(TelemetryEventQueue telemetryEventQueue) {
            injectTelemetryEventQueue(telemetryEventQueue);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(FEETSender fEETSender) {
            injectFEETSender(fEETSender);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(IdentityActivity identityActivity) {
            injectIdentityActivity(identityActivity);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(Stumper stumper) {
            injectStumper(stumper);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(NetworkStumper networkStumper) {
            injectNetworkStumper(networkStumper);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(IdentityOptions.IdentityOptionsBuilder identityOptionsBuilder) {
            injectIdentityOptionsBuilder(identityOptionsBuilder);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(IdentityBridge identityBridge) {
            injectIdentityBridge(identityBridge);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(IdentityViewModel identityViewModel) {
            injectIdentityViewModel(identityViewModel);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(IdentitySession identitySession) {
            injectIdentitySession(identitySession);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(AuthorizationInterceptor authorizationInterceptor) {
            injectAuthorizationInterceptor(authorizationInterceptor);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(LegacyEncryptedSharedPreferences legacyEncryptedSharedPreferences) {
            injectLegacyEncryptedSharedPreferences(legacyEncryptedSharedPreferences);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(BasicCrypto basicCrypto) {
            injectBasicCrypto(basicCrypto);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(NetworkLoggingInterceptor networkLoggingInterceptor) {
            injectNetworkLoggingInterceptor(networkLoggingInterceptor);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(OrchestrationInterceptor orchestrationInterceptor) {
            injectOrchestrationInterceptor(orchestrationInterceptor);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(GraphAuthorizationInterceptor graphAuthorizationInterceptor) {
            injectGraphAuthorizationInterceptor(graphAuthorizationInterceptor);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(IdentityConfigHeaderOverrideInterceptor identityConfigHeaderOverrideInterceptor) {
            injectIdentityConfigHeaderOverrideInterceptor(identityConfigHeaderOverrideInterceptor);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(IdentityBiometricSupport identityBiometricSupport) {
            injectIdentityBiometricSupport(identityBiometricSupport);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(LegacyBiometricSupport legacyBiometricSupport) {
            injectLegacyBiometricSupport(legacyBiometricSupport);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(JWTBuilder jWTBuilder) {
            injectJWTBuilder(jWTBuilder);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(IdentityDSLProvider identityDSLProvider) {
            injectIdentityDSLProvider(identityDSLProvider);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(IdentityOIDCHandler identityOIDCHandler) {
            injectIdentityOIDCHandler(identityOIDCHandler);
        }
    }

    private DaggerDIComponent() {
    }

    public static DIComponent.Builder builder() {
        return new Builder();
    }
}
