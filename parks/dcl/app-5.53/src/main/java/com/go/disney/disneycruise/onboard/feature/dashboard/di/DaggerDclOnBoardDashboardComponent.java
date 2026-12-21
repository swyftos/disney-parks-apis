package com.go.disney.disneycruise.onboard.feature.dashboard.di;

import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.feature.dashboard.data.DashboardRepository;
import com.go.disney.disneycruise.onboard.feature.dashboard.data.MusterDrillContentDataManager;
import com.go.disney.disneycruise.onboard.feature.dashboard.data.MusterDrillContentDataManager_Factory;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclOnBoardDashboardComponent {
    private DaggerDclOnBoardDashboardComponent() {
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

        public DclOnBoardDashboardComponent build() {
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new DclOnBoardDashboardComponentImpl(this.dclOnBoardCommonsComponent);
        }
    }

    private static final class DclOnBoardDashboardComponentImpl implements DclOnBoardDashboardComponent {
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private final DclOnBoardDashboardComponentImpl dclOnBoardDashboardComponentImpl = this;
        Provider<MusterDrillContentDataManager> musterDrillContentDataManagerProvider;
        Provider<ResourceProvider> provideResourcesProvider;

        DclOnBoardDashboardComponentImpl(DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponentParam;
            initialize(dclOnBoardCommonsComponentParam);
        }

        private void initialize(final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            ProvideResourcesProviderProvider provideResourcesProviderProvider = new ProvideResourcesProviderProvider(dclOnBoardCommonsComponentParam);
            this.provideResourcesProvider = provideResourcesProviderProvider;
            this.musterDrillContentDataManagerProvider = DoubleCheck.provider(MusterDrillContentDataManager_Factory.create(provideResourcesProviderProvider));
        }

        @Override // com.go.disney.disneycruise.onboard.feature.dashboard.di.DclOnBoardDashboardComponent
        public DashboardRepository provideDashboardRepository() {
            return new DashboardRepository((RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig()));
        }

        @Override // com.go.disney.disneycruise.onboard.feature.dashboard.di.DclOnBoardDashboardComponent
        public RemoteConfig provideRemoteConfig() {
            return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
        }

        @Override // com.go.disney.disneycruise.onboard.feature.dashboard.di.DclOnBoardDashboardComponent
        public MusterDrillContentDataManager provideMusterDrillContentDataManager() {
            return (MusterDrillContentDataManager) this.musterDrillContentDataManagerProvider.get();
        }

        private static final class ProvideResourcesProviderProvider implements Provider<ResourceProvider> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideResourcesProviderProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ResourceProvider m1432get() {
                return (ResourceProvider) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideResourcesProvider());
            }
        }
    }
}
