package com.go.disney.disneycruise.onboard.feature.paymentmethod.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics.PaymentContentPageAnalytics;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics.PaymentContentPageAnalytics_Factory;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics.PaymentMethodAnalytics;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics.PaymentMethodAnalytics_Factory;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodRepository;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodRepository_Factory;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.settings.PaymentMethodSettings;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodActivity;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodActivity_MembersInjector;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentRichTextScreenFragment;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentRichTextScreenFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodActivityViewModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodActivityViewModel_Factory;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel_Factory;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodModifyViewModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodModifyViewModel_Factory;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodViewModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodViewModel_Factory;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel_Factory;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.google.common.collect.ImmutableMap;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclPaymentMethodComponent {
    private DaggerDclPaymentMethodComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

        private Builder() {
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public DclPaymentMethodComponent build() {
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new DclPaymentMethodComponentImpl(this.dclOnBoardCommonsComponent);
        }
    }

    private static final class DclPaymentMethodComponentImpl implements DclPaymentMethodComponent {
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private final DclPaymentMethodComponentImpl dclPaymentMethodComponentImpl = this;
        Provider<PaymentContentPageAnalytics> paymentContentPageAnalyticsProvider;
        Provider<PaymentMethodAnalytics> paymentMethodAnalyticsProvider;
        Provider<PaymentMethodFAQViewModel> paymentMethodFAQViewModelProvider;
        Provider<PaymentMethodModifyViewModel> paymentMethodModifyViewModelProvider;
        Provider<PaymentMethodRepository> paymentMethodRepositoryProvider;
        Provider<PaymentMethodViewModel> paymentMethodViewModelProvider;
        Provider<PaymentRichTextScreenViewModel> paymentRichTextScreenViewModelProvider;
        Provider<AssemblyServiceApiClient> provideAssemblyServiceApiClientProvider;
        Provider<DclApplicationGlobalActionListener> provideDclApplicationGlobalActionListenerProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<OnBoardDclRouter> provideOnBoardDclRouterProvider;
        Provider<ResourceProvider> provideResourcesProvider;

        DclPaymentMethodComponentImpl(DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponentParam;
            initialize(dclOnBoardCommonsComponentParam);
        }

        Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>> mapOfClassOfAndProviderOfViewModel() {
            return ImmutableMap.of(PaymentMethodActivityViewModel.class, PaymentMethodActivityViewModel_Factory.create(), PaymentMethodViewModel.class, this.paymentMethodViewModelProvider, PaymentRichTextScreenViewModel.class, this.paymentRichTextScreenViewModelProvider, PaymentMethodFAQViewModel.class, this.paymentMethodFAQViewModelProvider, PaymentMethodModifyViewModel.class, this.paymentMethodModifyViewModelProvider);
        }

        DclPaymentMethodViewModelFactory dclPaymentMethodViewModelFactory() {
            return new DclPaymentMethodViewModelFactory(mapOfClassOfAndProviderOfViewModel());
        }

        private void initialize(final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.provideAssemblyServiceApiClientProvider = new ProvideAssemblyServiceApiClientProvider(dclOnBoardCommonsComponentParam);
            ProvideDclApplicationGlobalActionListenerProvider provideDclApplicationGlobalActionListenerProvider = new ProvideDclApplicationGlobalActionListenerProvider(dclOnBoardCommonsComponentParam);
            this.provideDclApplicationGlobalActionListenerProvider = provideDclApplicationGlobalActionListenerProvider;
            this.paymentMethodRepositoryProvider = DoubleCheck.provider(PaymentMethodRepository_Factory.create(this.provideAssemblyServiceApiClientProvider, provideDclApplicationGlobalActionListenerProvider));
            this.provideOnBoardDclRouterProvider = new ProvideOnBoardDclRouterProvider(dclOnBoardCommonsComponentParam);
            this.provideResourcesProvider = new ProvideResourcesProviderProvider(dclOnBoardCommonsComponentParam);
            ProvideDclOnBoardAnalyticsHelperProvider provideDclOnBoardAnalyticsHelperProvider = new ProvideDclOnBoardAnalyticsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideDclOnBoardAnalyticsHelperProvider = provideDclOnBoardAnalyticsHelperProvider;
            PaymentMethodAnalytics_Factory paymentMethodAnalytics_FactoryCreate = PaymentMethodAnalytics_Factory.create(provideDclOnBoardAnalyticsHelperProvider);
            this.paymentMethodAnalyticsProvider = paymentMethodAnalytics_FactoryCreate;
            this.paymentMethodViewModelProvider = PaymentMethodViewModel_Factory.create(this.paymentMethodRepositoryProvider, this.provideOnBoardDclRouterProvider, this.provideResourcesProvider, paymentMethodAnalytics_FactoryCreate);
            PaymentContentPageAnalytics_Factory paymentContentPageAnalytics_FactoryCreate = PaymentContentPageAnalytics_Factory.create(this.provideDclOnBoardAnalyticsHelperProvider);
            this.paymentContentPageAnalyticsProvider = paymentContentPageAnalytics_FactoryCreate;
            this.paymentRichTextScreenViewModelProvider = PaymentRichTextScreenViewModel_Factory.create(this.paymentMethodRepositoryProvider, paymentContentPageAnalytics_FactoryCreate, this.provideResourcesProvider);
            this.paymentMethodFAQViewModelProvider = PaymentMethodFAQViewModel_Factory.create(this.paymentMethodRepositoryProvider, this.provideOnBoardDclRouterProvider, this.paymentContentPageAnalyticsProvider, this.provideResourcesProvider);
            this.paymentMethodModifyViewModelProvider = PaymentMethodModifyViewModel_Factory.create(this.paymentMethodRepositoryProvider);
        }

        @Override // com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponent
        public PaymentMethodSettings providePaymentMethodSettings() {
            return new PaymentMethodSettings((RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig()), (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationConfiguration()));
        }

        @Override // com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponent
        public void inject(PaymentMethodActivity paymentMethodActivity) {
            injectPaymentMethodActivity(paymentMethodActivity);
        }

        @Override // com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponent
        public void inject(PaymentMethodFragment paymentMethodFragment) {
            injectPaymentMethodFragment(paymentMethodFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponent
        public void inject(PaymentRichTextScreenFragment paymentRichTextScreenFragment) {
            injectPaymentRichTextScreenFragment(paymentRichTextScreenFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponent
        public void inject(PaymentMethodFAQFragment paymentMethodFAQFragment) {
            injectPaymentMethodFAQFragment(paymentMethodFAQFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponent
        public void inject(PaymentMethodModifyFragment paymentMethodModifyFragment) {
            injectPaymentMethodModifyFragment(paymentMethodModifyFragment);
        }

        private PaymentMethodActivity injectPaymentMethodActivity(PaymentMethodActivity instance) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            PaymentMethodActivity_MembersInjector.injectViewModelFactory(instance, dclPaymentMethodViewModelFactory());
            return instance;
        }

        private PaymentMethodFragment injectPaymentMethodFragment(PaymentMethodFragment instance2) {
            DclFragment_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance2, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance2, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            PaymentMethodFragment_MembersInjector.injectViewModelFactory(instance2, dclPaymentMethodViewModelFactory());
            return instance2;
        }

        private PaymentRichTextScreenFragment injectPaymentRichTextScreenFragment(PaymentRichTextScreenFragment instance3) {
            DclFragment_MembersInjector.injectBannerHelper(instance3, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance3, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance3, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance3, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance3, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            PaymentRichTextScreenFragment_MembersInjector.injectViewModelFactory(instance3, dclPaymentMethodViewModelFactory());
            return instance3;
        }

        private PaymentMethodFAQFragment injectPaymentMethodFAQFragment(PaymentMethodFAQFragment instance4) {
            DclFragment_MembersInjector.injectBannerHelper(instance4, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance4, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance4, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance4, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance4, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            PaymentMethodFAQFragment_MembersInjector.injectViewModelFactory(instance4, dclPaymentMethodViewModelFactory());
            return instance4;
        }

        private PaymentMethodModifyFragment injectPaymentMethodModifyFragment(PaymentMethodModifyFragment instance5) {
            DclFragment_MembersInjector.injectBannerHelper(instance5, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance5, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance5, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance5, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance5, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            PaymentMethodModifyFragment_MembersInjector.injectViewModelFactory(instance5, dclPaymentMethodViewModelFactory());
            return instance5;
        }

        private static final class ProvideAssemblyServiceApiClientProvider implements Provider<AssemblyServiceApiClient> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAssemblyServiceApiClientProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AssemblyServiceApiClient m1458get() {
                return (AssemblyServiceApiClient) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAssemblyServiceApiClient());
            }
        }

        private static final class ProvideDclApplicationGlobalActionListenerProvider implements Provider<DclApplicationGlobalActionListener> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclApplicationGlobalActionListenerProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclApplicationGlobalActionListener m1459get() {
                return (DclApplicationGlobalActionListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclApplicationGlobalActionListener());
            }
        }

        private static final class ProvideOnBoardDclRouterProvider implements Provider<OnBoardDclRouter> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideOnBoardDclRouterProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public OnBoardDclRouter m1461get() {
                return (OnBoardDclRouter) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideOnBoardDclRouter());
            }
        }

        private static final class ProvideResourcesProviderProvider implements Provider<ResourceProvider> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideResourcesProviderProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ResourceProvider m1462get() {
                return (ResourceProvider) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideResourcesProvider());
            }
        }

        private static final class ProvideDclOnBoardAnalyticsHelperProvider implements Provider<DclOnBoardAnalyticsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclOnBoardAnalyticsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclOnBoardAnalyticsHelper m1460get() {
                return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
            }
        }
    }
}
