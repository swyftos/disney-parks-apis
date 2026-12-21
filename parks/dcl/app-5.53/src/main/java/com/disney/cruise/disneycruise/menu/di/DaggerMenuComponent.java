package com.disney.cruise.disneycruise.menu.di;

import android.app.Application;
import android.content.Context;
import com.disney.cruise.disneycruise.analytics.MenuLearnMoreAnalytics;
import com.disney.cruise.disneycruise.fragments.MenuLearnMoreFragment;
import com.disney.cruise.disneycruise.fragments.MenuLearnMoreFragment_MembersInjector;
import com.disney.cruise.disneycruise.repositories.MenuLearnMoreRepository;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModelFactory;
import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.local.MenuDatabase;
import com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DaggerMenuComponent {
    private DaggerMenuComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private MenuModule menuModule;

        private Builder() {
        }

        public Builder menuModule(MenuModule menuModule) {
            this.menuModule = (MenuModule) Preconditions.checkNotNull(menuModule);
            return this;
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public MenuComponent build() {
            if (this.menuModule == null) {
                this.menuModule = new MenuModule();
            }
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new MenuComponentImpl(this.menuModule, this.dclOnBoardCommonsComponent);
        }
    }

    private static final class MenuComponentImpl implements MenuComponent {
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private final MenuComponentImpl menuComponentImpl = this;
        Provider<Context> provideApplicationContextProvider;
        Provider<Application> provideApplicationProvider;
        Provider<AssemblyServiceApiClient> provideAssemblyServiceApiClientProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<DclRouter> provideDclRouterProvider;
        Provider<MenuDatabase> provideMenuDatabaseProvider;
        Provider<MenuLearnMoreAnalytics> provideMenuLearnMoreAnalyticsProvider;
        Provider<MenuLearnMoreDao> provideMenuLearnMoreDaoProvider;
        Provider<MenuLearnMoreRepository> provideMenuLearnMoreRepositoryProvider;
        Provider<MenuLearnMoreViewModelFactory> provideMenuLearnMoreViewModelFactoryProvider;
        Provider<ResourceProvider> provideResourcesProvider;

        MenuComponentImpl(MenuModule menuModuleParam, DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponentParam;
            initialize(menuModuleParam, dclOnBoardCommonsComponentParam);
        }

        private void initialize(final MenuModule menuModuleParam, final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.provideResourcesProvider = new ProvideResourcesProviderProvider(dclOnBoardCommonsComponentParam);
            ProvideApplicationContextProvider provideApplicationContextProvider = new ProvideApplicationContextProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationContextProvider = provideApplicationContextProvider;
            this.provideDclRouterProvider = DoubleCheck.provider((Provider) MenuModule_ProvideDclRouterFactory.create(menuModuleParam, provideApplicationContextProvider));
            this.provideAssemblyServiceApiClientProvider = new ProvideAssemblyServiceApiClientProvider(dclOnBoardCommonsComponentParam);
            ProvideApplicationProvider provideApplicationProvider = new ProvideApplicationProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationProvider = provideApplicationProvider;
            Provider<MenuDatabase> provider = DoubleCheck.provider((Provider) MenuModule_ProvideMenuDatabaseFactory.create(menuModuleParam, provideApplicationProvider));
            this.provideMenuDatabaseProvider = provider;
            Provider<MenuLearnMoreDao> provider2 = DoubleCheck.provider((Provider) MenuModule_ProvideMenuLearnMoreDaoFactory.create(menuModuleParam, provider));
            this.provideMenuLearnMoreDaoProvider = provider2;
            Provider<MenuLearnMoreRepository> provider3 = DoubleCheck.provider((Provider) MenuModule_ProvideMenuLearnMoreRepositoryFactory.create(menuModuleParam, this.provideAssemblyServiceApiClientProvider, provider2));
            this.provideMenuLearnMoreRepositoryProvider = provider3;
            this.provideMenuLearnMoreViewModelFactoryProvider = DoubleCheck.provider((Provider) MenuModule_ProvideMenuLearnMoreViewModelFactoryFactory.create(menuModuleParam, this.provideResourcesProvider, this.provideDclRouterProvider, provider3));
            ProvideDclOnBoardAnalyticsHelperProvider provideDclOnBoardAnalyticsHelperProvider = new ProvideDclOnBoardAnalyticsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideDclOnBoardAnalyticsHelperProvider = provideDclOnBoardAnalyticsHelperProvider;
            this.provideMenuLearnMoreAnalyticsProvider = DoubleCheck.provider((Provider) MenuModule_ProvideMenuLearnMoreAnalyticsFactory.create(menuModuleParam, provideDclOnBoardAnalyticsHelperProvider));
        }

        @Override // com.disney.cruise.disneycruise.menu.di.MenuComponent
        public MenuLearnMoreViewModelFactory provideMenuLearnMoreViewModelFactory() {
            return this.provideMenuLearnMoreViewModelFactoryProvider.get();
        }

        @Override // com.disney.cruise.disneycruise.menu.di.MenuComponent
        public MenuDatabase provideMenuDatabase() {
            return this.provideMenuDatabaseProvider.get();
        }

        @Override // com.disney.cruise.disneycruise.menu.di.MenuComponent
        public void inject(MenuLearnMoreFragment menuLearnMoreFragment) {
            injectMenuLearnMoreFragment(menuLearnMoreFragment);
        }

        private MenuLearnMoreFragment injectMenuLearnMoreFragment(MenuLearnMoreFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            MenuLearnMoreFragment_MembersInjector.injectMenuLearnMoreViewModelFactory(instance, this.provideMenuLearnMoreViewModelFactoryProvider.get());
            MenuLearnMoreFragment_MembersInjector.injectMenuLearnMoreAnalytics(instance, this.provideMenuLearnMoreAnalyticsProvider.get());
            return instance;
        }

        private static final class ProvideResourcesProviderProvider implements Provider<ResourceProvider> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideResourcesProviderProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public ResourceProvider get() {
                return (ResourceProvider) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideResourcesProvider());
            }
        }

        private static final class ProvideApplicationContextProvider implements Provider<Context> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationContextProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public Context get() {
                return (Context) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationContext());
            }
        }

        private static final class ProvideAssemblyServiceApiClientProvider implements Provider<AssemblyServiceApiClient> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAssemblyServiceApiClientProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public AssemblyServiceApiClient get() {
                return (AssemblyServiceApiClient) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAssemblyServiceApiClient());
            }
        }

        private static final class ProvideApplicationProvider implements Provider<Application> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public Application get() {
                return (Application) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplication());
            }
        }

        private static final class ProvideDclOnBoardAnalyticsHelperProvider implements Provider<DclOnBoardAnalyticsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclOnBoardAnalyticsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public DclOnBoardAnalyticsHelper get() {
                return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
            }
        }
    }
}
