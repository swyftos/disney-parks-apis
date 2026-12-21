package com.go.disney.disneycruise.onboard.childpermission.di;

import android.app.Application;
import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalytics;
import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalytics_Factory;
import com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionPDFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionPDFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionsActivity;
import com.go.disney.disneycruise.onboard.childpermission.ui.ChildPrivacyDisclosureActivity;
import com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionToggleFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionToggleFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPrivacyDisclosureFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPrivacyDisclosureFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModelFactory;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModelFactory_Factory;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionViewModelFactory;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionViewModelFactory_Factory;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.PrivacyDisclosureViewModelFactory;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.PrivacyDisclosureViewModelFactory_Factory;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerChildPermissionsComponent {
    private DaggerChildPermissionsComponent() {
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

        public ChildPermissionsComponent build() {
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new ChildPermissionsComponentImpl(this.dclOnBoardCommonsComponent);
        }
    }

    private static final class ChildPermissionsComponentImpl implements ChildPermissionsComponent {
        Provider<ChildPermissionAnalytics> childPermissionAnalyticsProvider;
        Provider<ChildPermissionToggleViewModelFactory> childPermissionToggleViewModelFactoryProvider;
        Provider<ChildPermissionViewModelFactory> childPermissionViewModelFactoryProvider;
        private final ChildPermissionsComponentImpl childPermissionsComponentImpl = this;
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        Provider<PrivacyDisclosureViewModelFactory> privacyDisclosureViewModelFactoryProvider;
        Provider<AcceptanceServiceManager> provideAcceptanceServiceManagerProvider;
        Provider<Application> provideApplicationProvider;
        Provider<ChildPermissionManager> provideChildPermissionManagerProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<GuestData> provideGuestDataProvider;

        ChildPermissionsComponentImpl(DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponentParam;
            initialize(dclOnBoardCommonsComponentParam);
        }

        private void initialize(final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.provideApplicationProvider = new ProvideApplicationProvider(dclOnBoardCommonsComponentParam);
            this.provideGuestDataProvider = new ProvideGuestDataProvider(dclOnBoardCommonsComponentParam);
            this.provideAcceptanceServiceManagerProvider = new ProvideAcceptanceServiceManagerProvider(dclOnBoardCommonsComponentParam);
            ProvideDclOnBoardAnalyticsHelperProvider provideDclOnBoardAnalyticsHelperProvider = new ProvideDclOnBoardAnalyticsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideDclOnBoardAnalyticsHelperProvider = provideDclOnBoardAnalyticsHelperProvider;
            ChildPermissionAnalytics_Factory childPermissionAnalytics_FactoryCreate = ChildPermissionAnalytics_Factory.create(provideDclOnBoardAnalyticsHelperProvider);
            this.childPermissionAnalyticsProvider = childPermissionAnalytics_FactoryCreate;
            this.childPermissionViewModelFactoryProvider = DoubleCheck.provider(ChildPermissionViewModelFactory_Factory.create(this.provideApplicationProvider, this.provideGuestDataProvider, this.provideAcceptanceServiceManagerProvider, childPermissionAnalytics_FactoryCreate));
            ProvideChildPermissionManagerProvider provideChildPermissionManagerProvider = new ProvideChildPermissionManagerProvider(dclOnBoardCommonsComponentParam);
            this.provideChildPermissionManagerProvider = provideChildPermissionManagerProvider;
            this.childPermissionToggleViewModelFactoryProvider = DoubleCheck.provider(ChildPermissionToggleViewModelFactory_Factory.create(provideChildPermissionManagerProvider, this.childPermissionAnalyticsProvider));
            this.privacyDisclosureViewModelFactoryProvider = DoubleCheck.provider(PrivacyDisclosureViewModelFactory_Factory.create(this.childPermissionAnalyticsProvider));
        }

        @Override // com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsComponent
        public void inject(ChildPermissionsActivity childPermissionsActivity) {
            injectChildPermissionsActivity(childPermissionsActivity);
        }

        @Override // com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsComponent
        public void inject(ChildPermissionPDFragment childPermissionPDFragment) {
            injectChildPermissionPDFragment(childPermissionPDFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsComponent
        public void inject(ChildPermissionToggleFragment childPermissionToggleFragment) {
            injectChildPermissionToggleFragment(childPermissionToggleFragment);
        }

        @Override // com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsComponent
        public void inject(ChildPrivacyDisclosureActivity childPrivacyDisclosureActivity) {
            injectChildPrivacyDisclosureActivity(childPrivacyDisclosureActivity);
        }

        @Override // com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsComponent
        public void inject(ChildPrivacyDisclosureFragment childPrivacyDisclosureFragment) {
            injectChildPrivacyDisclosureFragment(childPrivacyDisclosureFragment);
        }

        private ChildPermissionsActivity injectChildPermissionsActivity(ChildPermissionsActivity instance) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            return instance;
        }

        private ChildPermissionPDFragment injectChildPermissionPDFragment(ChildPermissionPDFragment instance2) {
            DclFragment_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance2, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance2, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            ChildPermissionPDFragment_MembersInjector.injectChildPermissionViewModelFactory(instance2, (ChildPermissionViewModelFactory) this.childPermissionViewModelFactoryProvider.get());
            return instance2;
        }

        private ChildPermissionToggleFragment injectChildPermissionToggleFragment(ChildPermissionToggleFragment instance3) {
            DclFragment_MembersInjector.injectBannerHelper(instance3, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance3, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance3, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance3, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance3, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            ChildPermissionToggleFragment_MembersInjector.injectChildPermissionToggleViewModelFactory(instance3, (ChildPermissionToggleViewModelFactory) this.childPermissionToggleViewModelFactoryProvider.get());
            return instance3;
        }

        private ChildPrivacyDisclosureActivity injectChildPrivacyDisclosureActivity(ChildPrivacyDisclosureActivity instance4) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance4, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            return instance4;
        }

        private ChildPrivacyDisclosureFragment injectChildPrivacyDisclosureFragment(ChildPrivacyDisclosureFragment instance5) {
            DclFragment_MembersInjector.injectBannerHelper(instance5, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance5, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance5, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance5, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance5, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            ChildPrivacyDisclosureFragment_MembersInjector.injectPrivacyDisclosureViewModelFactory(instance5, (PrivacyDisclosureViewModelFactory) this.privacyDisclosureViewModelFactoryProvider.get());
            return instance5;
        }

        private static final class ProvideApplicationProvider implements Provider<Application> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public Application m1172get() {
                return (Application) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplication());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGuestDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GuestData m1175get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData());
            }
        }

        private static final class ProvideAcceptanceServiceManagerProvider implements Provider<AcceptanceServiceManager> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAcceptanceServiceManagerProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AcceptanceServiceManager m1171get() {
                return (AcceptanceServiceManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAcceptanceServiceManager());
            }
        }

        private static final class ProvideDclOnBoardAnalyticsHelperProvider implements Provider<DclOnBoardAnalyticsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclOnBoardAnalyticsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclOnBoardAnalyticsHelper m1174get() {
                return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
            }
        }

        private static final class ProvideChildPermissionManagerProvider implements Provider<ChildPermissionManager> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideChildPermissionManagerProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ChildPermissionManager m1173get() {
                return (ChildPermissionManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideChildPermissionManager());
            }
        }
    }
}
