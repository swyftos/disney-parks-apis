package com.go.disney.flutter.di;

import android.content.SharedPreferences;
import androidx.work.ListenableWorker;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import com.go.disney.disneycruise.di.components.DclNavigationComponent;
import com.go.disney.disneycruise.factories.ListenableWorkerFactory;
import com.go.disney.disneycruise.flutter.FlutterEngineFactory;
import com.go.disney.disneycruise.flutter.helpers.FlutterAppMetricsHelper;
import com.go.disney.disneycruise.flutter.helpers.FlutterAppMetricsHelper_Factory;
import com.go.disney.disneycruise.flutter.helpers.FlutterSettingsHelper;
import com.go.disney.disneycruise.flutter.helpers.FlutterSettingsHelper_Factory;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.ApiHeaderProvider_Factory;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
import com.go.disney.flutter.data.sharedpreferences.ContextualDashboardPreferences;
import com.go.disney.flutter.engines.AtHomeExploreEngine;
import com.go.disney.flutter.engines.ContextualDashboardEngine;
import com.go.disney.flutter.engines.FinderSearchEngine;
import com.go.disney.flutter.engines.JourneyDashboardEngine;
import com.go.disney.flutter.engines.OnboardSDUIEngine;
import com.go.disney.flutter.factories.WarmUpWorkerFactory;
import com.go.disney.flutter.managers.ChatManager;
import com.go.disney.flutter.managers.FlutterEngineManager;
import com.go.disney.flutter.utils.FlutterUtils;
import com.go.disney.flutter.view.DclFlutterActivity;
import com.go.disney.flutter.view.DclFlutterActivity_MembersInjector;
import com.go.disney.flutter.view.DclFlutterBaseFragment;
import com.go.disney.flutter.view.DclFlutterBaseFragment_MembersInjector;
import com.go.disney.flutter.view.DclFlutterViewModel;
import com.go.disney.flutter.view.DclFlutterViewModel_Factory;
import com.go.disney.flutter.workers.WarmUpWorker;
import com.go.disney.flutter.workers.WarmUpWorker_Factory_Factory;
import com.google.common.collect.ImmutableMap;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclFlutterComponent {
    private DaggerDclFlutterComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private ChatComponent chatComponent;
        private DclNavigationComponent dclNavigationComponent;
        private FlutterDCLDeepLinksModule flutterDCLDeepLinksModule;
        private FlutterModule flutterModule;

        private Builder() {
        }

        public Builder flutterModule(FlutterModule flutterModule) {
            this.flutterModule = (FlutterModule) Preconditions.checkNotNull(flutterModule);
            return this;
        }

        public Builder flutterDCLDeepLinksModule(FlutterDCLDeepLinksModule flutterDCLDeepLinksModule) {
            this.flutterDCLDeepLinksModule = (FlutterDCLDeepLinksModule) Preconditions.checkNotNull(flutterDCLDeepLinksModule);
            return this;
        }

        public Builder chatComponent(ChatComponent chatComponent) {
            this.chatComponent = (ChatComponent) Preconditions.checkNotNull(chatComponent);
            return this;
        }

        public Builder dclNavigationComponent(DclNavigationComponent dclNavigationComponent) {
            this.dclNavigationComponent = (DclNavigationComponent) Preconditions.checkNotNull(dclNavigationComponent);
            return this;
        }

        public DclFlutterComponent build() {
            Preconditions.checkBuilderRequirement(this.flutterModule, FlutterModule.class);
            Preconditions.checkBuilderRequirement(this.flutterDCLDeepLinksModule, FlutterDCLDeepLinksModule.class);
            Preconditions.checkBuilderRequirement(this.chatComponent, ChatComponent.class);
            Preconditions.checkBuilderRequirement(this.dclNavigationComponent, DclNavigationComponent.class);
            return new DclFlutterComponentImpl(this.flutterModule, this.flutterDCLDeepLinksModule, this.chatComponent, this.dclNavigationComponent);
        }
    }

    private static final class DclFlutterComponentImpl implements DclFlutterComponent {
        Provider<ApiHeaderProvider> apiHeaderProvider;
        private final ChatComponent chatComponent;
        private final DclFlutterComponentImpl dclFlutterComponentImpl = this;
        Provider<DclFlutterViewModel> dclFlutterViewModelProvider;
        private final DclNavigationComponent dclNavigationComponent;
        Provider<WarmUpWorker.Factory> factoryProvider;
        Provider<FlutterAppMetricsHelper> flutterAppMetricsHelperProvider;
        private final FlutterModule flutterModule;
        Provider<FlutterSettingsHelper> flutterSettingsHelperProvider;
        Provider<AdobeAnalyticsHelper> provideAdobeAnalyticsHelperProvider;
        Provider<SharedPreferences> provideApiHeaderSharedPreferencesProvider;
        Provider<AppMetricsHelper> provideAppMetricsHelperProvider;
        Provider<CryptoSecurityUtils> provideCryptoSecurityUtilsProvider;
        Provider<DeepLinkManager> provideDeepLinkManagerProvider;
        Provider<FlutterUtils> provideFlutterUtilsProvider;
        Provider<GtmConfig> provideGtmConfigProvider;
        Provider<GuestData> provideGuestDataProvider;
        Provider<CoroutineDispatcher> provideIODispatcherProvider;
        Provider<ParkAppConfiguration> provideParkAppConfigurationProvider;
        Provider<RemoteConfig> provideRemoteConfigProvider;
        Provider<VoyageShipData> provideVoyageShipDataProvider;
        Provider<FlutterEngineManager> providesFlutterEngineManagerProvider;

        DclFlutterComponentImpl(FlutterModule flutterModuleParam, FlutterDCLDeepLinksModule flutterDCLDeepLinksModuleParam, ChatComponent chatComponentParam, DclNavigationComponent dclNavigationComponentParam) {
            this.flutterModule = flutterModuleParam;
            this.chatComponent = chatComponentParam;
            this.dclNavigationComponent = dclNavigationComponentParam;
            initialize(flutterModuleParam, flutterDCLDeepLinksModuleParam, chatComponentParam, dclNavigationComponentParam);
        }

        DclViewModelFactory<DclFlutterViewModel> dclViewModelFactoryOfDclFlutterViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy(this.dclFlutterViewModelProvider));
        }

        RefreshSchedulerLiveData refreshSchedulerLiveData() {
            return new RefreshSchedulerLiveData(FlutterModule_ProvideMainHandlerFactory.provideMainHandler(this.flutterModule));
        }

        ChatManager chatManager() {
            return FlutterModule_ProvideChatManagerFactory.provideChatManager(this.flutterModule, (ChatMessageRepository) Preconditions.checkNotNullFromComponent(this.chatComponent.provideChatMessageRepository()), (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData()), refreshSchedulerLiveData());
        }

        ApiHeaderProvider apiHeaderProvider() {
            return new ApiHeaderProvider((SharedPreferences) Preconditions.checkNotNullFromComponent(this.chatComponent.provideApiHeaderSharedPreferences()));
        }

        FlutterUtils flutterUtils() {
            return FlutterModule_ProvideFlutterUtilsFactory.provideFlutterUtils(this.flutterModule, (RemoteConfig) Preconditions.checkNotNullFromComponent(this.chatComponent.provideRemoteConfig()), (GtmConfig) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGtmConfig()), (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData()), (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageShipData()), (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.chatComponent.provideParkAppConfiguration()), apiHeaderProvider(), (CryptoSecurityUtils) Preconditions.checkNotNullFromComponent(this.chatComponent.provideCryptoSecurityUtils()));
        }

        FlutterJsonMapper flutterJsonMapper() {
            FlutterModule flutterModule = this.flutterModule;
            return FlutterModule_ProvideFlutterJsonMapperFactory.provideFlutterJsonMapper(flutterModule, FlutterModule_ProvideGsonFactory.provideGson(flutterModule), flutterUtils());
        }

        ContextualDashboardEngine contextualDashboardEngine() {
            FlutterModule flutterModule = this.flutterModule;
            return FlutterModule_ProvideContextualDashboardEngineFactory.provideContextualDashboardEngine(flutterModule, FlutterModule_ProvidesFlutterEngineManagerFactory.providesFlutterEngineManager(flutterModule), chatManager(), FlutterModule_ProvideDclDatabaseManagerFactory.provideDclDatabaseManager(this.flutterModule), flutterJsonMapper(), flutterUtils(), providesContextualDashboardPreference(), (VoyageStateManager) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageStateManager()), (RemoteConfig) Preconditions.checkNotNullFromComponent(this.chatComponent.provideRemoteConfig()));
        }

        FlutterEngineFactory flutterEngineFactory() {
            return FlutterModule_ProvidesFlutterEngineFactoryFactory.providesFlutterEngineFactory(this.flutterModule, provideAtHomeExploreEngine(), FlutterModule_ProvidesSecretSettingsEngineFactory.providesSecretSettingsEngine(this.flutterModule), providesDclFlutterEngine(), contextualDashboardEngine(), providesFinderSearchEngine(), provideOnboardSduiEngine());
        }

        Map<Class<? extends ListenableWorker>, javax.inject.Provider<ListenableWorkerFactory>> mapOfClassOfAndProviderOfListenableWorkerFactory() {
            return ImmutableMap.of(WarmUpWorker.class, this.factoryProvider);
        }

        private void initialize(final FlutterModule flutterModuleParam, final FlutterDCLDeepLinksModule flutterDCLDeepLinksModuleParam, final ChatComponent chatComponentParam, final DclNavigationComponent dclNavigationComponentParam) {
            this.provideAppMetricsHelperProvider = new ProvideAppMetricsHelperProvider(chatComponentParam);
            this.provideAdobeAnalyticsHelperProvider = new ProvideAdobeAnalyticsHelperProvider(chatComponentParam);
            this.provideRemoteConfigProvider = new ProvideRemoteConfigProvider(chatComponentParam);
            this.provideGtmConfigProvider = new ProvideGtmConfigProvider(chatComponentParam);
            this.provideGuestDataProvider = new ProvideGuestDataProvider(chatComponentParam);
            this.provideVoyageShipDataProvider = new ProvideVoyageShipDataProvider(chatComponentParam);
            this.provideParkAppConfigurationProvider = new ProvideParkAppConfigurationProvider(chatComponentParam);
            ProvideApiHeaderSharedPreferencesProvider provideApiHeaderSharedPreferencesProvider = new ProvideApiHeaderSharedPreferencesProvider(chatComponentParam);
            this.provideApiHeaderSharedPreferencesProvider = provideApiHeaderSharedPreferencesProvider;
            this.apiHeaderProvider = ApiHeaderProvider_Factory.create(provideApiHeaderSharedPreferencesProvider);
            ProvideCryptoSecurityUtilsProvider provideCryptoSecurityUtilsProvider = new ProvideCryptoSecurityUtilsProvider(chatComponentParam);
            this.provideCryptoSecurityUtilsProvider = provideCryptoSecurityUtilsProvider;
            FlutterModule_ProvideFlutterUtilsFactory flutterModule_ProvideFlutterUtilsFactoryCreate = FlutterModule_ProvideFlutterUtilsFactory.create(flutterModuleParam, this.provideRemoteConfigProvider, this.provideGtmConfigProvider, this.provideGuestDataProvider, this.provideVoyageShipDataProvider, this.provideParkAppConfigurationProvider, this.apiHeaderProvider, provideCryptoSecurityUtilsProvider);
            this.provideFlutterUtilsProvider = flutterModule_ProvideFlutterUtilsFactoryCreate;
            FlutterAppMetricsHelper_Factory flutterAppMetricsHelper_FactoryCreate = FlutterAppMetricsHelper_Factory.create(this.provideAppMetricsHelperProvider, this.provideAdobeAnalyticsHelperProvider, flutterModule_ProvideFlutterUtilsFactoryCreate);
            this.flutterAppMetricsHelperProvider = flutterAppMetricsHelper_FactoryCreate;
            this.flutterSettingsHelperProvider = FlutterSettingsHelper_Factory.create(flutterAppMetricsHelper_FactoryCreate);
            this.provideDeepLinkManagerProvider = FlutterDCLDeepLinksModule_ProvideDeepLinkManagerFactory.create(flutterDCLDeepLinksModuleParam);
            FlutterModule_ProvideIODispatcherFactory flutterModule_ProvideIODispatcherFactoryCreate = FlutterModule_ProvideIODispatcherFactory.create(flutterModuleParam);
            this.provideIODispatcherProvider = flutterModule_ProvideIODispatcherFactoryCreate;
            this.dclFlutterViewModelProvider = DclFlutterViewModel_Factory.create(this.flutterAppMetricsHelperProvider, this.flutterSettingsHelperProvider, this.provideDeepLinkManagerProvider, this.provideGuestDataProvider, flutterModule_ProvideIODispatcherFactoryCreate);
            FlutterModule_ProvidesFlutterEngineManagerFactory flutterModule_ProvidesFlutterEngineManagerFactoryCreate = FlutterModule_ProvidesFlutterEngineManagerFactory.create(flutterModuleParam);
            this.providesFlutterEngineManagerProvider = flutterModule_ProvidesFlutterEngineManagerFactoryCreate;
            this.factoryProvider = WarmUpWorker_Factory_Factory.create(flutterModule_ProvidesFlutterEngineManagerFactoryCreate);
        }

        @Override // com.go.disney.flutter.di.DclFlutterComponent
        public void inject(DclFlutterActivity dclFlutterActivity) {
            injectDclFlutterActivity(dclFlutterActivity);
        }

        @Override // com.go.disney.flutter.di.DclFlutterComponent
        public void inject(DclFlutterBaseFragment dclFlutterFragment) {
            injectDclFlutterBaseFragment(dclFlutterFragment);
        }

        public JourneyDashboardEngine providesDclFlutterEngine() {
            FlutterModule flutterModule = this.flutterModule;
            return FlutterModule_ProvidesDclFlutterEngineFactory.providesDclFlutterEngine(flutterModule, FlutterModule_ProvidesFlutterEngineManagerFactory.providesFlutterEngineManager(flutterModule), flutterUtils(), flutterJsonMapper());
        }

        public AtHomeExploreEngine provideAtHomeExploreEngine() {
            return FlutterModule_ProvidesAtHomeExploreEngineFactory.providesAtHomeExploreEngine(this.flutterModule, flutterUtils(), flutterJsonMapper());
        }

        public FinderSearchEngine providesFinderSearchEngine() {
            FlutterModule flutterModule = this.flutterModule;
            return FlutterModule_ProvideFinderSearchEngineFactory.provideFinderSearchEngine(flutterModule, FlutterModule_ProvidesFlutterEngineManagerFactory.providesFlutterEngineManager(flutterModule), (VoyageStateManager) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageStateManager()), flutterUtils(), flutterJsonMapper());
        }

        public OnboardSDUIEngine provideOnboardSduiEngine() {
            FlutterModule flutterModule = this.flutterModule;
            return FlutterModule_ProvidesDclFlutterOnboardSDUIEngineFactory.providesDclFlutterOnboardSDUIEngine(flutterModule, FlutterModule_ProvidesFlutterEngineManagerFactory.providesFlutterEngineManager(flutterModule), flutterUtils(), flutterJsonMapper(), (VoyageStateManager) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageStateManager()));
        }

        @Override // com.go.disney.flutter.di.DclFlutterComponent
        public WarmUpWorkerFactory providesWarmUpWorkerFactory() {
            return new WarmUpWorkerFactory(mapOfClassOfAndProviderOfListenableWorkerFactory());
        }

        @Override // com.go.disney.flutter.di.DclFlutterComponent
        public ContextualDashboardPreferences providesContextualDashboardPreference() {
            return new ContextualDashboardPreferences(FlutterModule_ProvideContextualDashboardPreferencesFactory.provideContextualDashboardPreferences(this.flutterModule));
        }

        private DclFlutterActivity injectDclFlutterActivity(DclFlutterActivity instance) {
            DclFlutterActivity_MembersInjector.injectControlPanelViewModelFactory(instance, dclViewModelFactoryOfDclFlutterViewModel());
            DclFlutterActivity_MembersInjector.injectFlutterEngineFactory(instance, flutterEngineFactory());
            return instance;
        }

        private DclFlutterBaseFragment injectDclFlutterBaseFragment(DclFlutterBaseFragment instance2) {
            DclFragment_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance2, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclNavigationComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance2, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAppMetricsHelper()));
            DclFlutterBaseFragment_MembersInjector.injectFlutterEngineFactory(instance2, flutterEngineFactory());
            DclFlutterBaseFragment_MembersInjector.injectViewModelFactory(instance2, dclViewModelFactoryOfDclFlutterViewModel());
            return instance2;
        }

        private static final class ProvideAppMetricsHelperProvider implements Provider<AppMetricsHelper> {
            private final ChatComponent chatComponent;

            ProvideAppMetricsHelperProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AppMetricsHelper m1843get() {
                return (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAppMetricsHelper());
            }
        }

        private static final class ProvideAdobeAnalyticsHelperProvider implements Provider<AdobeAnalyticsHelper> {
            private final ChatComponent chatComponent;

            ProvideAdobeAnalyticsHelperProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AdobeAnalyticsHelper m1841get() {
                return (AdobeAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAdobeAnalyticsHelper());
            }
        }

        private static final class ProvideRemoteConfigProvider implements Provider<RemoteConfig> {
            private final ChatComponent chatComponent;

            ProvideRemoteConfigProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RemoteConfig m1848get() {
                return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.chatComponent.provideRemoteConfig());
            }
        }

        private static final class ProvideGtmConfigProvider implements Provider<GtmConfig> {
            private final ChatComponent chatComponent;

            ProvideGtmConfigProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GtmConfig m1845get() {
                return (GtmConfig) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGtmConfig());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final ChatComponent chatComponent;

            ProvideGuestDataProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GuestData m1846get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData());
            }
        }

        private static final class ProvideVoyageShipDataProvider implements Provider<VoyageShipData> {
            private final ChatComponent chatComponent;

            ProvideVoyageShipDataProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public VoyageShipData m1849get() {
                return (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageShipData());
            }
        }

        private static final class ProvideParkAppConfigurationProvider implements Provider<ParkAppConfiguration> {
            private final ChatComponent chatComponent;

            ProvideParkAppConfigurationProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ParkAppConfiguration m1847get() {
                return (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.chatComponent.provideParkAppConfiguration());
            }
        }

        private static final class ProvideApiHeaderSharedPreferencesProvider implements Provider<SharedPreferences> {
            private final ChatComponent chatComponent;

            ProvideApiHeaderSharedPreferencesProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public SharedPreferences m1842get() {
                return (SharedPreferences) Preconditions.checkNotNullFromComponent(this.chatComponent.provideApiHeaderSharedPreferences());
            }
        }

        private static final class ProvideCryptoSecurityUtilsProvider implements Provider<CryptoSecurityUtils> {
            private final ChatComponent chatComponent;

            ProvideCryptoSecurityUtilsProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public CryptoSecurityUtils m1844get() {
                return (CryptoSecurityUtils) Preconditions.checkNotNullFromComponent(this.chatComponent.provideCryptoSecurityUtils());
            }
        }
    }
}
