package com.go.disney.disneycruise.chat.feature.guestmessaging.di;

import android.content.Context;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.chat.feature.guestmessaging.analytics.PreferenceCenterAnalytics;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.PreferenceCenterRepository;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.local.PreferenceCenterLocalDataSource;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote.PreferenceCenterApiClient;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote.PreferenceCenterRemoteDataSource;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterFragment;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterFragment_MembersInjector;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialActivity;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialActivity_MembersInjector;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialFragment;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialFragment_MembersInjector;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModelFactory;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity_MembersInjector;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModelFactory;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclOnBoardGuestMessagingComponent {
    private DaggerDclOnBoardGuestMessagingComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private DclOnBoardGuestMessagingModule dclOnBoardGuestMessagingModule;

        private Builder() {
        }

        public Builder dclOnBoardGuestMessagingModule(DclOnBoardGuestMessagingModule dclOnBoardGuestMessagingModule) {
            this.dclOnBoardGuestMessagingModule = (DclOnBoardGuestMessagingModule) Preconditions.checkNotNull(dclOnBoardGuestMessagingModule);
            return this;
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public DclOnBoardGuestMessagingComponent build() {
            if (this.dclOnBoardGuestMessagingModule == null) {
                this.dclOnBoardGuestMessagingModule = new DclOnBoardGuestMessagingModule();
            }
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new DclOnBoardGuestMessagingComponentImpl(this.dclOnBoardGuestMessagingModule, this.dclOnBoardCommonsComponent);
        }
    }

    private static final class DclOnBoardGuestMessagingComponentImpl implements DclOnBoardGuestMessagingComponent {
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private final DclOnBoardGuestMessagingComponentImpl dclOnBoardGuestMessagingComponentImpl = this;
        private final DclOnBoardGuestMessagingModule dclOnBoardGuestMessagingModule;
        Provider<ParkAppConfiguration> provideApplicationConfigurationProvider;
        Provider<Context> provideApplicationContextProvider;
        Provider<ConfigBaseProxy> provideConfigProxyProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<GuestData> provideGuestDataProvider;
        Provider<NetworkConnectionHelper> provideNetworkConnectionHelperProvider;
        Provider<PreferenceCenterAnalytics> providePreferenceCenterAnalyticsProvider;
        Provider<PreferenceCenterApiClient> providePreferenceCenterApiClientProvider;
        Provider<PreferenceCenterLocalDataSource> providePreferenceCenterLocalDataSourceProvider;
        Provider<PreferenceCenterRemoteDataSource> providePreferenceCenterRemoteDataSourceProvider;
        Provider<PreferenceCenterRepository> providePreferenceCenterRepositoryProvider;
        Provider<RemoteConfig> provideRemoteConfigProvider;
        Provider<RetrofitHelper> provideRetrofitHelperProvider;

        DclOnBoardGuestMessagingComponentImpl(DclOnBoardGuestMessagingModule dclOnBoardGuestMessagingModuleParam, DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponentParam;
            this.dclOnBoardGuestMessagingModule = dclOnBoardGuestMessagingModuleParam;
            initialize(dclOnBoardGuestMessagingModuleParam, dclOnBoardCommonsComponentParam);
        }

        private void initialize(final DclOnBoardGuestMessagingModule dclOnBoardGuestMessagingModuleParam, final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            ProvideDclOnBoardAnalyticsHelperProvider provideDclOnBoardAnalyticsHelperProvider = new ProvideDclOnBoardAnalyticsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideDclOnBoardAnalyticsHelperProvider = provideDclOnBoardAnalyticsHelperProvider;
            this.providePreferenceCenterAnalyticsProvider = DoubleCheck.provider(DclOnBoardGuestMessagingModule_ProvidePreferenceCenterAnalyticsFactory.create(dclOnBoardGuestMessagingModuleParam, provideDclOnBoardAnalyticsHelperProvider));
            ProvideApplicationContextProvider provideApplicationContextProvider = new ProvideApplicationContextProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationContextProvider = provideApplicationContextProvider;
            this.providePreferenceCenterLocalDataSourceProvider = DclOnBoardGuestMessagingModule_ProvidePreferenceCenterLocalDataSourceFactory.create(dclOnBoardGuestMessagingModuleParam, provideApplicationContextProvider);
            this.provideNetworkConnectionHelperProvider = new ProvideNetworkConnectionHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideRemoteConfigProvider = new ProvideRemoteConfigProvider(dclOnBoardCommonsComponentParam);
            this.provideConfigProxyProvider = new ProvideConfigProxyProvider(dclOnBoardCommonsComponentParam);
            this.provideGuestDataProvider = new ProvideGuestDataProvider(dclOnBoardCommonsComponentParam);
            ProvideRetrofitHelperProvider provideRetrofitHelperProvider = new ProvideRetrofitHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideRetrofitHelperProvider = provideRetrofitHelperProvider;
            Provider<PreferenceCenterApiClient> provider = DoubleCheck.provider(DclOnBoardGuestMessagingModule_ProvidePreferenceCenterApiClientFactory.create(dclOnBoardGuestMessagingModuleParam, this.provideRemoteConfigProvider, this.provideConfigProxyProvider, this.provideGuestDataProvider, provideRetrofitHelperProvider));
            this.providePreferenceCenterApiClientProvider = provider;
            this.providePreferenceCenterRemoteDataSourceProvider = DoubleCheck.provider(DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRemoteDataSourceFactory.create(dclOnBoardGuestMessagingModuleParam, provider));
            ProvideApplicationConfigurationProvider provideApplicationConfigurationProvider = new ProvideApplicationConfigurationProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationConfigurationProvider = provideApplicationConfigurationProvider;
            this.providePreferenceCenterRepositoryProvider = DoubleCheck.provider(DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRepositoryFactory.create(dclOnBoardGuestMessagingModuleParam, this.providePreferenceCenterLocalDataSourceProvider, this.provideNetworkConnectionHelperProvider, this.providePreferenceCenterRemoteDataSourceProvider, this.provideRemoteConfigProvider, provideApplicationConfigurationProvider, this.provideGuestDataProvider));
        }

        @Override // com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponent
        public void inject(PreferenceCenterFragment preferenceCenterFragment) {
            injectPreferenceCenterFragment(preferenceCenterFragment);
        }

        @Override // com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponent
        public void inject(PreferenceCenterTutorialActivity preferenceCenterTutorialActivity) {
            injectPreferenceCenterTutorialActivity(preferenceCenterTutorialActivity);
        }

        @Override // com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponent
        public void inject(PreferenceCenterTutorialFragment preferenceCenterTutorialFragment) {
            injectPreferenceCenterTutorialFragment(preferenceCenterTutorialFragment);
        }

        @Override // com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponent
        public PreferenceCenterViewModelFactory providePreferenceCenterViewModelFactory() {
            return DclOnBoardGuestMessagingModule_ProvidePreferenceCenterViewModelFactoryFactory.providePreferenceCenterViewModelFactory(this.dclOnBoardGuestMessagingModule, (PreferenceCenterRepository) this.providePreferenceCenterRepositoryProvider.get(), (RefreshSchedulerLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRefreshSchedulerLiveData()), (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideShipConnectivityLiveData()));
        }

        private PreferenceCenterFragment injectPreferenceCenterFragment(PreferenceCenterFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            PreferenceCenterFragment_MembersInjector.injectViewModelFactory(instance, providePreferenceCenterViewModelFactory());
            PreferenceCenterFragment_MembersInjector.injectAdapter(instance, DclOnBoardGuestMessagingModule_ProvidePreferenceCenterAdapterFactory.providePreferenceCenterAdapter(this.dclOnBoardGuestMessagingModule));
            PreferenceCenterFragment_MembersInjector.injectAnalytics(instance, (PreferenceCenterAnalytics) this.providePreferenceCenterAnalyticsProvider.get());
            return instance;
        }

        private PreferenceCenterTutorialActivity injectPreferenceCenterTutorialActivity(PreferenceCenterTutorialActivity instance2) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclOnBoardActivity_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclOnBoardActivity_MembersInjector.injectConnectivityLiveData(instance2, (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideShipConnectivityLiveData()));
            DclOnBoardActivity_MembersInjector.injectStateManager(instance2, (VoyageStateManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageStateManager()));
            DclOnBoardActivity_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclOnBoardActivity_MembersInjector.injectGlobalEagleViewModelFactory(instance2, (GlobalEagleViewModelFactory) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGlobalEagleViewModelFactory()));
            DclOnBoardActivity_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclOnBoardActivity_MembersInjector.injectDclApplicationGlobalActionListener(instance2, (DclApplicationGlobalActionListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclApplicationGlobalActionListener()));
            PreferenceCenterTutorialActivity_MembersInjector.injectAnalytics(instance2, (PreferenceCenterAnalytics) this.providePreferenceCenterAnalyticsProvider.get());
            return instance2;
        }

        private PreferenceCenterTutorialFragment injectPreferenceCenterTutorialFragment(PreferenceCenterTutorialFragment instance3) {
            DclFragment_MembersInjector.injectBannerHelper(instance3, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance3, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance3, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance3, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance3, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            PreferenceCenterTutorialFragment_MembersInjector.injectViewModelFactory(instance3, providePreferenceCenterViewModelFactory());
            PreferenceCenterTutorialFragment_MembersInjector.injectAdapter(instance3, DclOnBoardGuestMessagingModule_ProvidePreferenceCenterAdapterFactory.providePreferenceCenterAdapter(this.dclOnBoardGuestMessagingModule));
            PreferenceCenterTutorialFragment_MembersInjector.injectAnalytics(instance3, (PreferenceCenterAnalytics) this.providePreferenceCenterAnalyticsProvider.get());
            return instance3;
        }

        private static final class ProvideDclOnBoardAnalyticsHelperProvider implements Provider<DclOnBoardAnalyticsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclOnBoardAnalyticsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclOnBoardAnalyticsHelper m720get() {
                return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
            }
        }

        private static final class ProvideApplicationContextProvider implements Provider<Context> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationContextProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public Context m718get() {
                return (Context) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationContext());
            }
        }

        private static final class ProvideNetworkConnectionHelperProvider implements Provider<NetworkConnectionHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideNetworkConnectionHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public NetworkConnectionHelper m722get() {
                return (NetworkConnectionHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNetworkConnectionHelper());
            }
        }

        private static final class ProvideRemoteConfigProvider implements Provider<RemoteConfig> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRemoteConfigProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RemoteConfig m723get() {
                return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
            }
        }

        private static final class ProvideConfigProxyProvider implements Provider<ConfigBaseProxy> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideConfigProxyProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ConfigBaseProxy m719get() {
                return (ConfigBaseProxy) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideConfigProxy());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGuestDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GuestData m721get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData());
            }
        }

        private static final class ProvideRetrofitHelperProvider implements Provider<RetrofitHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRetrofitHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RetrofitHelper m724get() {
                return (RetrofitHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRetrofitHelper());
            }
        }

        private static final class ProvideApplicationConfigurationProvider implements Provider<ParkAppConfiguration> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationConfigurationProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ParkAppConfiguration m717get() {
                return (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationConfiguration());
            }
        }
    }
}
