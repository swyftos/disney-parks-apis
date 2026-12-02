package com.disney.cruise.disneycruise.di;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import com.disney.cruise.disneycruise.deeplink.DeepLinkActivityLifecycleCallbacks;
import com.disney.cruise.disneycruise.deeplink.DeepLinkActivityLifecycleCallbacks_Factory;
import com.disney.cruise.disneycruise.deeplink.DeepLinkDispatcherActivity;
import com.disney.cruise.disneycruise.deeplink.DeepLinkDispatcherActivity_MembersInjector;
import com.disney.cruise.disneycruise.feature.futurecruise.VacationPlanningDeskRepository;
import com.disney.cruise.disneycruise.feature.futurecruise.VacationPlanningDeskRepository_Factory;
import com.disney.cruise.disneycruise.repositories.FinderRepository;
import com.disney.cruise.disneycruise.repositories.FinderRepository_Factory;
import com.disney.cruise.disneycruise.vmtm.MagicBLEEventLogger;
import com.disney.cruise.disneycruise.vmtm.MbleAuthInterceptorInstance;
import com.disney.cruise.disneycruise.vmtm.MbleAuthInterceptorInstance_Factory;
import com.disney.cruise.disneycruise.vmtm.MbleCoreEnvironmentInstance_Factory;
import com.disney.cruise.disneycruise.vmtm.MbleCoreLoggerImpl;
import com.disney.cruise.disneycruise.vmtm.MbleCoreLoggerImpl_Factory;
import com.disney.cruise.disneycruise.vmtm.MbleCoreTogglesInstance_Factory;
import com.disney.cruise.disneycruise.vmtm.MbleUserInfoInstance;
import com.disney.cruise.disneycruise.vmtm.MbleUserInfoInstance_Factory;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.di.CommonsModule_ProvideBusFactory;
import com.disney.wdpro.commons.di.CommonsModule_ProvideStickyBusFactory;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.mblecore.api.UrlBuilder;
import com.disney.wdpro.mblecore.api.UrlBuilderImpl;
import com.disney.wdpro.mblecore.api.UrlBuilderImpl_Factory;
import com.disney.wdpro.mblecore.api.VmmsApiClient;
import com.disney.wdpro.mblecore.api.VmmsApiClientImpl;
import com.disney.wdpro.mblecore.api.VmmsApiClientImpl_Factory;
import com.disney.wdpro.mblecore.api.VmmsManager;
import com.disney.wdpro.mblecore.api.VmmsManagerImpl;
import com.disney.wdpro.mblecore.api.VmmsManagerImpl_Factory;
import com.disney.wdpro.mblecore.common.MbleCoreEnvironment;
import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import com.disney.wdpro.mblecore.data.MbleTokenManager;
import com.disney.wdpro.mblecore.data.MbleTokenManagerImpl;
import com.disney.wdpro.mblecore.data.MbleTokenManagerImpl_Factory;
import com.disney.wdpro.mblecore.data.manager.MbleDataManager;
import com.disney.wdpro.mblecore.data.manager.MbleDataManagerImpl;
import com.disney.wdpro.mblecore.data.manager.MbleDataManagerImpl_Factory;
import com.disney.wdpro.mblecore.di.MbleCoreComponent;
import com.disney.wdpro.mblecore.di.MbleCoreModule;
import com.disney.wdpro.mblecore.di.MbleCoreModule_ProvideMbleCoreLoggerFactory;
import com.disney.wdpro.mblecore.di.MbleCoreModule_ProvideMbleCoreTogglesFactory;
import com.disney.wdpro.mblecore.di.MbleCoreModule_ProvideMbleDataManagerImplFactory;
import com.disney.wdpro.mblecore.di.MbleCoreModule_ProvideMbleEnvironmentFactory;
import com.disney.wdpro.mblecore.di.MbleCoreModule_ProvideMbleUserInfoFactory;
import com.disney.wdpro.mblecore.di.MbleCoreModule_ProvideUrlBuilderFactory;
import com.disney.wdpro.mblecore.di.MbleCoreModule_ProvideVmmsApiClientFactory;
import com.disney.wdpro.mblecore.di.MbleCoreModule_ProvideVmmsManagerFactory;
import com.disney.wdpro.mblecore.di.MbleCoreModule_ProvidesMbleAdvertisingManager;
import com.disney.wdpro.mblecore.di.MbleCoreModule_ProvidesMbleCoreManager;
import com.disney.wdpro.mblecore.di.MbleCoreModule_ProvidesMbleEventPosterFactory;
import com.disney.wdpro.mblecore.di.MbleCoreModule_ProvidesMbleTokenManager;
import com.disney.wdpro.mblecore.events.MbleEventPoster;
import com.disney.wdpro.mblecore.events.MbleEventPosterImpl;
import com.disney.wdpro.mblecore.events.MbleEventPosterImpl_Factory;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManager;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManagerImpl;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManagerImpl_Factory;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import com.disney.wdpro.mblecore.manager.MbleCoreManagerImpl;
import com.disney.wdpro.mblecore.manager.MbleCoreManagerImpl_Factory;
import com.disney.wdpro.mblecore.services.MbleAdvertiserService;
import com.disney.wdpro.mblecore.services.MbleAdvertiserService_MembersInjector;
import com.disney.wdpro.mblecore.services.MbleAdvertisingScheduler;
import com.disney.wdpro.mblecore.services.MbleAdvertisingScheduler_MembersInjector;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper_Factory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideDecoderFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideHttpApiClientFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideInvocationCacheFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideInvocationCallableFactoryFactory;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule_ProvideProxyFactoryFactory;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics_Factory;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.GuestData_Factory;
import com.go.disney.disneycruise.deeplink.DeepLinkDispatcher;
import com.go.disney.disneycruise.deeplink.DeepLinkDispatcher_Factory;
import com.go.disney.disneycruise.deeplink.config.BaseDeepLinkNavigationProvider;
import com.go.disney.disneycruise.deeplink.config.DeepLinkConfig;
import com.go.disney.disneycruise.deeplink.config.DeepLinkNavigationProvider;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManagerImpl;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManagerImpl_Factory;
import com.go.disney.disneycruise.di.ApplicationModule;
import com.go.disney.disneycruise.di.ApplicationModule_ProvideApplicationConfigurationFactory;
import com.go.disney.disneycruise.di.ApplicationModule_ProvideApplicationContextFactory;
import com.go.disney.disneycruise.di.DclCommonsModule;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideAppMetricsHelperFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideCryptoSecurityUtilsFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideDclSettingsPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideGtmConfigSharedPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideGuestDataPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideKeyGenParameterSpecFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideKeyStoreFactory;
import com.go.disney.disneycruise.settings.DclSettings;
import com.go.disney.disneycruise.settings.DclSettings_Factory;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore_Factory;
import com.go.disney.disneycruise.util.KeyStoreHelper;
import com.go.disney.disneycruise.util.KeyStoreHelper_Factory;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtilsImpl_Factory;
import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import java.security.KeyStore;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DaggerDclAppComponent {
    private DaggerDclAppComponent() {
    }

    public static DclAppComponent.Builder builder() {
        return new Builder();
    }

    private static final class Builder implements DclAppComponent.Builder {
        private Application application;
        private ApplicationModule applicationModule;
        private DclRoutingModule dclRoutingModule;

        private Builder() {
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent.Builder
        public Builder application(Application application) {
            this.application = (Application) Preconditions.checkNotNull(application);
            return this;
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent.Builder
        @Deprecated
        public Builder deepLinksModule(DCLDeepLinksModule deepLinksModule) {
            Preconditions.checkNotNull(deepLinksModule);
            return this;
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent.Builder
        public Builder dclRoutingModule(DclRoutingModule dclRoutingModule) {
            this.dclRoutingModule = (DclRoutingModule) Preconditions.checkNotNull(dclRoutingModule);
            return this;
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent.Builder
        public Builder applicationModule(ApplicationModule module) {
            this.applicationModule = (ApplicationModule) Preconditions.checkNotNull(module);
            return this;
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent.Builder
        public DclAppComponent build() {
            Preconditions.checkBuilderRequirement(this.application, Application.class);
            Preconditions.checkBuilderRequirement(this.dclRoutingModule, DclRoutingModule.class);
            Preconditions.checkBuilderRequirement(this.applicationModule, ApplicationModule.class);
            return new DclAppComponentImpl(this.dclRoutingModule, new DclCommonsModule(), this.applicationModule, new MbleCoreModule(), new MagicBleCoreModule(), this.application);
        }
    }

    private static final class MbleCoreComponentImpl implements MbleCoreComponent {
        private final DclAppComponentImpl dclAppComponentImpl;
        private final MbleCoreComponentImpl mbleCoreComponentImpl = this;

        MbleCoreComponentImpl(DclAppComponentImpl dclAppComponentImpl) {
            this.dclAppComponentImpl = dclAppComponentImpl;
        }

        public void inject(MbleAdvertiserService service) {
            injectMbleAdvertiserService(service);
        }

        public void inject(MbleAdvertisingScheduler service) {
            injectMbleAdvertisingScheduler(service);
        }

        private MbleAdvertiserService injectMbleAdvertiserService(MbleAdvertiserService instance) {
            MbleAdvertiserService_MembersInjector.injectMbleAdvertisingManager(instance, this.dclAppComponentImpl.providesMbleAdvertisingManager$magic_ble_core_lib_releaseProvider.get());
            MbleAdvertiserService_MembersInjector.injectMbleCoreLogger(instance, this.dclAppComponentImpl.provideMbleCoreLoggerProvider.get());
            MbleAdvertiserService_MembersInjector.injectMbleCoreToggles(instance, this.dclAppComponentImpl.provideMbleCoreTogglesProvider.get());
            return instance;
        }

        private MbleAdvertisingScheduler injectMbleAdvertisingScheduler(MbleAdvertisingScheduler instance2) {
            MbleAdvertisingScheduler_MembersInjector.injectMbleAdvertisingManager(instance2, this.dclAppComponentImpl.providesMbleAdvertisingManager$magic_ble_core_lib_releaseProvider.get());
            MbleAdvertisingScheduler_MembersInjector.injectMbleCoreLogger(instance2, this.dclAppComponentImpl.provideMbleCoreLoggerProvider.get());
            return instance2;
        }
    }

    private static final class DclAppComponentImpl implements DclAppComponent {
        Provider<BrazeNewRelicAnalytics> brazeNewRelicAnalyticsProvider;
        private final DclAppComponentImpl dclAppComponentImpl = this;
        private final DclRoutingModule dclRoutingModule;
        Provider<DclSettings> dclSettingsProvider;
        Provider<DeepLinkActivityLifecycleCallbacks> deepLinkActivityLifecycleCallbacksProvider;
        Provider<DeepLinkDispatcher> deepLinkDispatcherProvider;
        Provider<DeepLinkManagerImpl> deepLinkManagerImplProvider;
        Provider<FinderRepository> finderRepositoryProvider;
        Provider<GuestData> guestDataProvider;
        Provider<KeyStoreHelper> keyStoreHelperProvider;
        Provider<MbleAdvertisingManagerImpl> mbleAdvertisingManagerImplProvider;
        Provider<MbleAuthInterceptorInstance> mbleAuthInterceptorInstanceProvider;
        Provider<MbleCoreLoggerImpl> mbleCoreLoggerImplProvider;
        Provider<MbleCoreManagerImpl> mbleCoreManagerImplProvider;
        Provider<MbleDataManagerImpl> mbleDataManagerImplProvider;
        Provider<MbleEventPosterImpl> mbleEventPosterImplProvider;
        Provider<MbleTokenManagerImpl> mbleTokenManagerImplProvider;
        Provider<MbleUserInfoInstance> mbleUserInfoInstanceProvider;
        Provider<NewRelicAnalyticsHelper> newRelicAnalyticsHelperProvider;
        Provider<AppMetricsHelper> provideAppMetricsHelperProvider;
        Provider<ParkAppConfiguration> provideApplicationConfigurationProvider;
        Provider<Context> provideApplicationContextProvider;
        Provider<Bus> provideBusProvider;
        Provider<CryptoSecurityUtils> provideCryptoSecurityUtilsProvider;
        Provider<SharedPreferences> provideDclSettingsPreferencesProvider;
        Provider<Decoder> provideDecoderProvider;
        Provider<DeepLinkConfig> provideDeepLinkConfigProvider;
        Provider<DeepLinkManager> provideDeepLinkManagerProvider;
        Provider<DeepLinkNavigationProvider> provideDefaultNavigationProvider;
        Provider<SharedPreferences> provideGtmConfigSharedPreferencesProvider;
        Provider<SharedPreferences> provideGuestDataPreferencesProvider;
        Provider<HttpApiClient> provideHttpApiClientProvider;
        Provider<InvocationCache> provideInvocationCacheProvider;
        Provider<InvocationCallableFactory> provideInvocationCallableFactoryProvider;
        Provider<CoroutineDispatcher> provideIoDispatcherProvider;
        Provider<KeyGenParameterSpec> provideKeyGenParameterSpecProvider;
        Provider<KeyStore> provideKeyStoreProvider;
        Provider<MagicBLEEventLogger> provideMagicBLEEventLoggerProvider;
        Provider<MbleCoreLogger> provideMbleCoreLoggerProvider;
        Provider<MbleCoreToggles> provideMbleCoreTogglesProvider;
        Provider<MbleDataManager> provideMbleDataManagerImplProvider;
        Provider<MbleCoreEnvironment> provideMbleEnvironmentProvider;
        Provider<MbleCoreFeatureConfig> provideMbleFeatureConfigProvider;
        Provider<MbleUserInfo> provideMbleUserInfoProvider;
        Provider<ProxyFactory> provideProxyFactoryProvider;
        Provider<StickyEventBus> provideStickyBusProvider;
        Provider<UrlBuilder> provideUrlBuilderProvider;
        Provider<VmmsApiClient> provideVmmsApiClientProvider;
        Provider<VmmsManager> provideVmmsManagerProvider;
        Provider<MbleAdvertisingManager> providesMbleAdvertisingManager$magic_ble_core_lib_releaseProvider;
        Provider<MbleCoreManager> providesMbleCoreManager$magic_ble_core_lib_releaseProvider;
        Provider<MbleEventPoster> providesMbleEventPosterProvider;
        Provider<MbleTokenManager> providesMbleTokenManager$magic_ble_core_lib_releaseProvider;
        Provider<RemoteGtmKeysRepeatingStore> remoteGtmKeysRepeatingStoreProvider;
        Provider<UrlBuilderImpl> urlBuilderImplProvider;
        Provider<VacationPlanningDeskRepository> vacationPlanningDeskRepositoryProvider;
        Provider<VmmsApiClientImpl> vmmsApiClientImplProvider;
        Provider<VmmsManagerImpl> vmmsManagerImplProvider;

        DclAppComponentImpl(DclRoutingModule dclRoutingModuleParam, DclCommonsModule dclCommonsModuleParam, ApplicationModule applicationModuleParam, MbleCoreModule mbleCoreModuleParam, MagicBleCoreModule magicBleCoreModuleParam, Application applicationParam) {
            this.dclRoutingModule = dclRoutingModuleParam;
            initialize(dclRoutingModuleParam, dclCommonsModuleParam, applicationModuleParam, mbleCoreModuleParam, magicBleCoreModuleParam, applicationParam);
            initialize2(dclRoutingModuleParam, dclCommonsModuleParam, applicationModuleParam, mbleCoreModuleParam, magicBleCoreModuleParam, applicationParam);
            initialize3(dclRoutingModuleParam, dclCommonsModuleParam, applicationModuleParam, mbleCoreModuleParam, magicBleCoreModuleParam, applicationParam);
        }

        private void initialize(final DclRoutingModule dclRoutingModuleParam, final DclCommonsModule dclCommonsModuleParam, final ApplicationModule applicationModuleParam, final MbleCoreModule mbleCoreModuleParam, final MagicBleCoreModule magicBleCoreModuleParam, final Application applicationParam) {
            Provider<Bus> provider = DoubleCheck.provider((Provider) CommonsModule_ProvideBusFactory.create());
            this.provideBusProvider = provider;
            this.provideStickyBusProvider = DoubleCheck.provider((Provider) CommonsModule_ProvideStickyBusFactory.create(provider));
            Provider<InvocationCache> provider2 = SingleCheck.provider(NavigationConfigModule_ProvideInvocationCacheFactory.create());
            this.provideInvocationCacheProvider = provider2;
            Provider<InvocationCallableFactory> provider3 = SingleCheck.provider(NavigationConfigModule_ProvideInvocationCallableFactoryFactory.create(this.provideStickyBusProvider, provider2));
            this.provideInvocationCallableFactoryProvider = provider3;
            this.provideProxyFactoryProvider = SingleCheck.provider(NavigationConfigModule_ProvideProxyFactoryFactory.create(provider3));
            this.provideApplicationContextProvider = ApplicationModule_ProvideApplicationContextFactory.create(applicationModuleParam);
            Provider<CryptoSecurityUtils> provider4 = DoubleCheck.provider((Provider) DclCommonsModule_ProvideCryptoSecurityUtilsFactory.create(dclCommonsModuleParam, CryptoSecurityUtilsImpl_Factory.create()));
            this.provideCryptoSecurityUtilsProvider = provider4;
            this.provideDclSettingsPreferencesProvider = DoubleCheck.provider((Provider) DclCommonsModule_ProvideDclSettingsPreferencesFactory.create(dclCommonsModuleParam, this.provideApplicationContextProvider, provider4));
            Provider<SharedPreferences> provider5 = DoubleCheck.provider((Provider) DclCommonsModule_ProvideGtmConfigSharedPreferencesFactory.create(dclCommonsModuleParam, this.provideApplicationContextProvider, this.provideCryptoSecurityUtilsProvider));
            this.provideGtmConfigSharedPreferencesProvider = provider5;
            RemoteGtmKeysRepeatingStore_Factory remoteGtmKeysRepeatingStore_FactoryCreate = RemoteGtmKeysRepeatingStore_Factory.create(provider5);
            this.remoteGtmKeysRepeatingStoreProvider = remoteGtmKeysRepeatingStore_FactoryCreate;
            Provider<DclSettings> provider6 = DoubleCheck.provider((Provider) DclSettings_Factory.create(this.provideDclSettingsPreferencesProvider, remoteGtmKeysRepeatingStore_FactoryCreate));
            this.dclSettingsProvider = provider6;
            Provider<DeepLinkNavigationProvider> provider7 = DoubleCheck.provider((Provider) DCLDeepLinksModule_ProvideDefaultNavigationProviderFactory.create(this.provideApplicationContextProvider, provider6));
            this.provideDefaultNavigationProvider = provider7;
            this.provideDeepLinkConfigProvider = SingleCheck.provider(DCLDeepLinksModule_ProvideDeepLinkConfigFactory.create(provider7));
            ApplicationModule_ProvideApplicationConfigurationFactory applicationModule_ProvideApplicationConfigurationFactoryCreate = ApplicationModule_ProvideApplicationConfigurationFactory.create(applicationModuleParam);
            this.provideApplicationConfigurationProvider = applicationModule_ProvideApplicationConfigurationFactoryCreate;
            NewRelicAnalyticsHelper_Factory newRelicAnalyticsHelper_FactoryCreate = NewRelicAnalyticsHelper_Factory.create(applicationModule_ProvideApplicationConfigurationFactoryCreate);
            this.newRelicAnalyticsHelperProvider = newRelicAnalyticsHelper_FactoryCreate;
            BrazeNewRelicAnalytics_Factory brazeNewRelicAnalytics_FactoryCreate = BrazeNewRelicAnalytics_Factory.create(newRelicAnalyticsHelper_FactoryCreate);
            this.brazeNewRelicAnalyticsProvider = brazeNewRelicAnalytics_FactoryCreate;
            Provider<DeepLinkManagerImpl> provider8 = DoubleCheck.provider((Provider) DeepLinkManagerImpl_Factory.create(this.provideDeepLinkConfigProvider, brazeNewRelicAnalytics_FactoryCreate));
            this.deepLinkManagerImplProvider = provider8;
            Provider<DeepLinkManager> provider9 = SingleCheck.provider(DCLDeepLinksModule_ProvideDeepLinkManagerFactory.create(this.provideProxyFactoryProvider, provider8));
            this.provideDeepLinkManagerProvider = provider9;
            Provider<DeepLinkDispatcher> provider10 = DoubleCheck.provider((Provider) DeepLinkDispatcher_Factory.create(provider9, this.newRelicAnalyticsHelperProvider));
            this.deepLinkDispatcherProvider = provider10;
            this.deepLinkActivityLifecycleCallbacksProvider = DoubleCheck.provider((Provider) DeepLinkActivityLifecycleCallbacks_Factory.create(provider10));
            this.vacationPlanningDeskRepositoryProvider = DoubleCheck.provider((Provider) VacationPlanningDeskRepository_Factory.create());
            Provider<CoroutineDispatcher> provider11 = DoubleCheck.provider((Provider) DispatchersModule_Companion_ProvideIoDispatcherFactory.create());
            this.provideIoDispatcherProvider = provider11;
            this.finderRepositoryProvider = DoubleCheck.provider((Provider) FinderRepository_Factory.create(provider11));
            this.provideGuestDataPreferencesProvider = DclCommonsModule_ProvideGuestDataPreferencesFactory.create(dclCommonsModuleParam, this.provideApplicationContextProvider);
            this.provideKeyStoreProvider = DclCommonsModule_ProvideKeyStoreFactory.create(dclCommonsModuleParam);
        }

        private void initialize2(final DclRoutingModule dclRoutingModuleParam, final DclCommonsModule dclCommonsModuleParam, final ApplicationModule applicationModuleParam, final MbleCoreModule mbleCoreModuleParam, final MagicBleCoreModule magicBleCoreModuleParam, final Application applicationParam) {
            this.provideKeyGenParameterSpecProvider = DclCommonsModule_ProvideKeyGenParameterSpecFactory.create(dclCommonsModuleParam);
            DclCommonsModule_ProvideAppMetricsHelperFactory dclCommonsModule_ProvideAppMetricsHelperFactoryCreate = DclCommonsModule_ProvideAppMetricsHelperFactory.create(dclCommonsModuleParam, this.newRelicAnalyticsHelperProvider);
            this.provideAppMetricsHelperProvider = dclCommonsModule_ProvideAppMetricsHelperFactoryCreate;
            KeyStoreHelper_Factory keyStoreHelper_FactoryCreate = KeyStoreHelper_Factory.create(this.provideKeyStoreProvider, this.provideKeyGenParameterSpecProvider, dclCommonsModule_ProvideAppMetricsHelperFactoryCreate);
            this.keyStoreHelperProvider = keyStoreHelper_FactoryCreate;
            Provider<GuestData> provider = DoubleCheck.provider((Provider) GuestData_Factory.create(this.provideGuestDataPreferencesProvider, keyStoreHelper_FactoryCreate, this.provideAppMetricsHelperProvider));
            this.guestDataProvider = provider;
            MbleAuthInterceptorInstance_Factory mbleAuthInterceptorInstance_FactoryCreate = MbleAuthInterceptorInstance_Factory.create(provider);
            this.mbleAuthInterceptorInstanceProvider = mbleAuthInterceptorInstance_FactoryCreate;
            this.mbleUserInfoInstanceProvider = MbleUserInfoInstance_Factory.create(mbleAuthInterceptorInstance_FactoryCreate, this.guestDataProvider);
            Provider<MagicBLEEventLogger> provider2 = DoubleCheck.provider((Provider) MagicBleCoreModule_ProvideMagicBLEEventLoggerFactory.create(magicBleCoreModuleParam, this.provideAppMetricsHelperProvider));
            this.provideMagicBLEEventLoggerProvider = provider2;
            this.mbleCoreLoggerImplProvider = DoubleCheck.provider((Provider) MbleCoreLoggerImpl_Factory.create(this.provideAppMetricsHelperProvider, provider2));
            Provider<MbleCoreFeatureConfig> provider3 = DoubleCheck.provider((Provider) MagicBleCoreModule_ProvideMbleFeatureConfigFactory.create(magicBleCoreModuleParam, MbleCoreEnvironmentInstance_Factory.create(), this.mbleUserInfoInstanceProvider, MbleCoreTogglesInstance_Factory.create(), this.mbleCoreLoggerImplProvider));
            this.provideMbleFeatureConfigProvider = provider3;
            Provider<MbleCoreEnvironment> provider4 = DoubleCheck.provider((Provider) MbleCoreModule_ProvideMbleEnvironmentFactory.create(mbleCoreModuleParam, provider3));
            this.provideMbleEnvironmentProvider = provider4;
            UrlBuilderImpl_Factory urlBuilderImpl_FactoryCreate = UrlBuilderImpl_Factory.create(provider4);
            this.urlBuilderImplProvider = urlBuilderImpl_FactoryCreate;
            this.provideUrlBuilderProvider = DoubleCheck.provider((Provider) MbleCoreModule_ProvideUrlBuilderFactory.create(mbleCoreModuleParam, urlBuilderImpl_FactoryCreate));
            Provider<Decoder> provider5 = SingleCheck.provider(NavigationConfigModule_ProvideDecoderFactory.create());
            this.provideDecoderProvider = provider5;
            this.provideHttpApiClientProvider = SingleCheck.provider(NavigationConfigModule_ProvideHttpApiClientFactory.create(provider5));
            Provider<MbleUserInfo> provider6 = DoubleCheck.provider((Provider) MbleCoreModule_ProvideMbleUserInfoFactory.create(mbleCoreModuleParam, this.provideMbleFeatureConfigProvider));
            this.provideMbleUserInfoProvider = provider6;
            VmmsApiClientImpl_Factory vmmsApiClientImpl_FactoryCreate = VmmsApiClientImpl_Factory.create(this.provideUrlBuilderProvider, this.provideHttpApiClientProvider, provider6);
            this.vmmsApiClientImplProvider = vmmsApiClientImpl_FactoryCreate;
            Provider<VmmsApiClient> provider7 = DoubleCheck.provider((Provider) MbleCoreModule_ProvideVmmsApiClientFactory.create(mbleCoreModuleParam, vmmsApiClientImpl_FactoryCreate));
            this.provideVmmsApiClientProvider = provider7;
            VmmsManagerImpl_Factory vmmsManagerImpl_FactoryCreate = VmmsManagerImpl_Factory.create(provider7);
            this.vmmsManagerImplProvider = vmmsManagerImpl_FactoryCreate;
            this.provideVmmsManagerProvider = DoubleCheck.provider((Provider) MbleCoreModule_ProvideVmmsManagerFactory.create(mbleCoreModuleParam, this.provideProxyFactoryProvider, vmmsManagerImpl_FactoryCreate));
            this.provideMbleCoreTogglesProvider = DoubleCheck.provider((Provider) MbleCoreModule_ProvideMbleCoreTogglesFactory.create(mbleCoreModuleParam, this.provideMbleFeatureConfigProvider));
            Provider<MbleCoreLogger> provider8 = DoubleCheck.provider((Provider) MbleCoreModule_ProvideMbleCoreLoggerFactory.create(mbleCoreModuleParam, this.provideMbleFeatureConfigProvider));
            this.provideMbleCoreLoggerProvider = provider8;
            MbleDataManagerImpl_Factory mbleDataManagerImpl_FactoryCreate = MbleDataManagerImpl_Factory.create(this.provideApplicationContextProvider, this.provideMbleCoreTogglesProvider, provider8);
            this.mbleDataManagerImplProvider = mbleDataManagerImpl_FactoryCreate;
            Provider<MbleDataManager> provider9 = DoubleCheck.provider((Provider) MbleCoreModule_ProvideMbleDataManagerImplFactory.create(mbleCoreModuleParam, this.provideProxyFactoryProvider, mbleDataManagerImpl_FactoryCreate));
            this.provideMbleDataManagerImplProvider = provider9;
            MbleTokenManagerImpl_Factory mbleTokenManagerImpl_FactoryCreate = MbleTokenManagerImpl_Factory.create(this.provideApplicationContextProvider, this.provideVmmsManagerProvider, provider9, this.provideMbleCoreLoggerProvider);
            this.mbleTokenManagerImplProvider = mbleTokenManagerImpl_FactoryCreate;
            this.providesMbleTokenManager$magic_ble_core_lib_releaseProvider = DoubleCheck.provider((Provider) MbleCoreModule_ProvidesMbleTokenManager.magic_ble_core_lib_releaseFactory.create(mbleCoreModuleParam, this.provideProxyFactoryProvider, mbleTokenManagerImpl_FactoryCreate));
        }

        private void initialize3(final DclRoutingModule dclRoutingModuleParam, final DclCommonsModule dclCommonsModuleParam, final ApplicationModule applicationModuleParam, final MbleCoreModule mbleCoreModuleParam, final MagicBleCoreModule magicBleCoreModuleParam, final Application applicationParam) {
            MbleEventPosterImpl_Factory mbleEventPosterImpl_FactoryCreate = MbleEventPosterImpl_Factory.create(this.provideStickyBusProvider);
            this.mbleEventPosterImplProvider = mbleEventPosterImpl_FactoryCreate;
            Provider<MbleEventPoster> provider = DoubleCheck.provider((Provider) MbleCoreModule_ProvidesMbleEventPosterFactory.create(mbleCoreModuleParam, mbleEventPosterImpl_FactoryCreate));
            this.providesMbleEventPosterProvider = provider;
            MbleCoreManagerImpl_Factory mbleCoreManagerImpl_FactoryCreate = MbleCoreManagerImpl_Factory.create(this.provideApplicationContextProvider, this.provideStickyBusProvider, this.providesMbleTokenManager$magic_ble_core_lib_releaseProvider, this.provideMbleDataManagerImplProvider, provider, this.provideMbleUserInfoProvider, this.provideMbleCoreLoggerProvider);
            this.mbleCoreManagerImplProvider = mbleCoreManagerImpl_FactoryCreate;
            this.providesMbleCoreManager$magic_ble_core_lib_releaseProvider = DoubleCheck.provider((Provider) MbleCoreModule_ProvidesMbleCoreManager.magic_ble_core_lib_releaseFactory.create(mbleCoreModuleParam, mbleCoreManagerImpl_FactoryCreate));
            Provider<MbleAdvertisingManagerImpl> provider2 = DoubleCheck.provider((Provider) MbleAdvertisingManagerImpl_Factory.create(this.provideApplicationContextProvider, this.provideMbleDataManagerImplProvider, this.providesMbleTokenManager$magic_ble_core_lib_releaseProvider, this.provideMbleUserInfoProvider, this.provideMbleCoreTogglesProvider, this.providesMbleEventPosterProvider, this.provideMbleCoreLoggerProvider));
            this.mbleAdvertisingManagerImplProvider = provider2;
            this.providesMbleAdvertisingManager$magic_ble_core_lib_releaseProvider = DoubleCheck.provider((Provider) MbleCoreModule_ProvidesMbleAdvertisingManager.magic_ble_core_lib_releaseFactory.create(mbleCoreModuleParam, this.provideProxyFactoryProvider, provider2));
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent
        public DeepLinkActivityLifecycleCallbacks getDeepLinkActivityLifecycleCallbacks() {
            return this.deepLinkActivityLifecycleCallbacksProvider.get();
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent
        public Navigator.NavigationListener getNavigationListener() {
            return DclRoutingModule_ProvideNavigationListenerFactory.provideNavigationListener(this.dclRoutingModule);
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent
        public void inject(DeepLinkDispatcherActivity activity) {
            injectDeepLinkDispatcherActivity(activity);
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent
        public VacationPlanningDeskRepository getVacationPlanningDeskRepository() {
            return this.vacationPlanningDeskRepositoryProvider.get();
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent
        public FinderRepository getFinderRepository() {
            return this.finderRepositoryProvider.get();
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent
        public BaseDeepLinkNavigationProvider getDeepLinkNavigationProvider() {
            return new BaseDeepLinkNavigationProvider();
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent
        public DeepLinkConfig getDeepLinkConfig() {
            return this.provideDeepLinkConfigProvider.get();
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent
        public DeepLinkManager getDeepLinkManager() {
            return this.provideDeepLinkManagerProvider.get();
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent
        public MbleCoreManager provideMbleCoreManager() {
            return this.providesMbleCoreManager$magic_ble_core_lib_releaseProvider.get();
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent
        public StickyEventBus provideStickyEventBus() {
            return this.provideStickyBusProvider.get();
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent
        public MagicBLEEventLogger provideMagicBLEEventLogger() {
            return this.provideMagicBLEEventLoggerProvider.get();
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent
        public MbleCoreComponent provideMbleCoreComponent() {
            return new MbleCoreComponentImpl(this.dclAppComponentImpl);
        }

        private DeepLinkDispatcherActivity injectDeepLinkDispatcherActivity(DeepLinkDispatcherActivity instance) {
            DeepLinkDispatcherActivity_MembersInjector.injectDeepLinkDispatcher(instance, this.deepLinkDispatcherProvider.get());
            return instance;
        }
    }
}
