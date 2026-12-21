package com.disney.cruise.disneycruise.di.mble.component;

import android.app.Application;
import com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment;
import com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment_MembersInjector;
import com.disney.cruise.disneycruise.analytics.mble.MBleAnalytics;
import com.disney.cruise.disneycruise.analytics.mble.MBleAnalyticsBuilderOnAppLaunch;
import com.disney.cruise.disneycruise.di.mble.MBleAnalyticsModule;
import com.disney.cruise.disneycruise.di.mble.MBleAnalyticsModule_ProvideMBleAnalyticsFactory;
import com.disney.cruise.disneycruise.di.mble.MBleAnalyticsModule_ProvideMbleAnalyticsBuilderOnAppLaunchFactory;
import com.disney.cruise.disneycruise.di.mble.MBleNASApiClientModule;
import com.disney.cruise.disneycruise.di.mble.MBleNASRepositoryModule;
import com.disney.cruise.disneycruise.di.mble.MBleUsecaseModule;
import com.disney.cruise.disneycruise.di.mble.MBleUsecaseModule_ProvideGetMBleTemplate42UsecaseFactory;
import com.disney.cruise.disneycruise.repositories.mble.usecase.GetMBleTemplate42Usecase;
import com.disney.cruise.disneycruise.viewmodels.mble.MBleLandingViewModel;
import com.disney.cruise.disneycruise.viewmodels.mble.MBleLandingViewModel_Factory;
import com.disney.cruise.disneycruise.vmtm.MagicBLEEventLogger;
import com.disney.cruise.disneycruise.vmtm.MagicBLEEventLogger_Factory;
import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DaggerMbleUiComponent {
    private DaggerMbleUiComponent() {
    }

    public static MbleUiComponent.Builder builder() {
        return new Builder();
    }

    private static final class Builder implements MbleUiComponent.Builder {
        private DclCommonsComponent dclCommonsComponent;
        private MBleAnalyticsModule mBleAnalyticsModule;
        private MBleUsecaseModule mBleUsecaseModule;

        private Builder() {
        }

        @Override // com.disney.cruise.disneycruise.di.mble.component.MbleUiComponent.Builder
        public Builder provideDclCommonsComponent(DclCommonsComponent dclCommonsComponent) {
            this.dclCommonsComponent = (DclCommonsComponent) Preconditions.checkNotNull(dclCommonsComponent);
            return this;
        }

        @Override // com.disney.cruise.disneycruise.di.mble.component.MbleUiComponent.Builder
        @Deprecated
        public Builder provideMbleNASApiClientModule(MBleNASApiClientModule mBleNASApiClientModule) {
            Preconditions.checkNotNull(mBleNASApiClientModule);
            return this;
        }

        @Override // com.disney.cruise.disneycruise.di.mble.component.MbleUiComponent.Builder
        @Deprecated
        public Builder provideMBleNASRepositoryModule(MBleNASRepositoryModule mBleNASRepositoryModule) {
            Preconditions.checkNotNull(mBleNASRepositoryModule);
            return this;
        }

        @Override // com.disney.cruise.disneycruise.di.mble.component.MbleUiComponent.Builder
        public Builder provideMBleUsecaseModule(MBleUsecaseModule mBleUsecaseModule) {
            this.mBleUsecaseModule = (MBleUsecaseModule) Preconditions.checkNotNull(mBleUsecaseModule);
            return this;
        }

        @Override // com.disney.cruise.disneycruise.di.mble.component.MbleUiComponent.Builder
        public Builder provideMBleAnalyticsModule(MBleAnalyticsModule mBleAnalyticsModule) {
            this.mBleAnalyticsModule = (MBleAnalyticsModule) Preconditions.checkNotNull(mBleAnalyticsModule);
            return this;
        }

        @Override // com.disney.cruise.disneycruise.di.mble.component.MbleUiComponent.Builder
        public MbleUiComponent build() {
            Preconditions.checkBuilderRequirement(this.dclCommonsComponent, DclCommonsComponent.class);
            Preconditions.checkBuilderRequirement(this.mBleUsecaseModule, MBleUsecaseModule.class);
            Preconditions.checkBuilderRequirement(this.mBleAnalyticsModule, MBleAnalyticsModule.class);
            return new MbleUiComponentImpl(this.mBleUsecaseModule, this.mBleAnalyticsModule, this.dclCommonsComponent);
        }
    }

    private static final class MbleUiComponentImpl implements MbleUiComponent {
        private final DclCommonsComponent dclCommonsComponent;
        Provider<MBleLandingViewModel> mBleLandingViewModelProvider;
        Provider<MagicBLEEventLogger> magicBLEEventLoggerProvider;
        private final MbleUiComponentImpl mbleUiComponentImpl = this;
        Provider<AppMetricsHelper> provideAppMetricsHelperProvider;
        Provider<Application> provideApplicationProvider;
        Provider<GetMBleTemplate42Usecase> provideGetMBleTemplate42UsecaseProvider;
        Provider<MBleAnalytics> provideMBleAnalyticsProvider;
        Provider<MBleAnalyticsBuilderOnAppLaunch> provideMbleAnalyticsBuilderOnAppLaunchProvider;

        MbleUiComponentImpl(MBleUsecaseModule mBleUsecaseModuleParam, MBleAnalyticsModule mBleAnalyticsModuleParam, DclCommonsComponent dclCommonsComponentParam) {
            this.dclCommonsComponent = dclCommonsComponentParam;
            initialize(mBleUsecaseModuleParam, mBleAnalyticsModuleParam, dclCommonsComponentParam);
        }

        DclViewModelFactory<MBleLandingViewModel> dclViewModelFactoryOfMBleLandingViewModel() {
            return new DclViewModelFactory<>(DoubleCheck.lazy((Provider) this.mBleLandingViewModelProvider));
        }

        private void initialize(final MBleUsecaseModule mBleUsecaseModuleParam, final MBleAnalyticsModule mBleAnalyticsModuleParam, final DclCommonsComponent dclCommonsComponentParam) {
            this.provideApplicationProvider = new ProvideApplicationProvider(dclCommonsComponentParam);
            this.provideGetMBleTemplate42UsecaseProvider = DoubleCheck.provider((Provider) MBleUsecaseModule_ProvideGetMBleTemplate42UsecaseFactory.create(mBleUsecaseModuleParam));
            this.provideMBleAnalyticsProvider = DoubleCheck.provider((Provider) MBleAnalyticsModule_ProvideMBleAnalyticsFactory.create(mBleAnalyticsModuleParam));
            ProvideAppMetricsHelperProvider provideAppMetricsHelperProvider = new ProvideAppMetricsHelperProvider(dclCommonsComponentParam);
            this.provideAppMetricsHelperProvider = provideAppMetricsHelperProvider;
            MagicBLEEventLogger_Factory magicBLEEventLogger_FactoryCreate = MagicBLEEventLogger_Factory.create(provideAppMetricsHelperProvider);
            this.magicBLEEventLoggerProvider = magicBLEEventLogger_FactoryCreate;
            this.mBleLandingViewModelProvider = MBleLandingViewModel_Factory.create(this.provideApplicationProvider, this.provideGetMBleTemplate42UsecaseProvider, this.provideMBleAnalyticsProvider, magicBLEEventLogger_FactoryCreate);
            this.provideMbleAnalyticsBuilderOnAppLaunchProvider = DoubleCheck.provider((Provider) MBleAnalyticsModule_ProvideMbleAnalyticsBuilderOnAppLaunchFactory.create(mBleAnalyticsModuleParam));
        }

        @Override // com.disney.cruise.disneycruise.di.mble.component.MbleUiComponent
        public void inject(MBleLandingFragment activity) {
            injectMBleLandingFragment(activity);
        }

        @Override // com.disney.cruise.disneycruise.di.mble.component.MbleUiComponent
        public MBleAnalyticsBuilderOnAppLaunch getMBleAnalyticsBuilderOnAppLaunch() {
            return this.provideMbleAnalyticsBuilderOnAppLaunchProvider.get();
        }

        private MBleLandingFragment injectMBleLandingFragment(MBleLandingFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideAppMetricsHelper()));
            MBleLandingFragment_MembersInjector.injectFactory(instance, dclViewModelFactoryOfMBleLandingViewModel());
            return instance;
        }

        private static final class ProvideApplicationProvider implements Provider<Application> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideApplicationProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            @Override // javax.inject.Provider
            public Application get() {
                return (Application) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideApplication());
            }
        }

        private static final class ProvideAppMetricsHelperProvider implements Provider<AppMetricsHelper> {
            private final DclCommonsComponent dclCommonsComponent;

            ProvideAppMetricsHelperProvider(DclCommonsComponent dclCommonsComponent) {
                this.dclCommonsComponent = dclCommonsComponent;
            }

            @Override // javax.inject.Provider
            public AppMetricsHelper get() {
                return (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideAppMetricsHelper());
            }
        }
    }
}
