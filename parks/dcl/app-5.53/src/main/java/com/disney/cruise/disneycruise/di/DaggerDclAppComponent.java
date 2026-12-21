package com.disney.cruise.disneycruise.di;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import androidx.lifecycle.ViewModel;
import androidx.work.WorkManager;
import com.disney.cruise.disneycruise.deeplink.DeepLinkActivityLifecycleCallbacks;
import com.disney.cruise.disneycruise.deeplink.DeepLinkActivityLifecycleCallbacks_Factory;
import com.disney.cruise.disneycruise.deeplink.DeepLinkDispatcherActivity;
import com.disney.cruise.disneycruise.deeplink.DeepLinkDispatcherActivity_MembersInjector;
import com.disney.cruise.disneycruise.di.photopass.DclPhotoPassDownloadsModule;
import com.disney.cruise.disneycruise.di.photopass.DclPhotoPassDownloadsModule_ProvidesCastAwayIdProviderFactory;
import com.disney.cruise.disneycruise.di.photopass.DclPhotoPassDownloadsModule_ProvidesDpiMediaDownloadConfigProviderFactory;
import com.disney.cruise.disneycruise.di.photopass.DclPhotoPassDownloadsModule_ProvidesLoggerFactory;
import com.disney.cruise.disneycruise.di.photopass.DclPhotoPassDownloadsModule_ProvidesNavigatorFactory;
import com.disney.cruise.disneycruise.di.photopass.DclPhotoPassDownloadsModule_ProvidesTokenProviderFactory;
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
import com.disney.wdpro.photopassdownloads.config.DpiMediaDownloadEnvironment;
import com.disney.wdpro.photopassdownloads.data.MediaRepository;
import com.disney.wdpro.photopassdownloads.data.MediaRepository_Factory;
import com.disney.wdpro.photopassdownloads.data.datasource.DownloadStatusDataSource;
import com.disney.wdpro.photopassdownloads.data.datasource.DownloadStatusDataSource_Factory;
import com.disney.wdpro.photopassdownloads.data.db.DownloadDao;
import com.disney.wdpro.photopassdownloads.data.db.DownloadDatabase;
import com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository;
import com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository_Factory;
import com.disney.wdpro.photopassdownloads.di.PhotoPassComponent;
import com.disney.wdpro.photopassdownloads.di.PhotoPassModule;
import com.disney.wdpro.photopassdownloads.di.PhotoPassModule_ProvidesCoroutineDispatcherFactory;
import com.disney.wdpro.photopassdownloads.di.PhotoPassModule_ProvidesDownloadDaoFactory;
import com.disney.wdpro.photopassdownloads.di.PhotoPassModule_ProvidesDownloadDatabaseFactory;
import com.disney.wdpro.photopassdownloads.di.PhotoPassModule_ProvidesDpiMediaServiceClientFactory;
import com.disney.wdpro.photopassdownloads.di.PhotoPassModule_ProvidesMediaDownloadClientFactory;
import com.disney.wdpro.photopassdownloads.di.PhotoPassModule_ProvidesNotificationManagerFactory;
import com.disney.wdpro.photopassdownloads.di.PhotoPassModule_ProvidesOkHttpClientFactory;
import com.disney.wdpro.photopassdownloads.di.PhotoPassWorkerFactory;
import com.disney.wdpro.photopassdownloads.di.PhotoPassWorkerFactory_Factory;
import com.disney.wdpro.photopassdownloads.di.ServiceModule_Companion_ProvidesMediaListSourceFactory;
import com.disney.wdpro.photopassdownloads.domain.usecase.ObserveDownloadsScreenStateUseCase;
import com.disney.wdpro.photopassdownloads.domain.usecase.ObserveDownloadsScreenStateUseCase_Factory;
import com.disney.wdpro.photopassdownloads.interfaces.CastAwayIdProvider;
import com.disney.wdpro.photopassdownloads.interfaces.MediaListSource;
import com.disney.wdpro.photopassdownloads.interfaces.NavigationProvider;
import com.disney.wdpro.photopassdownloads.network.AuthInterceptor;
import com.disney.wdpro.photopassdownloads.network.AuthInterceptor_Factory;
import com.disney.wdpro.photopassdownloads.network.DpiMediaService;
import com.disney.wdpro.photopassdownloads.network.TokenProvider;
import com.disney.wdpro.photopassdownloads.notifications.NotificationManager;
import com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment;
import com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment_MembersInjector;
import com.disney.wdpro.photopassdownloads.utils.Logger;
import com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel;
import com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel_Factory;
import com.disney.wdpro.photopassdownloads.viewmodels.DpiViewModelFactory;
import com.disney.wdpro.photopassdownloads.workers.DownloadScheduler;
import com.disney.wdpro.photopassdownloads.workers.DownloadScheduler_Factory;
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
import com.go.disney.disneycruise.di.ApplicationModule_ProvideApplicationFactory;
import com.go.disney.disneycruise.di.DclCommonsModule;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideAppMetricsHelperFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideCryptoSecurityUtilsFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideDclSettingsPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideGtmConfigSharedPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideGuestDataPreferencesFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideKeyGenParameterSpecFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideKeyStoreFactory;
import com.go.disney.disneycruise.di.DclCommonsModule_ProvideWorkManagerFactory;
import com.go.disney.disneycruise.settings.DclSettings;
import com.go.disney.disneycruise.settings.DclSettings_Factory;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore_Factory;
import com.go.disney.disneycruise.util.KeyStoreHelper;
import com.go.disney.disneycruise.util.KeyStoreHelper_Factory;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtilsImpl_Factory;
import com.google.common.collect.ImmutableMap;
import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import java.security.KeyStore;
import java.util.Map;
import java.util.Optional;
import kotlinx.coroutines.CoroutineDispatcher;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DaggerDclAppComponent {
    private static final Provider ABSENT_JDK_OPTIONAL_PROVIDER = InstanceFactory.create(Optional.empty());

    private DaggerDclAppComponent() {
    }

    public static DclAppComponent.Builder builder() {
        return new Builder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> Provider<Optional<T>> absentJdkOptionalProvider() {
        return ABSENT_JDK_OPTIONAL_PROVIDER;
    }

    private static final class Builder implements DclAppComponent.Builder {
        private ApplicationModule applicationModule;
        private DclPhotoPassDownloadsModule dclPhotoPassDownloadsModule;
        private DclRoutingModule dclRoutingModule;

        private Builder() {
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
        public Builder photopassDclModule(DclPhotoPassDownloadsModule module) {
            this.dclPhotoPassDownloadsModule = (DclPhotoPassDownloadsModule) Preconditions.checkNotNull(module);
            return this;
        }

        @Override // com.disney.cruise.disneycruise.di.DclAppComponent.Builder
        public DclAppComponent build() {
            Preconditions.checkBuilderRequirement(this.dclRoutingModule, DclRoutingModule.class);
            Preconditions.checkBuilderRequirement(this.applicationModule, ApplicationModule.class);
            Preconditions.checkBuilderRequirement(this.dclPhotoPassDownloadsModule, DclPhotoPassDownloadsModule.class);
            return new DclAppComponentImpl(this.dclRoutingModule, new DclCommonsModule(), this.applicationModule, new MbleCoreModule(), new MagicBleCoreModule(), new PhotoPassModule(), this.dclPhotoPassDownloadsModule);
        }
    }

    private static final class PhotoPassComponentBuilder implements PhotoPassComponent.Builder {
        private final DclAppComponentImpl dclAppComponentImpl;

        private PhotoPassComponentBuilder(DclAppComponentImpl dclAppComponentImpl) {
            this.dclAppComponentImpl = dclAppComponentImpl;
        }

        public PhotoPassComponent build() {
            return new PhotoPassComponentImpl(this.dclAppComponentImpl);
        }
    }

    private static final class PhotoPassComponentImpl implements PhotoPassComponent {
        private final DclAppComponentImpl dclAppComponentImpl;
        Provider<DpiMediaDownloadViewModel> dpiMediaDownloadViewModelProvider;
        Provider<ObserveDownloadsScreenStateUseCase> observeDownloadsScreenStateUseCaseProvider;
        private final PhotoPassComponentImpl photoPassComponentImpl = this;

        PhotoPassComponentImpl(DclAppComponentImpl dclAppComponentImpl) {
            this.dclAppComponentImpl = dclAppComponentImpl;
            initialize();
        }

        Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>> mapOfClassOfAndProviderOfViewModel() {
            return ImmutableMap.of(DpiMediaDownloadViewModel.class, this.dpiMediaDownloadViewModelProvider);
        }

        private void initialize() {
            ObserveDownloadsScreenStateUseCase_Factory observeDownloadsScreenStateUseCase_FactoryCreate = ObserveDownloadsScreenStateUseCase_Factory.create(this.dclAppComponentImpl.downloadRepositoryProvider);
            this.observeDownloadsScreenStateUseCaseProvider = observeDownloadsScreenStateUseCase_FactoryCreate;
            DclAppComponentImpl dclAppComponentImpl = this.dclAppComponentImpl;
            this.dpiMediaDownloadViewModelProvider = DpiMediaDownloadViewModel_Factory.create(observeDownloadsScreenStateUseCase_FactoryCreate, dclAppComponentImpl.downloadRepositoryProvider, dclAppComponentImpl.providesMediaListSourceProvider, dclAppComponentImpl.providesNotificationManagerProvider, dclAppComponentImpl.downloadSchedulerProvider, dclAppComponentImpl.providesLoggerProvider, dclAppComponentImpl.providesCoroutineDispatcherProvider);
        }

        public PhotoPassWorkerFactory workerFactory() {
            return this.dclAppComponentImpl.photoPassWorkerFactoryProvider.get();
        }

        public DpiViewModelFactory viewModelFactory() {
            return new DpiViewModelFactory(mapOfClassOfAndProviderOfViewModel());
        }

        public void inject(DclDownloadsFragment fragment) {
            injectDclDownloadsFragment(fragment);
        }

        private DclDownloadsFragment injectDclDownloadsFragment(DclDownloadsFragment instance) {
            DclDownloadsFragment_MembersInjector.injectViewModelFactory(instance, viewModelFactory());
            DclDownloadsFragment_MembersInjector.injectNavigationProvider(instance, this.dclAppComponentImpl.providesNavigatorProvider.get());
            return instance;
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
        Provider<AuthInterceptor> authInterceptorProvider;
        Provider<BrazeNewRelicAnalytics> brazeNewRelicAnalyticsProvider;
        private final DclAppComponentImpl dclAppComponentImpl = this;
        private final DclRoutingModule dclRoutingModule;
        Provider<DclSettings> dclSettingsProvider;
        Provider<DeepLinkActivityLifecycleCallbacks> deepLinkActivityLifecycleCallbacksProvider;
        Provider<DeepLinkDispatcher> deepLinkDispatcherProvider;
        Provider<DeepLinkManagerImpl> deepLinkManagerImplProvider;
        Provider<DownloadRepository> downloadRepositoryProvider;
        Provider<DownloadScheduler> downloadSchedulerProvider;
        Provider<DownloadStatusDataSource> downloadStatusDataSourceProvider;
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
        Provider<Optional<MediaListSource>> mediaListDataSourceOptionalOfMediaListSourceProvider;
        Provider<MediaRepository> mediaRepositoryProvider;
        Provider<NewRelicAnalyticsHelper> newRelicAnalyticsHelperProvider;
        Provider<PhotoPassWorkerFactory> photoPassWorkerFactoryProvider;
        Provider<AppMetricsHelper> provideAppMetricsHelperProvider;
        Provider<ParkAppConfiguration> provideApplicationConfigurationProvider;
        Provider<Context> provideApplicationContextProvider;
        Provider<Application> provideApplicationProvider;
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
        Provider<WorkManager> provideWorkManagerProvider;
        Provider<CastAwayIdProvider> providesCastAwayIdProvider;
        Provider<CoroutineDispatcher> providesCoroutineDispatcherProvider;
        Provider<DownloadDao> providesDownloadDaoProvider;
        Provider<DownloadDatabase> providesDownloadDatabaseProvider;
        Provider<DpiMediaDownloadEnvironment> providesDpiMediaDownloadConfigProvider;
        Provider<DpiMediaService> providesDpiMediaServiceClientProvider;
        Provider<Logger> providesLoggerProvider;
        Provider<MbleAdvertisingManager> providesMbleAdvertisingManager$magic_ble_core_lib_releaseProvider;
        Provider<MbleCoreManager> providesMbleCoreManager$magic_ble_core_lib_releaseProvider;
        Provider<MbleEventPoster> providesMbleEventPosterProvider;
        Provider<MbleTokenManager> providesMbleTokenManager$magic_ble_core_lib_releaseProvider;
        Provider<OkHttpClient> providesMediaDownloadClientProvider;
        Provider<MediaListSource> providesMediaListSourceProvider;
        Provider<NavigationProvider> providesNavigatorProvider;
        Provider<NotificationManager> providesNotificationManagerProvider;
        Provider<OkHttpClient> providesOkHttpClientProvider;
        Provider<TokenProvider> providesTokenProvider;
        Provider<RemoteGtmKeysRepeatingStore> remoteGtmKeysRepeatingStoreProvider;
        Provider<UrlBuilderImpl> urlBuilderImplProvider;
        Provider<VacationPlanningDeskRepository> vacationPlanningDeskRepositoryProvider;
        Provider<VmmsApiClientImpl> vmmsApiClientImplProvider;
        Provider<VmmsManagerImpl> vmmsManagerImplProvider;

        DclAppComponentImpl(DclRoutingModule dclRoutingModuleParam, DclCommonsModule dclCommonsModuleParam, ApplicationModule applicationModuleParam, MbleCoreModule mbleCoreModuleParam, MagicBleCoreModule magicBleCoreModuleParam, PhotoPassModule photoPassModuleParam, DclPhotoPassDownloadsModule dclPhotoPassDownloadsModuleParam) {
            this.dclRoutingModule = dclRoutingModuleParam;
            initialize(dclRoutingModuleParam, dclCommonsModuleParam, applicationModuleParam, mbleCoreModuleParam, magicBleCoreModuleParam, photoPassModuleParam, dclPhotoPassDownloadsModuleParam);
            initialize2(dclRoutingModuleParam, dclCommonsModuleParam, applicationModuleParam, mbleCoreModuleParam, magicBleCoreModuleParam, photoPassModuleParam, dclPhotoPassDownloadsModuleParam);
            initialize3(dclRoutingModuleParam, dclCommonsModuleParam, applicationModuleParam, mbleCoreModuleParam, magicBleCoreModuleParam, photoPassModuleParam, dclPhotoPassDownloadsModuleParam);
            initialize4(dclRoutingModuleParam, dclCommonsModuleParam, applicationModuleParam, mbleCoreModuleParam, magicBleCoreModuleParam, photoPassModuleParam, dclPhotoPassDownloadsModuleParam);
        }

        private void initialize(final DclRoutingModule dclRoutingModuleParam, final DclCommonsModule dclCommonsModuleParam, final ApplicationModule applicationModuleParam, final MbleCoreModule mbleCoreModuleParam, final MagicBleCoreModule magicBleCoreModuleParam, final PhotoPassModule photoPassModuleParam, final DclPhotoPassDownloadsModule dclPhotoPassDownloadsModuleParam) {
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

        private void initialize2(final DclRoutingModule dclRoutingModuleParam, final DclCommonsModule dclCommonsModuleParam, final ApplicationModule applicationModuleParam, final MbleCoreModule mbleCoreModuleParam, final MagicBleCoreModule magicBleCoreModuleParam, final PhotoPassModule photoPassModuleParam, final DclPhotoPassDownloadsModule dclPhotoPassDownloadsModuleParam) {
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

        private void initialize3(final DclRoutingModule dclRoutingModuleParam, final DclCommonsModule dclCommonsModuleParam, final ApplicationModule applicationModuleParam, final MbleCoreModule mbleCoreModuleParam, final MagicBleCoreModule magicBleCoreModuleParam, final PhotoPassModule photoPassModuleParam, final DclPhotoPassDownloadsModule dclPhotoPassDownloadsModuleParam) {
            MbleEventPosterImpl_Factory mbleEventPosterImpl_FactoryCreate = MbleEventPosterImpl_Factory.create(this.provideStickyBusProvider);
            this.mbleEventPosterImplProvider = mbleEventPosterImpl_FactoryCreate;
            Provider<MbleEventPoster> provider = DoubleCheck.provider((Provider) MbleCoreModule_ProvidesMbleEventPosterFactory.create(mbleCoreModuleParam, mbleEventPosterImpl_FactoryCreate));
            this.providesMbleEventPosterProvider = provider;
            MbleCoreManagerImpl_Factory mbleCoreManagerImpl_FactoryCreate = MbleCoreManagerImpl_Factory.create(this.provideApplicationContextProvider, this.provideStickyBusProvider, this.providesMbleTokenManager$magic_ble_core_lib_releaseProvider, this.provideMbleDataManagerImplProvider, provider, this.provideMbleUserInfoProvider, this.provideMbleCoreLoggerProvider);
            this.mbleCoreManagerImplProvider = mbleCoreManagerImpl_FactoryCreate;
            this.providesMbleCoreManager$magic_ble_core_lib_releaseProvider = DoubleCheck.provider((Provider) MbleCoreModule_ProvidesMbleCoreManager.magic_ble_core_lib_releaseFactory.create(mbleCoreModuleParam, mbleCoreManagerImpl_FactoryCreate));
            Provider<DownloadDatabase> provider2 = DoubleCheck.provider((Provider) PhotoPassModule_ProvidesDownloadDatabaseFactory.create(photoPassModuleParam, this.provideApplicationContextProvider));
            this.providesDownloadDatabaseProvider = provider2;
            this.providesDownloadDaoProvider = DoubleCheck.provider((Provider) PhotoPassModule_ProvidesDownloadDaoFactory.create(photoPassModuleParam, provider2));
            Provider<TokenProvider> provider3 = DoubleCheck.provider((Provider) DclPhotoPassDownloadsModule_ProvidesTokenProviderFactory.create(dclPhotoPassDownloadsModuleParam, this.guestDataProvider));
            this.providesTokenProvider = provider3;
            AuthInterceptor_Factory authInterceptor_FactoryCreate = AuthInterceptor_Factory.create(provider3);
            this.authInterceptorProvider = authInterceptor_FactoryCreate;
            Provider<OkHttpClient> provider4 = DoubleCheck.provider((Provider) PhotoPassModule_ProvidesOkHttpClientFactory.create(photoPassModuleParam, authInterceptor_FactoryCreate));
            this.providesOkHttpClientProvider = provider4;
            this.providesMediaDownloadClientProvider = DoubleCheck.provider((Provider) PhotoPassModule_ProvidesMediaDownloadClientFactory.create(photoPassModuleParam, provider4));
            Provider<Logger> provider5 = DoubleCheck.provider((Provider) DclPhotoPassDownloadsModule_ProvidesLoggerFactory.create(dclPhotoPassDownloadsModuleParam, this.provideApplicationContextProvider));
            this.providesLoggerProvider = provider5;
            this.mediaRepositoryProvider = DoubleCheck.provider((Provider) MediaRepository_Factory.create(this.provideApplicationContextProvider, this.providesMediaDownloadClientProvider, provider5));
            Provider<DownloadStatusDataSource> provider6 = DoubleCheck.provider((Provider) DownloadStatusDataSource_Factory.create());
            this.downloadStatusDataSourceProvider = provider6;
            this.downloadRepositoryProvider = DoubleCheck.provider((Provider) DownloadRepository_Factory.create(this.providesDownloadDaoProvider, this.mediaRepositoryProvider, provider6));
            Provider<NavigationProvider> provider7 = DoubleCheck.provider((Provider) DclPhotoPassDownloadsModule_ProvidesNavigatorFactory.create(dclPhotoPassDownloadsModuleParam));
            this.providesNavigatorProvider = provider7;
            this.providesNotificationManagerProvider = DoubleCheck.provider((Provider) PhotoPassModule_ProvidesNotificationManagerFactory.create(photoPassModuleParam, this.provideApplicationContextProvider, provider7));
            Provider<DpiMediaDownloadEnvironment> provider8 = DoubleCheck.provider((Provider) DclPhotoPassDownloadsModule_ProvidesDpiMediaDownloadConfigProviderFactory.create(dclPhotoPassDownloadsModuleParam));
            this.providesDpiMediaDownloadConfigProvider = provider8;
            this.photoPassWorkerFactoryProvider = DoubleCheck.provider((Provider) PhotoPassWorkerFactory_Factory.create(this.downloadRepositoryProvider, this.providesNotificationManagerProvider, provider8, this.providesLoggerProvider));
            this.mediaListDataSourceOptionalOfMediaListSourceProvider = DaggerDclAppComponent.absentJdkOptionalProvider();
            this.providesDpiMediaServiceClientProvider = DoubleCheck.provider((Provider) PhotoPassModule_ProvidesDpiMediaServiceClientFactory.create(photoPassModuleParam, this.providesDpiMediaDownloadConfigProvider, this.providesOkHttpClientProvider));
            Provider<CastAwayIdProvider> provider9 = DoubleCheck.provider((Provider) DclPhotoPassDownloadsModule_ProvidesCastAwayIdProviderFactory.create(dclPhotoPassDownloadsModuleParam, this.guestDataProvider));
            this.providesCastAwayIdProvider = provider9;
            this.providesMediaListSourceProvider = DoubleCheck.provider((Provider) ServiceModule_Companion_ProvidesMediaListSourceFactory.create(this.mediaListDataSourceOptionalOfMediaListSourceProvider, this.providesDpiMediaServiceClientProvider, this.providesDpiMediaDownloadConfigProvider, provider9));
            ApplicationModule_ProvideApplicationFactory applicationModule_ProvideApplicationFactoryCreate = ApplicationModule_ProvideApplicationFactory.create(applicationModuleParam);
            this.provideApplicationProvider = applicationModule_ProvideApplicationFactoryCreate;
            DclCommonsModule_ProvideWorkManagerFactory dclCommonsModule_ProvideWorkManagerFactoryCreate = DclCommonsModule_ProvideWorkManagerFactory.create(dclCommonsModuleParam, applicationModule_ProvideApplicationFactoryCreate);
            this.provideWorkManagerProvider = dclCommonsModule_ProvideWorkManagerFactoryCreate;
            this.downloadSchedulerProvider = DoubleCheck.provider((Provider) DownloadScheduler_Factory.create(dclCommonsModule_ProvideWorkManagerFactoryCreate));
        }

        private void initialize4(final DclRoutingModule dclRoutingModuleParam, final DclCommonsModule dclCommonsModuleParam, final ApplicationModule applicationModuleParam, final MbleCoreModule mbleCoreModuleParam, final MagicBleCoreModule magicBleCoreModuleParam, final PhotoPassModule photoPassModuleParam, final DclPhotoPassDownloadsModule dclPhotoPassDownloadsModuleParam) {
            this.providesCoroutineDispatcherProvider = PhotoPassModule_ProvidesCoroutineDispatcherFactory.create(photoPassModuleParam);
            Provider<MbleAdvertisingManagerImpl> provider = DoubleCheck.provider((Provider) MbleAdvertisingManagerImpl_Factory.create(this.provideApplicationContextProvider, this.provideMbleDataManagerImplProvider, this.providesMbleTokenManager$magic_ble_core_lib_releaseProvider, this.provideMbleUserInfoProvider, this.provideMbleCoreTogglesProvider, this.providesMbleEventPosterProvider, this.provideMbleCoreLoggerProvider));
            this.mbleAdvertisingManagerImplProvider = provider;
            this.providesMbleAdvertisingManager$magic_ble_core_lib_releaseProvider = DoubleCheck.provider((Provider) MbleCoreModule_ProvidesMbleAdvertisingManager.magic_ble_core_lib_releaseFactory.create(mbleCoreModuleParam, this.provideProxyFactoryProvider, provider));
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
        public PhotoPassComponent.Builder getPhotoPassComponent() {
            return new PhotoPassComponentBuilder(this.dclAppComponentImpl);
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
