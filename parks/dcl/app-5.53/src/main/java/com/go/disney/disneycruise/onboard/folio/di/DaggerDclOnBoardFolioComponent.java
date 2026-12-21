package com.go.disney.disneycruise.onboard.folio.di;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper_Factory;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity_MembersInjector;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.folio.analytics.FolioMetricsAnalytics;
import com.go.disney.disneycruise.onboard.folio.data.FolioDigitalReceiptsFeatureSettings;
import com.go.disney.disneycruise.onboard.folio.data.FolioDigitalReceiptsFeatureSettings_Factory;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository_Factory;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioNewRelicHandler;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioNewRelicHandler_Factory;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioContentDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenDataDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioOrderDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioPaymentListDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioPersonDetailDao;
import com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase;
import com.go.disney.disneycruise.onboard.folio.ui.FolioActivity;
import com.go.disney.disneycruise.onboard.folio.ui.FolioActivity_MembersInjector;
import com.go.disney.disneycruise.onboard.folio.ui.foliotab.FolioTabFragment;
import com.go.disney.disneycruise.onboard.folio.ui.foliotab.FolioTabFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.folio.ui.foliotab.FolioTabViewModel;
import com.go.disney.disneycruise.onboard.folio.ui.foliotab.FolioTabViewModel_Factory;
import com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewFragment;
import com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewViewModel;
import com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewViewModel_Factory;
import com.go.disney.disneycruise.onboard.folio.ui.recent.RecentPurchasesFragment;
import com.go.disney.disneycruise.onboard.folio.ui.recent.RecentPurchasesFragmentViewModel;
import com.go.disney.disneycruise.onboard.folio.ui.recent.RecentPurchasesFragmentViewModel_Factory;
import com.go.disney.disneycruise.onboard.folio.ui.recent.RecentPurchasesFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragmentViewModel;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragmentViewModel_Factory;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioActivityViewModel;
import com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioActivityViewModel_Factory;
import com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioHomeScreenViewModel;
import com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioHomeScreenViewModel_Factory;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.settings.MoreAlertSettings;
import com.go.disney.disneycruise.onboard.settings.MoreAlertSettings_Factory;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModelFactory;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.badge.BadgeHelper;
import com.google.common.collect.ImmutableMap;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclOnBoardFolioComponent {
    private DaggerDclOnBoardFolioComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private DclOnBoardFolioModule dclOnBoardFolioModule;

        private Builder() {
        }

        public Builder dclOnBoardFolioModule(DclOnBoardFolioModule dclOnBoardFolioModule) {
            this.dclOnBoardFolioModule = (DclOnBoardFolioModule) Preconditions.checkNotNull(dclOnBoardFolioModule);
            return this;
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public DclOnBoardFolioComponent build() {
            if (this.dclOnBoardFolioModule == null) {
                this.dclOnBoardFolioModule = new DclOnBoardFolioModule();
            }
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new DclOnBoardFolioComponentImpl(this.dclOnBoardFolioModule, this.dclOnBoardCommonsComponent);
        }
    }

    private static final class DclOnBoardFolioComponentImpl implements DclOnBoardFolioComponent {
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private final DclOnBoardFolioComponentImpl dclOnBoardFolioComponentImpl = this;
        Provider<FolioActivityViewModel> folioActivityViewModelProvider;
        Provider<FolioDigitalReceiptsFeatureSettings> folioDigitalReceiptsFeatureSettingsProvider;
        Provider<FolioHomeScreenViewModel> folioHomeScreenViewModelProvider;
        Provider<FolioNewRelicHandler> folioNewRelicHandlerProvider;
        Provider<FolioOverviewViewModel> folioOverviewViewModelProvider;
        Provider<FolioRepository> folioRepositoryProvider;
        Provider<FolioTabViewModel> folioTabViewModelProvider;
        Provider<MoreAlertSettings> moreAlertSettingsProvider;
        Provider<NewRelicAnalyticsHelper> newRelicAnalyticsHelperProvider;
        Provider<AppMetricsHelper> provideAppMetricsHelperProvider;
        Provider<ParkAppConfiguration> provideApplicationConfigurationProvider;
        Provider<Context> provideApplicationContextProvider;
        Provider<AssemblyServiceApiClient> provideAssemblyServiceApiClientProvider;
        Provider<BadgeHelper> provideBadgeHelperProvider;
        Provider<DclApplicationGlobalActionListener> provideDclApplicationGlobalActionListenerProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<FolioAnalytics> provideFolioAnalyticsProvider;
        Provider<FolioConfigDao> provideFolioConfigDaoProvider;
        Provider<FolioContentDao> provideFolioContentDaoProvider;
        Provider<FolioDao> provideFolioDaoProvider;
        Provider<FolioHomeScreenDataDao> provideFolioHomeScreenDataDaoProvider;
        Provider<FolioHomeScreenOrderDao> provideFolioHomeScreenOrderDaoProvider;
        Provider<FolioMetricsAnalytics> provideFolioMetricsAnalyticsProvider;
        Provider<FolioOrderDao> provideFolioOrderDaoProvider;
        Provider<FolioPaymentListDao> provideFolioPaymentListDaoProvider;
        Provider<FolioPersonDetailDao> provideFolioPersonDetailDaoProvider;
        Provider<GtmConfig> provideGtmConfigProvider;
        Provider<GuestData> provideGuestDataProvider;
        Provider<OnboardFolioDataBase> provideOnboardFolioDataBaseProvider;
        Provider<RemoteConfig> provideRemoteConfigProvider;
        Provider<ResourceProvider> provideResourcesProvider;
        Provider<RecentPurchasesFragmentViewModel> recentPurchasesFragmentViewModelProvider;
        Provider<TransactionDetailsFragmentViewModel> transactionDetailsFragmentViewModelProvider;

        DclOnBoardFolioComponentImpl(DclOnBoardFolioModule dclOnBoardFolioModuleParam, DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponentParam;
            initialize(dclOnBoardFolioModuleParam, dclOnBoardCommonsComponentParam);
            initialize2(dclOnBoardFolioModuleParam, dclOnBoardCommonsComponentParam);
        }

        Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>> mapOfClassOfAndProviderOfViewModel() {
            return ImmutableMap.builderWithExpectedSize(6).put(RecentPurchasesFragmentViewModel.class, this.recentPurchasesFragmentViewModelProvider).put(FolioOverviewViewModel.class, this.folioOverviewViewModelProvider).put(TransactionDetailsFragmentViewModel.class, this.transactionDetailsFragmentViewModelProvider).put(FolioActivityViewModel.class, this.folioActivityViewModelProvider).put(FolioTabViewModel.class, this.folioTabViewModelProvider).put(FolioHomeScreenViewModel.class, this.folioHomeScreenViewModelProvider).build();
        }

        DclFolioViewModelFactory dclFolioViewModelFactory() {
            return new DclFolioViewModelFactory(mapOfClassOfAndProviderOfViewModel());
        }

        NewRelicAnalyticsHelper newRelicAnalyticsHelper() {
            return new NewRelicAnalyticsHelper((ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationConfiguration()));
        }

        MoreAlertSettings moreAlertSettings() {
            return new MoreAlertSettings((RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig()), (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationConfiguration()));
        }

        private void initialize(final DclOnBoardFolioModule dclOnBoardFolioModuleParam, final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.provideResourcesProvider = new ProvideResourcesProviderProvider(dclOnBoardCommonsComponentParam);
            this.provideAssemblyServiceApiClientProvider = new ProvideAssemblyServiceApiClientProvider(dclOnBoardCommonsComponentParam);
            ProvideApplicationContextProvider provideApplicationContextProvider = new ProvideApplicationContextProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationContextProvider = provideApplicationContextProvider;
            Provider<OnboardFolioDataBase> provider = DoubleCheck.provider(DclOnBoardFolioModule_ProvideOnboardFolioDataBaseFactory.create(dclOnBoardFolioModuleParam, provideApplicationContextProvider));
            this.provideOnboardFolioDataBaseProvider = provider;
            this.provideFolioDaoProvider = DoubleCheck.provider(DclOnBoardFolioModule_ProvideFolioDaoFactory.create(dclOnBoardFolioModuleParam, provider));
            this.provideFolioContentDaoProvider = DoubleCheck.provider(DclOnBoardFolioModule_ProvideFolioContentDaoFactory.create(dclOnBoardFolioModuleParam, this.provideOnboardFolioDataBaseProvider));
            this.provideFolioConfigDaoProvider = DoubleCheck.provider(DclOnBoardFolioModule_ProvideFolioConfigDaoFactory.create(dclOnBoardFolioModuleParam, this.provideOnboardFolioDataBaseProvider));
            this.provideFolioOrderDaoProvider = DoubleCheck.provider(DclOnBoardFolioModule_ProvideFolioOrderDaoFactory.create(dclOnBoardFolioModuleParam, this.provideOnboardFolioDataBaseProvider));
            this.provideFolioHomeScreenOrderDaoProvider = DoubleCheck.provider(DclOnBoardFolioModule_ProvideFolioHomeScreenOrderDaoFactory.create(dclOnBoardFolioModuleParam, this.provideOnboardFolioDataBaseProvider));
            this.provideFolioPersonDetailDaoProvider = DoubleCheck.provider(DclOnBoardFolioModule_ProvideFolioPersonDetailDaoFactory.create(dclOnBoardFolioModuleParam, this.provideOnboardFolioDataBaseProvider));
            this.provideFolioHomeScreenDataDaoProvider = DoubleCheck.provider(DclOnBoardFolioModule_ProvideFolioHomeScreenDataDaoFactory.create(dclOnBoardFolioModuleParam, this.provideOnboardFolioDataBaseProvider));
            this.provideFolioPaymentListDaoProvider = DoubleCheck.provider(DclOnBoardFolioModule_ProvideFolioPaymentListDaoFactory.create(dclOnBoardFolioModuleParam, this.provideOnboardFolioDataBaseProvider));
            this.provideGuestDataProvider = new ProvideGuestDataProvider(dclOnBoardCommonsComponentParam);
            this.provideDclApplicationGlobalActionListenerProvider = new ProvideDclApplicationGlobalActionListenerProvider(dclOnBoardCommonsComponentParam);
            ProvideAppMetricsHelperProvider provideAppMetricsHelperProvider = new ProvideAppMetricsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideAppMetricsHelperProvider = provideAppMetricsHelperProvider;
            this.folioNewRelicHandlerProvider = FolioNewRelicHandler_Factory.create(provideAppMetricsHelperProvider, this.provideGuestDataProvider);
            this.provideBadgeHelperProvider = new ProvideBadgeHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideRemoteConfigProvider = new ProvideRemoteConfigProvider(dclOnBoardCommonsComponentParam);
            ProvideApplicationConfigurationProvider provideApplicationConfigurationProvider = new ProvideApplicationConfigurationProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationConfigurationProvider = provideApplicationConfigurationProvider;
            MoreAlertSettings_Factory moreAlertSettings_FactoryCreate = MoreAlertSettings_Factory.create(this.provideRemoteConfigProvider, provideApplicationConfigurationProvider);
            this.moreAlertSettingsProvider = moreAlertSettings_FactoryCreate;
            this.folioRepositoryProvider = FolioRepository_Factory.create(this.provideAssemblyServiceApiClientProvider, this.provideFolioDaoProvider, this.provideFolioContentDaoProvider, this.provideFolioConfigDaoProvider, this.provideFolioOrderDaoProvider, this.provideFolioHomeScreenOrderDaoProvider, this.provideFolioPersonDetailDaoProvider, this.provideFolioHomeScreenDataDaoProvider, this.provideFolioPaymentListDaoProvider, this.provideGuestDataProvider, this.provideDclApplicationGlobalActionListenerProvider, this.folioNewRelicHandlerProvider, this.provideBadgeHelperProvider, moreAlertSettings_FactoryCreate);
            ProvideDclOnBoardAnalyticsHelperProvider provideDclOnBoardAnalyticsHelperProvider = new ProvideDclOnBoardAnalyticsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideDclOnBoardAnalyticsHelperProvider = provideDclOnBoardAnalyticsHelperProvider;
            Provider<FolioAnalytics> provider2 = DoubleCheck.provider(DclOnBoardFolioModule_ProvideFolioAnalyticsFactory.create(dclOnBoardFolioModuleParam, provideDclOnBoardAnalyticsHelperProvider));
            this.provideFolioAnalyticsProvider = provider2;
            this.recentPurchasesFragmentViewModelProvider = RecentPurchasesFragmentViewModel_Factory.create(this.provideResourcesProvider, this.folioRepositoryProvider, provider2);
            this.provideFolioMetricsAnalyticsProvider = DoubleCheck.provider(DclOnBoardFolioModule_ProvideFolioMetricsAnalyticsFactory.create(dclOnBoardFolioModuleParam, this.provideAppMetricsHelperProvider));
        }

        private void initialize2(final DclOnBoardFolioModule dclOnBoardFolioModuleParam, final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.folioOverviewViewModelProvider = FolioOverviewViewModel_Factory.create(this.folioRepositoryProvider, this.provideFolioMetricsAnalyticsProvider, this.provideFolioAnalyticsProvider, this.provideResourcesProvider);
            NewRelicAnalyticsHelper_Factory newRelicAnalyticsHelper_FactoryCreate = NewRelicAnalyticsHelper_Factory.create(this.provideApplicationConfigurationProvider);
            this.newRelicAnalyticsHelperProvider = newRelicAnalyticsHelper_FactoryCreate;
            this.transactionDetailsFragmentViewModelProvider = TransactionDetailsFragmentViewModel_Factory.create(this.provideResourcesProvider, this.folioRepositoryProvider, this.provideFolioAnalyticsProvider, newRelicAnalyticsHelper_FactoryCreate);
            this.folioActivityViewModelProvider = FolioActivityViewModel_Factory.create(this.folioRepositoryProvider, this.provideFolioAnalyticsProvider);
            this.folioTabViewModelProvider = FolioTabViewModel_Factory.create(this.folioRepositoryProvider, this.provideFolioAnalyticsProvider);
            ProvideGtmConfigProvider provideGtmConfigProvider = new ProvideGtmConfigProvider(dclOnBoardCommonsComponentParam);
            this.provideGtmConfigProvider = provideGtmConfigProvider;
            FolioDigitalReceiptsFeatureSettings_Factory folioDigitalReceiptsFeatureSettings_FactoryCreate = FolioDigitalReceiptsFeatureSettings_Factory.create(provideGtmConfigProvider, this.provideRemoteConfigProvider, this.provideApplicationConfigurationProvider);
            this.folioDigitalReceiptsFeatureSettingsProvider = folioDigitalReceiptsFeatureSettings_FactoryCreate;
            this.folioHomeScreenViewModelProvider = FolioHomeScreenViewModel_Factory.create(this.folioRepositoryProvider, folioDigitalReceiptsFeatureSettings_FactoryCreate, this.provideResourcesProvider);
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public void inject(FolioActivity folioActivity) {
            injectFolioActivity(folioActivity);
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public void inject(FolioTabFragment folioTabFragment) {
            injectFolioTabFragment(folioTabFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public void inject(FolioOverviewFragment folioOverviewFragment) {
            injectFolioOverviewFragment(folioOverviewFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public void inject(RecentPurchasesFragment recentPurchasesFragment) {
            injectRecentPurchasesFragment(recentPurchasesFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public void inject(TransactionDetailsFragment transactionDetailsFragment) {
            injectTransactionDetailsFragment(transactionDetailsFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public ViewModelProvider.Factory provideViewModelFactory() {
            return dclFolioViewModelFactory();
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public RecentPurchasesFragmentViewModel provideFolioRecentPurchasesFragmentViewModel() {
            return new RecentPurchasesFragmentViewModel((ResourceProvider) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideResourcesProvider()), provideFolioRepository(), (FolioAnalytics) this.provideFolioAnalyticsProvider.get());
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public FolioOverviewViewModel provideFolioOverviewViewModel() {
            return new FolioOverviewViewModel(provideFolioRepository(), (FolioMetricsAnalytics) this.provideFolioMetricsAnalyticsProvider.get(), (FolioAnalytics) this.provideFolioAnalyticsProvider.get(), (ResourceProvider) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideResourcesProvider()));
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public RecentPurchasesFragmentViewModel provideRecentPurchasesFragmentViewModel() {
            return provideFolioRecentPurchasesFragmentViewModel();
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public TransactionDetailsFragmentViewModel provideTransactionDetailsFragmentViewModel() {
            return new TransactionDetailsFragmentViewModel((ResourceProvider) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideResourcesProvider()), provideFolioRepository(), (FolioAnalytics) this.provideFolioAnalyticsProvider.get(), newRelicAnalyticsHelper());
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public FolioRepository provideFolioRepository() {
            return new FolioRepository((AssemblyServiceApiClient) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAssemblyServiceApiClient()), (FolioDao) this.provideFolioDaoProvider.get(), (FolioContentDao) this.provideFolioContentDaoProvider.get(), (FolioConfigDao) this.provideFolioConfigDaoProvider.get(), (FolioOrderDao) this.provideFolioOrderDaoProvider.get(), (FolioHomeScreenOrderDao) this.provideFolioHomeScreenOrderDaoProvider.get(), (FolioPersonDetailDao) this.provideFolioPersonDetailDaoProvider.get(), (FolioHomeScreenDataDao) this.provideFolioHomeScreenDataDaoProvider.get(), (FolioPaymentListDao) this.provideFolioPaymentListDaoProvider.get(), (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()), (DclApplicationGlobalActionListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclApplicationGlobalActionListener()), provideFolioNewRelicHandler(), (BadgeHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBadgeHelper()), moreAlertSettings());
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public OnboardFolioDataBase provideOnboardFolioDataBase() {
            return (OnboardFolioDataBase) this.provideOnboardFolioDataBaseProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public FolioHomeScreenViewModel provideFolioHomeScreenViewModel() {
            return new FolioHomeScreenViewModel(provideFolioRepository(), provideFolioDigitalReceiptsFeatureSettings(), (ResourceProvider) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideResourcesProvider()));
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public FolioNewRelicHandler provideFolioNewRelicHandler() {
            return new FolioNewRelicHandler((AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()), (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public RemoteConfig provideRemoteConfig() {
            return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
        }

        @Override // com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent
        public FolioDigitalReceiptsFeatureSettings provideFolioDigitalReceiptsFeatureSettings() {
            return new FolioDigitalReceiptsFeatureSettings((GtmConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGtmConfig()), (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig()), (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationConfiguration()));
        }

        private FolioActivity injectFolioActivity(FolioActivity instance) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclOnBoardActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclOnBoardActivity_MembersInjector.injectConnectivityLiveData(instance, (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideShipConnectivityLiveData()));
            DclOnBoardActivity_MembersInjector.injectStateManager(instance, (VoyageStateManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageStateManager()));
            DclOnBoardActivity_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclOnBoardActivity_MembersInjector.injectGlobalEagleViewModelFactory(instance, (GlobalEagleViewModelFactory) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGlobalEagleViewModelFactory()));
            DclOnBoardActivity_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclOnBoardActivity_MembersInjector.injectDclApplicationGlobalActionListener(instance, (DclApplicationGlobalActionListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclApplicationGlobalActionListener()));
            FolioActivity_MembersInjector.injectViewModelFactory(instance, dclFolioViewModelFactory());
            return instance;
        }

        private FolioTabFragment injectFolioTabFragment(FolioTabFragment instance2) {
            DclFragment_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance2, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance2, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            FolioTabFragment_MembersInjector.injectViewModelFactory(instance2, dclFolioViewModelFactory());
            return instance2;
        }

        private FolioOverviewFragment injectFolioOverviewFragment(FolioOverviewFragment instance3) {
            DclFragment_MembersInjector.injectBannerHelper(instance3, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance3, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance3, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance3, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance3, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            FolioOverviewFragment_MembersInjector.injectViewModelFactory(instance3, dclFolioViewModelFactory());
            FolioOverviewFragment_MembersInjector.injectOnBoardDclRouter(instance3, (OnBoardDclRouter) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideOnBoardDclRouter()));
            return instance3;
        }

        private RecentPurchasesFragment injectRecentPurchasesFragment(RecentPurchasesFragment instance4) {
            DclFragment_MembersInjector.injectBannerHelper(instance4, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance4, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance4, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance4, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance4, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            RecentPurchasesFragment_MembersInjector.injectViewModelFactory(instance4, dclFolioViewModelFactory());
            RecentPurchasesFragment_MembersInjector.injectOnBoardDclRouter(instance4, (OnBoardDclRouter) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideOnBoardDclRouter()));
            return instance4;
        }

        private TransactionDetailsFragment injectTransactionDetailsFragment(TransactionDetailsFragment instance5) {
            DclFragment_MembersInjector.injectBannerHelper(instance5, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance5, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance5, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance5, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance5, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            TransactionDetailsFragment_MembersInjector.injectViewModelFactory(instance5, dclFolioViewModelFactory());
            TransactionDetailsFragment_MembersInjector.injectOnBoardDclRouter(instance5, (OnBoardDclRouter) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideOnBoardDclRouter()));
            return instance5;
        }

        private static final class ProvideResourcesProviderProvider implements Provider<ResourceProvider> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideResourcesProviderProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ResourceProvider m1545get() {
                return (ResourceProvider) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideResourcesProvider());
            }
        }

        private static final class ProvideAssemblyServiceApiClientProvider implements Provider<AssemblyServiceApiClient> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAssemblyServiceApiClientProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AssemblyServiceApiClient m1538get() {
                return (AssemblyServiceApiClient) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAssemblyServiceApiClient());
            }
        }

        private static final class ProvideApplicationContextProvider implements Provider<Context> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationContextProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public Context m1537get() {
                return (Context) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationContext());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGuestDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GuestData m1543get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData());
            }
        }

        private static final class ProvideDclApplicationGlobalActionListenerProvider implements Provider<DclApplicationGlobalActionListener> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclApplicationGlobalActionListenerProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclApplicationGlobalActionListener m1540get() {
                return (DclApplicationGlobalActionListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclApplicationGlobalActionListener());
            }
        }

        private static final class ProvideAppMetricsHelperProvider implements Provider<AppMetricsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAppMetricsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AppMetricsHelper m1535get() {
                return (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper());
            }
        }

        private static final class ProvideBadgeHelperProvider implements Provider<BadgeHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideBadgeHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public BadgeHelper m1539get() {
                return (BadgeHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBadgeHelper());
            }
        }

        private static final class ProvideRemoteConfigProvider implements Provider<RemoteConfig> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRemoteConfigProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RemoteConfig m1544get() {
                return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
            }
        }

        private static final class ProvideApplicationConfigurationProvider implements Provider<ParkAppConfiguration> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationConfigurationProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ParkAppConfiguration m1536get() {
                return (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationConfiguration());
            }
        }

        private static final class ProvideDclOnBoardAnalyticsHelperProvider implements Provider<DclOnBoardAnalyticsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclOnBoardAnalyticsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclOnBoardAnalyticsHelper m1541get() {
                return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
            }
        }

        private static final class ProvideGtmConfigProvider implements Provider<GtmConfig> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGtmConfigProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GtmConfig m1542get() {
                return (GtmConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGtmConfig());
            }
        }
    }
}
