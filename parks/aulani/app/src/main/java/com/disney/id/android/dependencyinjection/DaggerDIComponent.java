package com.disney.id.android.dependencyinjection;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.id.android.Identity;
import com.disney.id.android.Identity_MembersInjector;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.bridge.IdentityBridge_MembersInjector;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.configuration.IdentityOptions_IdentityOptionsBuilder_MembersInjector;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.guest.GuestHolder;
import com.disney.id.android.core.logging.NetworkStumper;
import com.disney.id.android.core.logging.NetworkStumper_MembersInjector;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.logging.Stumper_MembersInjector;
import com.disney.id.android.core.migration.LegacyEncryptedSharedPreferences;
import com.disney.id.android.core.migration.LegacyEncryptedSharedPreferences_MembersInjector;
import com.disney.id.android.core.migration.MigrationHandler;
import com.disney.id.android.core.migration.crypto.BasicCrypto;
import com.disney.id.android.core.migration.crypto.BasicCrypto_MembersInjector;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.core.swid.SWIDController;
import com.disney.id.android.core.swid.SWIDController_MembersInjector;
import com.disney.id.android.network.FEETService;
import com.disney.id.android.network.IdentityProviderService;
import com.disney.id.android.network.MigrationService;
import com.disney.id.android.network.OrchestrationService;
import com.disney.id.android.network.interceptors.AuthorizationInterceptor;
import com.disney.id.android.network.interceptors.AuthorizationInterceptor_MembersInjector;
import com.disney.id.android.network.interceptors.NetworkLoggingInterceptor;
import com.disney.id.android.network.interceptors.NetworkLoggingInterceptor_MembersInjector;
import com.disney.id.android.network.interceptors.OrchestrationInterceptor;
import com.disney.id.android.network.interceptors.OrchestrationInterceptor_MembersInjector;
import com.disney.id.android.session.IdentitySession;
import com.disney.id.android.session.IdentitySession_MembersInjector;
import com.disney.id.android.session.Session;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.storage.SharedPreferencesStorage;
import com.disney.id.android.storage.SharedStorage;
import com.disney.id.android.storage.account.AccountAccess;
import com.disney.id.android.storage.account.AccountListener;
import com.disney.id.android.storage.account.AccountListener_MembersInjector;
import com.disney.id.android.storage.account.AccountStorage;
import com.disney.id.android.storage.account.AccountStorage_MembersInjector;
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
import com.google.gson.Gson;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DaggerDIComponent {
    private DaggerDIComponent() {
    }

    public static DIComponent.Builder builder() {
        return new Builder();
    }

    private static final class Builder implements DIComponent.Builder {
        private Context appContext;
        private DIModule dIModule;
        private CoroutineScope defaultScope;
        private IdentityConfig identityConfig;

        private Builder() {
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent.Builder
        public Builder appContext(Context appContext) {
            this.appContext = (Context) Preconditions.checkNotNull(appContext);
            return this;
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent.Builder
        public Builder identityConfig(IdentityConfig identityConfig) {
            this.identityConfig = (IdentityConfig) Preconditions.checkNotNull(identityConfig);
            return this;
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent.Builder
        public Builder defaultScope(CoroutineScope defaultScope) {
            this.defaultScope = (CoroutineScope) Preconditions.checkNotNull(defaultScope);
            return this;
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent.Builder
        public Builder dIModule(DIModule diModule) {
            this.dIModule = (DIModule) Preconditions.checkNotNull(diModule);
            return this;
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent.Builder
        public DIComponent build() {
            Preconditions.checkBuilderRequirement(this.appContext, Context.class);
            Preconditions.checkBuilderRequirement(this.identityConfig, IdentityConfig.class);
            Preconditions.checkBuilderRequirement(this.defaultScope, CoroutineScope.class);
            if (this.dIModule == null) {
                this.dIModule = new DIModule();
            }
            return new DIComponentImpl(this.dIModule, this.appContext, this.identityConfig, this.defaultScope);
        }
    }

    private static final class DIComponentImpl implements DIComponent {
        private final Context appContext;
        Provider<Context> appContextProvider;
        private final DIComponentImpl dIComponentImpl = this;
        private final DIModule dIModule;
        private final CoroutineScope defaultScope;
        Provider<CoroutineScope> defaultScopeProvider;
        private final IdentityConfig identityConfig;
        Provider<IdentityConfig> identityConfigProvider;
        Provider<AccountAccess> provideAccountAccessProvider;
        Provider<EventQueue> provideEventQueueProvider;
        Provider<OkHttpClient> provideFEETOkHttpClientProvider;
        Provider<FEETService> provideFEETServiceProvider;
        Provider<HttpUrl> provideFEETUrlProvider;
        Provider<Gson> provideGsonProvider;
        Provider<GuestHolder> provideGuestHolderProvider;
        Provider<OkHttpClient> provideIdPOkHttpClientProvider;
        Provider<IdentityProviderService> provideIdPServiceProvider;
        Provider<String> provideIdPURLProvider;
        Provider<MigrationHandler> provideMigrationHandlerProvider;
        Provider<OkHttpClient> provideMigrationOkHttpClientProvider;
        Provider<MigrationService> provideMigrationServiceProvider;
        Provider<NetworkStumper> provideNetworkStumperProvider;
        Provider<OkHttpClient> provideOPOkHttpClientProvider;
        Provider<OrchestrationService> provideOPServiceProvider;
        Provider<String> provideOPURLProvider;
        Provider<CoroutineScope> provideRefreshTokenScopeProvider;
        Provider<RegisteredDeviceHolder> provideRegisteredDeviceHolderProvider;
        Provider<SWID> provideSWIDProvider;
        Provider<SharedPreferences> provideSecureSharedPreferencesProvider;
        Provider<LocalStorage> provideSecureStorageProvider;
        Provider<CoroutineScope> provideSenderScopeProvider;
        Provider<Session> provideSessionProvider;
        Provider<SharedStorage> provideSharedStorageProvider;
        Provider<SiteConfigController> provideSiteConfigControllerProvider;
        Provider<SiteConfigHolder> provideSiteConfigHolderProvider;
        Provider<Stumper> provideStumperProvider;
        Provider<TelemetryDatabase> provideTelemetryDatabaseProvider;
        Provider<TelemetryHolder> provideTelemetryHolderProvider;
        Provider<Telemetry> provideTelemetryProvider;
        Provider<CoroutineScope> provideTelemetryScopeProvider;
        Provider<SharedPreferences> provideUnsecureSharedPreferencesProvider;
        Provider<LocalStorage> provideUnsecureStorageProvider;

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(SharedPreferencesStorage sharedPreferencesStorage) {
        }

        DIComponentImpl(DIModule dIModuleParam, Context appContextParam, IdentityConfig identityConfigParam, CoroutineScope defaultScopeParam) {
            this.defaultScope = defaultScopeParam;
            this.identityConfig = identityConfigParam;
            this.appContext = appContextParam;
            this.dIModule = dIModuleParam;
            initialize(dIModuleParam, appContextParam, identityConfigParam, defaultScopeParam);
            initialize2(dIModuleParam, appContextParam, identityConfigParam, defaultScopeParam);
        }

        private void initialize(final DIModule dIModuleParam, final Context appContextParam, final IdentityConfig identityConfigParam, final CoroutineScope defaultScopeParam) {
            Factory factoryCreate = InstanceFactory.create(identityConfigParam);
            this.identityConfigProvider = factoryCreate;
            this.provideSWIDProvider = DoubleCheck.provider(DIModule_ProvideSWIDFactory.create(dIModuleParam, factoryCreate));
            this.provideGuestHolderProvider = DoubleCheck.provider(DIModule_ProvideGuestHolderFactory.create(dIModuleParam));
            Factory factoryCreate2 = InstanceFactory.create(appContextParam);
            this.appContextProvider = factoryCreate2;
            this.provideUnsecureSharedPreferencesProvider = DoubleCheck.provider(DIModule_ProvideUnsecureSharedPreferencesFactory.create(dIModuleParam, factoryCreate2));
            this.provideStumperProvider = DoubleCheck.provider(DIModule_ProvideStumperFactory.create(dIModuleParam));
            Provider<TelemetryHolder> provider = DoubleCheck.provider(DIModule_ProvideTelemetryHolderFactory.create(dIModuleParam));
            this.provideTelemetryHolderProvider = provider;
            this.provideUnsecureStorageProvider = DoubleCheck.provider(DIModule_ProvideUnsecureStorageFactory.create(dIModuleParam, this.provideUnsecureSharedPreferencesProvider, this.provideStumperProvider, provider));
            this.provideOPOkHttpClientProvider = DoubleCheck.provider(DIModule_ProvideOPOkHttpClientFactory.create(dIModuleParam, this.appContextProvider));
            this.provideOPURLProvider = DIModule_ProvideOPURLFactory.create(dIModuleParam, this.identityConfigProvider);
            Provider<Gson> provider2 = DoubleCheck.provider(DIModule_ProvideGsonFactory.create(dIModuleParam));
            this.provideGsonProvider = provider2;
            this.provideOPServiceProvider = DoubleCheck.provider(DIModule_ProvideOPServiceFactory.create(dIModuleParam, this.provideOPOkHttpClientProvider, this.provideOPURLProvider, provider2));
            this.provideSiteConfigHolderProvider = DoubleCheck.provider(DIModule_ProvideSiteConfigHolderFactory.create(dIModuleParam));
            this.provideTelemetryProvider = DoubleCheck.provider(DIModule_ProvideTelemetryFactory.create(dIModuleParam));
            Factory factoryCreate3 = InstanceFactory.create(defaultScopeParam);
            this.defaultScopeProvider = factoryCreate3;
            this.provideSiteConfigControllerProvider = DoubleCheck.provider(DIModule_ProvideSiteConfigControllerFactory.create(dIModuleParam, this.appContextProvider, this.provideUnsecureStorageProvider, this.identityConfigProvider, this.provideOPServiceProvider, this.provideSiteConfigHolderProvider, this.provideTelemetryProvider, this.provideStumperProvider, factoryCreate3));
            this.provideSessionProvider = DoubleCheck.provider(DIModule_ProvideSessionFactory.create(dIModuleParam));
            Provider<OkHttpClient> provider3 = DoubleCheck.provider(DIModule_ProvideMigrationOkHttpClientFactory.create(dIModuleParam, this.appContextProvider));
            this.provideMigrationOkHttpClientProvider = provider3;
            this.provideMigrationServiceProvider = DoubleCheck.provider(DIModule_ProvideMigrationServiceFactory.create(dIModuleParam, provider3, this.provideOPURLProvider, this.provideGsonProvider));
            Provider<SharedPreferences> provider4 = DoubleCheck.provider(DIModule_ProvideSecureSharedPreferencesFactory.create(dIModuleParam, this.appContextProvider));
            this.provideSecureSharedPreferencesProvider = provider4;
            Provider<LocalStorage> provider5 = DoubleCheck.provider(DIModule_ProvideSecureStorageFactory.create(dIModuleParam, provider4, this.provideStumperProvider, this.provideTelemetryHolderProvider));
            this.provideSecureStorageProvider = provider5;
            this.provideMigrationHandlerProvider = DoubleCheck.provider(DIModule_ProvideMigrationHandlerFactory.create(dIModuleParam, this.appContextProvider, this.provideMigrationServiceProvider, provider5, this.provideUnsecureStorageProvider, this.identityConfigProvider, this.provideTelemetryProvider, this.provideStumperProvider));
            this.provideRegisteredDeviceHolderProvider = DoubleCheck.provider(DIModule_ProvideRegisteredDeviceHolderFactory.create(dIModuleParam));
            this.provideTelemetryScopeProvider = DoubleCheck.provider(DIModule_ProvideTelemetryScopeFactory.create(dIModuleParam, this.provideStumperProvider, this.defaultScopeProvider));
            this.provideSenderScopeProvider = DoubleCheck.provider(DIModule_ProvideSenderScopeFactory.create(dIModuleParam, this.provideStumperProvider, this.defaultScopeProvider));
        }

        private void initialize2(final DIModule dIModuleParam, final Context appContextParam, final IdentityConfig identityConfigParam, final CoroutineScope defaultScopeParam) {
            this.provideEventQueueProvider = DoubleCheck.provider(DIModule_ProvideEventQueueFactory.create(dIModuleParam, this.appContextProvider, this.provideTelemetryScopeProvider, this.provideSenderScopeProvider));
            this.provideAccountAccessProvider = DoubleCheck.provider(DIModule_ProvideAccountAccessFactory.create(dIModuleParam, this.appContextProvider));
            this.provideTelemetryDatabaseProvider = DoubleCheck.provider(DIModule_ProvideTelemetryDatabaseFactory.create(dIModuleParam, this.appContextProvider));
            this.provideFEETOkHttpClientProvider = DoubleCheck.provider(DIModule_ProvideFEETOkHttpClientFactory.create(dIModuleParam, this.appContextProvider));
            DIModule_ProvideFEETUrlFactory dIModule_ProvideFEETUrlFactoryCreate = DIModule_ProvideFEETUrlFactory.create(dIModuleParam, this.identityConfigProvider);
            this.provideFEETUrlProvider = dIModule_ProvideFEETUrlFactoryCreate;
            this.provideFEETServiceProvider = DoubleCheck.provider(DIModule_ProvideFEETServiceFactory.create(dIModuleParam, this.provideFEETOkHttpClientProvider, dIModule_ProvideFEETUrlFactoryCreate));
            this.provideSharedStorageProvider = DoubleCheck.provider(DIModule_ProvideSharedStorageFactory.create(dIModuleParam));
            this.provideIdPOkHttpClientProvider = DoubleCheck.provider(DIModule_ProvideIdPOkHttpClientFactory.create(dIModuleParam, this.appContextProvider));
            DIModule_ProvideIdPURLFactory dIModule_ProvideIdPURLFactoryCreate = DIModule_ProvideIdPURLFactory.create(dIModuleParam, this.identityConfigProvider);
            this.provideIdPURLProvider = dIModule_ProvideIdPURLFactoryCreate;
            this.provideIdPServiceProvider = DoubleCheck.provider(DIModule_ProvideIdPServiceFactory.create(dIModuleParam, this.provideIdPOkHttpClientProvider, dIModule_ProvideIdPURLFactoryCreate, this.provideGsonProvider));
            this.provideRefreshTokenScopeProvider = DoubleCheck.provider(DIModule_ProvideRefreshTokenScopeFactory.create(dIModuleParam, this.defaultScopeProvider));
            this.provideNetworkStumperProvider = DoubleCheck.provider(DIModule_ProvideNetworkStumperFactory.create(dIModuleParam));
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(Identity identitySDK) {
            injectIdentity(identitySDK);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(IdentityTelemetry telemetry) {
            injectIdentityTelemetry(telemetry);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(SWIDController swidController) {
            injectSWIDController(swidController);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(AccountListener accountListener) {
            injectAccountListener(accountListener);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(AccountStorage accountStorage) {
            injectAccountStorage(accountStorage);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(TelemetryEventQueue eventQueue) {
            injectTelemetryEventQueue(eventQueue);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(FEETSender sender) {
            injectFEETSender(sender);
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
        public void inject(AuthorizationInterceptor ai) {
            injectAuthorizationInterceptor(ai);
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
        public void inject(NetworkLoggingInterceptor loggingInterceptor) {
            injectNetworkLoggingInterceptor(loggingInterceptor);
        }

        @Override // com.disney.id.android.dependencyinjection.DIComponent
        public void inject(OrchestrationInterceptor orchestrationInterceptor) {
            injectOrchestrationInterceptor(orchestrationInterceptor);
        }

        private Identity injectIdentity(Identity instance) {
            Identity_MembersInjector.injectSwid(instance, (SWID) this.provideSWIDProvider.get());
            Identity_MembersInjector.injectGuestHolder(instance, (GuestHolder) this.provideGuestHolderProvider.get());
            Identity_MembersInjector.injectSiteConfigController(instance, (SiteConfigController) this.provideSiteConfigControllerProvider.get());
            Identity_MembersInjector.injectSession(instance, (Session) this.provideSessionProvider.get());
            Identity_MembersInjector.injectSiteConfigHolder(instance, (SiteConfigHolder) this.provideSiteConfigHolderProvider.get());
            Identity_MembersInjector.injectTelemetry(instance, (Telemetry) this.provideTelemetryProvider.get());
            Identity_MembersInjector.injectDefaultScope(instance, this.defaultScope);
            Identity_MembersInjector.injectStumper(instance, (Stumper) this.provideStumperProvider.get());
            Identity_MembersInjector.injectIdentityConfig(instance, this.identityConfig);
            Identity_MembersInjector.injectTelemetryHolder(instance, (TelemetryHolder) this.provideTelemetryHolderProvider.get());
            Identity_MembersInjector.injectMigrationHandler(instance, (MigrationHandler) this.provideMigrationHandlerProvider.get());
            Identity_MembersInjector.injectDeviceHolder(instance, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            Identity_MembersInjector.injectUnsecureStorage(instance, (LocalStorage) this.provideUnsecureStorageProvider.get());
            return instance;
        }

        private IdentityTelemetry injectIdentityTelemetry(IdentityTelemetry instance2) {
            IdentityTelemetry_MembersInjector.injectUnsecureStorage(instance2, (LocalStorage) this.provideUnsecureStorageProvider.get());
            IdentityTelemetry_MembersInjector.injectRegisteredDeviceHolder(instance2, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            IdentityTelemetry_MembersInjector.injectSwid(instance2, (SWID) this.provideSWIDProvider.get());
            IdentityTelemetry_MembersInjector.injectContext(instance2, this.appContext);
            IdentityTelemetry_MembersInjector.injectEventQueue(instance2, (EventQueue) this.provideEventQueueProvider.get());
            IdentityTelemetry_MembersInjector.injectIdentityConfig(instance2, this.identityConfig);
            IdentityTelemetry_MembersInjector.injectSiteConfigHolder(instance2, (SiteConfigHolder) this.provideSiteConfigHolderProvider.get());
            return instance2;
        }

        private SWIDController injectSWIDController(SWIDController instance3) {
            SWIDController_MembersInjector.injectUnsecureStorage(instance3, (LocalStorage) this.provideUnsecureStorageProvider.get());
            return instance3;
        }

        private AccountListener injectAccountListener(AccountListener instance4) {
            AccountListener_MembersInjector.injectAccountAccess(instance4, (AccountAccess) this.provideAccountAccessProvider.get());
            AccountListener_MembersInjector.injectSecureStorage(instance4, (LocalStorage) this.provideSecureStorageProvider.get());
            AccountListener_MembersInjector.injectTelemetry(instance4, (Telemetry) this.provideTelemetryProvider.get());
            AccountListener_MembersInjector.injectStumper(instance4, (Stumper) this.provideStumperProvider.get());
            return instance4;
        }

        private AccountStorage injectAccountStorage(AccountStorage instance5) {
            AccountStorage_MembersInjector.injectAccountAccess(instance5, (AccountAccess) this.provideAccountAccessProvider.get());
            AccountStorage_MembersInjector.injectGson(instance5, (Gson) this.provideGsonProvider.get());
            AccountStorage_MembersInjector.injectTelemetry(instance5, (Telemetry) this.provideTelemetryProvider.get());
            AccountStorage_MembersInjector.injectStumper(instance5, (Stumper) this.provideStumperProvider.get());
            return instance5;
        }

        private TelemetryEventQueue injectTelemetryEventQueue(TelemetryEventQueue instance6) {
            TelemetryEventQueue_MembersInjector.injectSender(instance6, DIModule_ProvideSenderFactory.provideSender(this.dIModule));
            TelemetryEventQueue_MembersInjector.injectEventDatabase(instance6, (TelemetryDatabase) this.provideTelemetryDatabaseProvider.get());
            TelemetryEventQueue_MembersInjector.injectSiteConfigHolder(instance6, (SiteConfigHolder) this.provideSiteConfigHolderProvider.get());
            TelemetryEventQueue_MembersInjector.injectStumper(instance6, (Stumper) this.provideStumperProvider.get());
            TelemetryEventQueue_MembersInjector.injectUnsecureStorage(instance6, (LocalStorage) this.provideUnsecureStorageProvider.get());
            TelemetryEventQueue_MembersInjector.injectRegisteredDeviceHolder(instance6, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            return instance6;
        }

        private FEETSender injectFEETSender(FEETSender instance7) {
            FEETSender_MembersInjector.injectFeetService(instance7, (FEETService) this.provideFEETServiceProvider.get());
            FEETSender_MembersInjector.injectGson(instance7, (Gson) this.provideGsonProvider.get());
            FEETSender_MembersInjector.injectStumper(instance7, (Stumper) this.provideStumperProvider.get());
            return instance7;
        }

        private IdentityActivity injectIdentityActivity(IdentityActivity instance8) {
            IdentityActivity_MembersInjector.injectIdentityConfig(instance8, this.identityConfig);
            IdentityActivity_MembersInjector.injectTelemetry(instance8, (Telemetry) this.provideTelemetryProvider.get());
            IdentityActivity_MembersInjector.injectStumper(instance8, (Stumper) this.provideStumperProvider.get());
            IdentityActivity_MembersInjector.injectAccountAccess(instance8, (AccountAccess) this.provideAccountAccessProvider.get());
            return instance8;
        }

        private Stumper injectStumper(Stumper instance9) {
            Stumper_MembersInjector.injectDefaultScope(instance9, this.defaultScope);
            return instance9;
        }

        private NetworkStumper injectNetworkStumper(NetworkStumper instance10) {
            NetworkStumper_MembersInjector.injectStumper(instance10, (Stumper) this.provideStumperProvider.get());
            return instance10;
        }

        private IdentityOptions.IdentityOptionsBuilder injectIdentityOptionsBuilder(IdentityOptions.IdentityOptionsBuilder instance11) {
            IdentityOptions_IdentityOptionsBuilder_MembersInjector.injectStumper(instance11, (Stumper) this.provideStumperProvider.get());
            return instance11;
        }

        private IdentityBridge injectIdentityBridge(IdentityBridge instance12) {
            IdentityBridge_MembersInjector.injectSecureStorage(instance12, (LocalStorage) this.provideSecureStorageProvider.get());
            IdentityBridge_MembersInjector.injectContext(instance12, this.appContext);
            IdentityBridge_MembersInjector.injectStumper(instance12, (Stumper) this.provideStumperProvider.get());
            IdentityBridge_MembersInjector.injectDefaultScope(instance12, this.defaultScope);
            IdentityBridge_MembersInjector.injectGuestHolder(instance12, (GuestHolder) this.provideGuestHolderProvider.get());
            IdentityBridge_MembersInjector.injectRegisteredDeviceHolder(instance12, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            IdentityBridge_MembersInjector.injectIdentityConfig(instance12, this.identityConfig);
            IdentityBridge_MembersInjector.injectTelemetry(instance12, (Telemetry) this.provideTelemetryProvider.get());
            IdentityBridge_MembersInjector.injectSession(instance12, (Session) this.provideSessionProvider.get());
            IdentityBridge_MembersInjector.injectSwid(instance12, (SWID) this.provideSWIDProvider.get());
            IdentityBridge_MembersInjector.injectSharedStorage(instance12, (SharedStorage) this.provideSharedStorageProvider.get());
            return instance12;
        }

        private IdentityViewModel injectIdentityViewModel(IdentityViewModel instance13) {
            IdentityViewModel_MembersInjector.injectStumper(instance13, (Stumper) this.provideStumperProvider.get());
            IdentityViewModel_MembersInjector.injectTelemetry(instance13, (Telemetry) this.provideTelemetryProvider.get());
            IdentityViewModel_MembersInjector.injectRegisteredDevice(instance13, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            IdentityViewModel_MembersInjector.injectUnsecureStorage(instance13, (LocalStorage) this.provideUnsecureStorageProvider.get());
            return instance13;
        }

        private IdentitySession injectIdentitySession(IdentitySession instance14) {
            IdentitySession_MembersInjector.injectGuestHolder(instance14, (GuestHolder) this.provideGuestHolderProvider.get());
            IdentitySession_MembersInjector.injectSecureStorage(instance14, (LocalStorage) this.provideSecureStorageProvider.get());
            IdentitySession_MembersInjector.injectUnsecureStorage(instance14, (LocalStorage) this.provideUnsecureStorageProvider.get());
            IdentitySession_MembersInjector.injectSwid(instance14, (SWID) this.provideSWIDProvider.get());
            IdentitySession_MembersInjector.injectStumper(instance14, (Stumper) this.provideStumperProvider.get());
            IdentitySession_MembersInjector.injectTelemetry(instance14, (Telemetry) this.provideTelemetryProvider.get());
            IdentitySession_MembersInjector.injectIdentityConfig(instance14, this.identityConfig);
            IdentitySession_MembersInjector.injectDefaultScope(instance14, this.defaultScope);
            IdentitySession_MembersInjector.injectIdentityProviderService(instance14, (IdentityProviderService) this.provideIdPServiceProvider.get());
            IdentitySession_MembersInjector.injectOrchestrationService(instance14, (OrchestrationService) this.provideOPServiceProvider.get());
            IdentitySession_MembersInjector.injectSiteConfigHolder(instance14, (SiteConfigHolder) this.provideSiteConfigHolderProvider.get());
            IdentitySession_MembersInjector.injectRefreshTokenScope(instance14, (CoroutineScope) this.provideRefreshTokenScopeProvider.get());
            IdentitySession_MembersInjector.injectRegisteredDeviceHolder(instance14, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            return instance14;
        }

        private AuthorizationInterceptor injectAuthorizationInterceptor(AuthorizationInterceptor instance15) {
            AuthorizationInterceptor_MembersInjector.injectGuestHolder(instance15, (GuestHolder) this.provideGuestHolderProvider.get());
            AuthorizationInterceptor_MembersInjector.injectStumper(instance15, (Stumper) this.provideStumperProvider.get());
            AuthorizationInterceptor_MembersInjector.injectDeviceHolder(instance15, (RegisteredDeviceHolder) this.provideRegisteredDeviceHolderProvider.get());
            return instance15;
        }

        private LegacyEncryptedSharedPreferences injectLegacyEncryptedSharedPreferences(LegacyEncryptedSharedPreferences instance16) {
            LegacyEncryptedSharedPreferences_MembersInjector.injectStumper(instance16, (Stumper) this.provideStumperProvider.get());
            return instance16;
        }

        private BasicCrypto injectBasicCrypto(BasicCrypto instance17) {
            BasicCrypto_MembersInjector.injectStumper(instance17, (Stumper) this.provideStumperProvider.get());
            return instance17;
        }

        private NetworkLoggingInterceptor injectNetworkLoggingInterceptor(NetworkLoggingInterceptor instance18) {
            NetworkLoggingInterceptor_MembersInjector.injectStumper(instance18, (NetworkStumper) this.provideNetworkStumperProvider.get());
            return instance18;
        }

        private OrchestrationInterceptor injectOrchestrationInterceptor(OrchestrationInterceptor instance19) {
            OrchestrationInterceptor_MembersInjector.injectStumper(instance19, (Stumper) this.provideStumperProvider.get());
            return instance19;
        }
    }
}
