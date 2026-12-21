package com.go.disney.disneycruise.onboard.eservices.di;

import android.content.Context;
import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.eservices.analytics.EservicesMetricsAnalytics;
import com.go.disney.disneycruise.onboard.eservices.cache.RoomServiceSettings;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceTakeoverRepository;
import com.go.disney.disneycruise.onboard.eservices.ui.RoomServiceTakeoverFragment;
import com.go.disney.disneycruise.onboard.eservices.ui.RoomServiceTakeoverFragment_MembersInjector;
import com.go.disney.disneycruise.onboard.eservices.ui.viewmodel.RoomServiceTakeoverViewModelFactory;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclOnboardEServicesComponent {
    private DaggerDclOnboardEServicesComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private DclOnboardEServicesModule dclOnboardEServicesModule;

        private Builder() {
        }

        public Builder dclOnboardEServicesModule(DclOnboardEServicesModule dclOnboardEServicesModule) {
            this.dclOnboardEServicesModule = (DclOnboardEServicesModule) Preconditions.checkNotNull(dclOnboardEServicesModule);
            return this;
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public DclOnboardEServicesComponent build() {
            if (this.dclOnboardEServicesModule == null) {
                this.dclOnboardEServicesModule = new DclOnboardEServicesModule();
            }
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new DclOnboardEServicesComponentImpl(this.dclOnboardEServicesModule, this.dclOnBoardCommonsComponent);
        }
    }

    private static final class DclOnboardEServicesComponentImpl implements DclOnboardEServicesComponent {
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private final DclOnboardEServicesComponentImpl dclOnboardEServicesComponentImpl = this;
        private final DclOnboardEServicesModule dclOnboardEServicesModule;
        Provider<Context> provideApplicationContextProvider;
        Provider<GuestData> provideGuestDataProvider;
        Provider<RemoteConfig> provideRemoteConfigProvider;
        Provider<RoomServiceRepository> provideRoomServiceRepositoryProvider;
        Provider<RoomServiceTakeoverRepository> provideRoomServiceTakeOverRepositoryProvider;
        Provider<RoomServiceSettings> provideRoomServicesCacheProvider;

        DclOnboardEServicesComponentImpl(DclOnboardEServicesModule dclOnboardEServicesModule, DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnboardEServicesModule = dclOnboardEServicesModule;
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            initialize(dclOnboardEServicesModule, dclOnBoardCommonsComponent);
        }

        RoomServiceTakeoverViewModelFactory roomServiceTakeoverViewModelFactory() {
            return DclOnboardEServicesModule_ProvideRoomServiceTakeOverViewModelFactoryFactory.provideRoomServiceTakeOverViewModelFactory(this.dclOnboardEServicesModule, (RoomServiceTakeoverRepository) this.provideRoomServiceTakeOverRepositoryProvider.get(), provideEservicesMetricsAnalytics());
        }

        private void initialize(DclOnboardEServicesModule dclOnboardEServicesModule, DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            ProvideApplicationContextProvider provideApplicationContextProvider = new ProvideApplicationContextProvider(dclOnBoardCommonsComponent);
            this.provideApplicationContextProvider = provideApplicationContextProvider;
            this.provideRoomServicesCacheProvider = DoubleCheck.provider(DclOnboardEServicesModule_ProvideRoomServicesCacheFactory.create(dclOnboardEServicesModule, provideApplicationContextProvider));
            this.provideRemoteConfigProvider = new ProvideRemoteConfigProvider(dclOnBoardCommonsComponent);
            ProvideGuestDataProvider provideGuestDataProvider = new ProvideGuestDataProvider(dclOnBoardCommonsComponent);
            this.provideGuestDataProvider = provideGuestDataProvider;
            this.provideRoomServiceRepositoryProvider = DoubleCheck.provider(DclOnboardEServicesModule_ProvideRoomServiceRepositoryFactory.create(dclOnboardEServicesModule, this.provideRemoteConfigProvider, provideGuestDataProvider));
            this.provideRoomServiceTakeOverRepositoryProvider = DoubleCheck.provider(DclOnboardEServicesModule_ProvideRoomServiceTakeOverRepositoryFactory.create(dclOnboardEServicesModule, this.provideRemoteConfigProvider, this.provideRoomServicesCacheProvider));
        }

        @Override // com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesComponent
        public RoomServiceSettings provideRoomServicesCache() {
            return (RoomServiceSettings) this.provideRoomServicesCacheProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesComponent
        public RoomServiceRepository provideRoomServiceRepository() {
            return (RoomServiceRepository) this.provideRoomServiceRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesComponent
        public EservicesMetricsAnalytics provideEservicesMetricsAnalytics() {
            return DclOnboardEServicesModule_EservicesMetricsAnalyticsFactory.eservicesMetricsAnalytics(this.dclOnboardEServicesModule, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
        }

        @Override // com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesComponent
        public void inject(RoomServiceTakeoverFragment roomServiceTakeoverFragment) {
            injectRoomServiceTakeoverFragment(roomServiceTakeoverFragment);
        }

        private RoomServiceTakeoverFragment injectRoomServiceTakeoverFragment(RoomServiceTakeoverFragment roomServiceTakeoverFragment) {
            DclFragment_MembersInjector.injectBannerHelper(roomServiceTakeoverFragment, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(roomServiceTakeoverFragment, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(roomServiceTakeoverFragment, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(roomServiceTakeoverFragment, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(roomServiceTakeoverFragment, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            RoomServiceTakeoverFragment_MembersInjector.injectViewModelFactory(roomServiceTakeoverFragment, roomServiceTakeoverViewModelFactory());
            return roomServiceTakeoverFragment;
        }

        private static final class ProvideApplicationContextProvider implements Provider<Context> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationContextProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public Context m1418get() {
                return (Context) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationContext());
            }
        }

        private static final class ProvideRemoteConfigProvider implements Provider<RemoteConfig> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRemoteConfigProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RemoteConfig m1420get() {
                return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGuestDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GuestData m1419get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData());
            }
        }
    }
}
