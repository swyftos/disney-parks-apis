package com.go.disney.disneycruise.onboard.pin.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity_MembersInjector;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.pin.data.PinRepository;
import com.go.disney.disneycruise.onboard.pin.data.PinRepository_Factory;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinHalfStackAnalytics;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinHalfStackAnalytics_Factory;
import com.go.disney.disneycruise.onboard.pin.data.remote.PinApiClient;
import com.go.disney.disneycruise.onboard.pin.data.remote.PinApiService;
import com.go.disney.disneycruise.onboard.pin.data.remote.PinRemoteDataSource;
import com.go.disney.disneycruise.onboard.pin.ui.PinCreationFragment;
import com.go.disney.disneycruise.onboard.pin.ui.PinCreationFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.pin.ui.PinResetActivity;
import com.go.disney.disneycruise.onboard.pin.ui.PinResetActivity_MembersInjector;
import com.go.disney.disneycruise.onboard.pin.ui.PinResetConfirmationFragment;
import com.go.disney.disneycruise.onboard.pin.ui.PinResetConfirmationFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.pin.ui.PinResetLandingFragment;
import com.go.disney.disneycruise.onboard.pin.ui.PinResetLandingFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinHalfStackViewModel;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinHalfStackViewModel_Factory;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModelFactory;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModelFactory;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.google.common.collect.ImmutableMap;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclOnBoardPinComponent {
    private DaggerDclOnBoardPinComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private DclOnBoardPinModule dclOnBoardPinModule;

        private Builder() {
        }

        public Builder dclOnBoardPinModule(DclOnBoardPinModule dclOnBoardPinModule) {
            this.dclOnBoardPinModule = (DclOnBoardPinModule) Preconditions.checkNotNull(dclOnBoardPinModule);
            return this;
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public DclOnBoardPinComponent build() {
            if (this.dclOnBoardPinModule == null) {
                this.dclOnBoardPinModule = new DclOnBoardPinModule();
            }
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new DclOnBoardPinComponentImpl(this.dclOnBoardPinModule, this.dclOnBoardCommonsComponent);
        }
    }

    private static final class DclOnBoardPinComponentImpl implements DclOnBoardPinComponent {
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private final DclOnBoardPinComponentImpl dclOnBoardPinComponentImpl = this;
        private final DclOnBoardPinModule dclOnBoardPinModule;
        Provider<PinHalfStackAnalytics> pinHalfStackAnalyticsProvider;
        Provider<PinHalfStackViewModel> pinHalfStackViewModelProvider;
        Provider<PinRepository> pinRepositoryProvider;
        Provider<ParkAppConfiguration> provideApplicationConfigurationProvider;
        Provider<AssemblyServiceApiClient> provideAssemblyServiceApiClientProvider;
        Provider<ConfigBaseProxy> provideConfigProxyProvider;
        Provider<DclApplicationGlobalActionListener> provideDclApplicationGlobalActionListenerProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<GuestData> provideGuestDataProvider;
        Provider<PinAnalytics> providePinAnalytics$dcl_onboard_pin_releaseProvider;
        Provider<PinApiClient> providePinApiClient$dcl_onboard_pin_releaseProvider;
        Provider<PinApiService> providePinApiService$dcl_onboard_pin_releaseProvider;
        Provider<PinRemoteDataSource> providePinRemoteDataSource$dcl_onboard_pin_releaseProvider;
        Provider<RemoteConfig> provideRemoteConfigProvider;
        Provider<RetrofitHelper> provideRetrofitHelperProvider;

        DclOnBoardPinComponentImpl(DclOnBoardPinModule dclOnBoardPinModule, DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            this.dclOnBoardPinModule = dclOnBoardPinModule;
            initialize(dclOnBoardPinModule, dclOnBoardCommonsComponent);
        }

        Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>> mapOfClassOfAndProviderOfViewModel() {
            return ImmutableMap.of(PinHalfStackViewModel.class, this.pinHalfStackViewModelProvider);
        }

        private void initialize(DclOnBoardPinModule dclOnBoardPinModule, DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            ProvideDclOnBoardAnalyticsHelperProvider provideDclOnBoardAnalyticsHelperProvider = new ProvideDclOnBoardAnalyticsHelperProvider(dclOnBoardCommonsComponent);
            this.provideDclOnBoardAnalyticsHelperProvider = provideDclOnBoardAnalyticsHelperProvider;
            this.providePinAnalytics$dcl_onboard_pin_releaseProvider = DoubleCheck.provider(DclOnBoardPinModule_ProvidePinAnalytics$dcl_onboard_pin_releaseFactory.create(dclOnBoardPinModule, provideDclOnBoardAnalyticsHelperProvider));
            this.provideGuestDataProvider = new ProvideGuestDataProvider(dclOnBoardCommonsComponent);
            this.provideApplicationConfigurationProvider = new ProvideApplicationConfigurationProvider(dclOnBoardCommonsComponent);
            this.provideRemoteConfigProvider = new ProvideRemoteConfigProvider(dclOnBoardCommonsComponent);
            this.provideConfigProxyProvider = new ProvideConfigProxyProvider(dclOnBoardCommonsComponent);
            ProvideRetrofitHelperProvider provideRetrofitHelperProvider = new ProvideRetrofitHelperProvider(dclOnBoardCommonsComponent);
            this.provideRetrofitHelperProvider = provideRetrofitHelperProvider;
            DclOnBoardPinModule_ProvidePinApiService$dcl_onboard_pin_releaseFactory dclOnBoardPinModule_ProvidePinApiService$dcl_onboard_pin_releaseFactoryCreate = DclOnBoardPinModule_ProvidePinApiService$dcl_onboard_pin_releaseFactory.create(dclOnBoardPinModule, this.provideConfigProxyProvider, provideRetrofitHelperProvider);
            this.providePinApiService$dcl_onboard_pin_releaseProvider = dclOnBoardPinModule_ProvidePinApiService$dcl_onboard_pin_releaseFactoryCreate;
            Provider<PinApiClient> provider = DoubleCheck.provider(DclOnBoardPinModule_ProvidePinApiClient$dcl_onboard_pin_releaseFactory.create(dclOnBoardPinModule, this.provideRemoteConfigProvider, this.provideGuestDataProvider, dclOnBoardPinModule_ProvidePinApiService$dcl_onboard_pin_releaseFactoryCreate));
            this.providePinApiClient$dcl_onboard_pin_releaseProvider = provider;
            this.providePinRemoteDataSource$dcl_onboard_pin_releaseProvider = DoubleCheck.provider(DclOnBoardPinModule_ProvidePinRemoteDataSource$dcl_onboard_pin_releaseFactory.create(dclOnBoardPinModule, provider));
            this.provideAssemblyServiceApiClientProvider = new ProvideAssemblyServiceApiClientProvider(dclOnBoardCommonsComponent);
            ProvideDclApplicationGlobalActionListenerProvider provideDclApplicationGlobalActionListenerProvider = new ProvideDclApplicationGlobalActionListenerProvider(dclOnBoardCommonsComponent);
            this.provideDclApplicationGlobalActionListenerProvider = provideDclApplicationGlobalActionListenerProvider;
            this.pinRepositoryProvider = DoubleCheck.provider(PinRepository_Factory.create(this.provideGuestDataProvider, this.provideApplicationConfigurationProvider, this.provideRemoteConfigProvider, this.providePinRemoteDataSource$dcl_onboard_pin_releaseProvider, this.provideAssemblyServiceApiClientProvider, provideDclApplicationGlobalActionListenerProvider));
            PinHalfStackAnalytics_Factory pinHalfStackAnalytics_FactoryCreate = PinHalfStackAnalytics_Factory.create(this.provideDclOnBoardAnalyticsHelperProvider);
            this.pinHalfStackAnalyticsProvider = pinHalfStackAnalytics_FactoryCreate;
            this.pinHalfStackViewModelProvider = PinHalfStackViewModel_Factory.create(this.pinRepositoryProvider, pinHalfStackAnalytics_FactoryCreate);
        }

        @Override // com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponent
        public void inject(PinResetActivity pinResetActivity) {
            injectPinResetActivity(pinResetActivity);
        }

        @Override // com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponent
        public void inject(PinCreationFragment pinCreationFragment) {
            injectPinCreationFragment(pinCreationFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponent
        public void inject(PinResetLandingFragment pinResetLandingFragment) {
            injectPinResetLandingFragment(pinResetLandingFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponent
        public void inject(PinResetConfirmationFragment pinResetConfirmationFragment) {
            injectPinResetConfirmationFragment(pinResetConfirmationFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponent
        public PinRepository providePinRepository() {
            return (PinRepository) this.pinRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponent
        public PinViewModelFactory providePinViewModelFactory() {
            return DclOnBoardPinModule_ProvidePinViewModelFactory$dcl_onboard_pin_releaseFactory.providePinViewModelFactory$dcl_onboard_pin_release(this.dclOnBoardPinModule, (PinRepository) this.pinRepositoryProvider.get(), (RefreshSchedulerLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRefreshSchedulerLiveData()), (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideShipConnectivityLiveData()));
        }

        @Override // com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponent
        public PinAnalytics providePinAnalytics() {
            return (PinAnalytics) this.providePinAnalytics$dcl_onboard_pin_releaseProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponent
        public DclOnboardPinViewModelFactory provideDclOnboardPinViewModelFactory() {
            return new DclOnboardPinViewModelFactory(mapOfClassOfAndProviderOfViewModel());
        }

        private PinResetActivity injectPinResetActivity(PinResetActivity pinResetActivity) {
            DclBaseActivity_MembersInjector.injectBannerHelper(pinResetActivity, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclOnBoardActivity_MembersInjector.injectBannerHelper(pinResetActivity, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclOnBoardActivity_MembersInjector.injectConnectivityLiveData(pinResetActivity, (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideShipConnectivityLiveData()));
            DclOnBoardActivity_MembersInjector.injectStateManager(pinResetActivity, (VoyageStateManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageStateManager()));
            DclOnBoardActivity_MembersInjector.injectGuestData(pinResetActivity, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclOnBoardActivity_MembersInjector.injectGlobalEagleViewModelFactory(pinResetActivity, (GlobalEagleViewModelFactory) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGlobalEagleViewModelFactory()));
            DclOnBoardActivity_MembersInjector.injectVoyageShipData(pinResetActivity, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclOnBoardActivity_MembersInjector.injectDclApplicationGlobalActionListener(pinResetActivity, (DclApplicationGlobalActionListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclApplicationGlobalActionListener()));
            PinResetActivity_MembersInjector.injectPinAnalytics(pinResetActivity, (PinAnalytics) this.providePinAnalytics$dcl_onboard_pin_releaseProvider.get());
            return pinResetActivity;
        }

        private PinCreationFragment injectPinCreationFragment(PinCreationFragment pinCreationFragment) {
            DclFragment_MembersInjector.injectBannerHelper(pinCreationFragment, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(pinCreationFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(pinCreationFragment, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(pinCreationFragment, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(pinCreationFragment, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            PinCreationFragment_MembersInjector.injectPinViewModelFactory(pinCreationFragment, providePinViewModelFactory());
            PinCreationFragment_MembersInjector.injectPinAnalytics(pinCreationFragment, (PinAnalytics) this.providePinAnalytics$dcl_onboard_pin_releaseProvider.get());
            PinCreationFragment_MembersInjector.injectAppMetricsHelper(pinCreationFragment, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            return pinCreationFragment;
        }

        private PinResetLandingFragment injectPinResetLandingFragment(PinResetLandingFragment pinResetLandingFragment) {
            DclFragment_MembersInjector.injectBannerHelper(pinResetLandingFragment, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(pinResetLandingFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(pinResetLandingFragment, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(pinResetLandingFragment, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(pinResetLandingFragment, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            PinResetLandingFragment_MembersInjector.injectPinViewModelFactory(pinResetLandingFragment, providePinViewModelFactory());
            PinResetLandingFragment_MembersInjector.injectPinAnalytics(pinResetLandingFragment, (PinAnalytics) this.providePinAnalytics$dcl_onboard_pin_releaseProvider.get());
            return pinResetLandingFragment;
        }

        private PinResetConfirmationFragment injectPinResetConfirmationFragment(PinResetConfirmationFragment pinResetConfirmationFragment) {
            DclFragment_MembersInjector.injectBannerHelper(pinResetConfirmationFragment, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(pinResetConfirmationFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(pinResetConfirmationFragment, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(pinResetConfirmationFragment, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(pinResetConfirmationFragment, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            PinResetConfirmationFragment_MembersInjector.injectPinAnalytics(pinResetConfirmationFragment, (PinAnalytics) this.providePinAnalytics$dcl_onboard_pin_releaseProvider.get());
            return pinResetConfirmationFragment;
        }

        private static final class ProvideDclOnBoardAnalyticsHelperProvider implements Provider<DclOnBoardAnalyticsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclOnBoardAnalyticsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclOnBoardAnalyticsHelper m1604get() {
                return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGuestDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GuestData m1605get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData());
            }
        }

        private static final class ProvideApplicationConfigurationProvider implements Provider<ParkAppConfiguration> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationConfigurationProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ParkAppConfiguration m1600get() {
                return (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationConfiguration());
            }
        }

        private static final class ProvideRemoteConfigProvider implements Provider<RemoteConfig> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRemoteConfigProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RemoteConfig m1606get() {
                return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
            }
        }

        private static final class ProvideConfigProxyProvider implements Provider<ConfigBaseProxy> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideConfigProxyProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ConfigBaseProxy m1602get() {
                return (ConfigBaseProxy) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideConfigProxy());
            }
        }

        private static final class ProvideRetrofitHelperProvider implements Provider<RetrofitHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRetrofitHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RetrofitHelper m1607get() {
                return (RetrofitHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRetrofitHelper());
            }
        }

        private static final class ProvideAssemblyServiceApiClientProvider implements Provider<AssemblyServiceApiClient> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAssemblyServiceApiClientProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AssemblyServiceApiClient m1601get() {
                return (AssemblyServiceApiClient) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAssemblyServiceApiClient());
            }
        }

        private static final class ProvideDclApplicationGlobalActionListenerProvider implements Provider<DclApplicationGlobalActionListener> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclApplicationGlobalActionListenerProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclApplicationGlobalActionListener m1603get() {
                return (DclApplicationGlobalActionListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclApplicationGlobalActionListener());
            }
        }
    }
}
