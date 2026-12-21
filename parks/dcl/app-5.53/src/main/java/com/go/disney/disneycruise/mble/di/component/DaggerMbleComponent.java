package com.go.disney.disneycruise.mble.di.component;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.mble.di.modules.MBleScenarioHandlerModule;
import com.go.disney.disneycruise.mble.di.modules.MBleScenarioHandlerModule_ProvideMbleScenarioHandlerFactory;
import com.go.disney.disneycruise.mble.scenariohandler.MBleScenarioHandlerInstance;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerMbleComponent {
    private DaggerMbleComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private MBleScenarioHandlerModule mBleScenarioHandlerModule;

        private Builder() {
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public MbleComponent build() {
            if (this.mBleScenarioHandlerModule == null) {
                this.mBleScenarioHandlerModule = new MBleScenarioHandlerModule();
            }
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new MbleComponentImpl(this.mBleScenarioHandlerModule, this.dclOnBoardCommonsComponent);
        }
    }

    private static final class MbleComponentImpl implements MbleComponent {
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private final MbleComponentImpl mbleComponentImpl = this;
        Provider<GuestData> provideGuestDataProvider;
        Provider<MBleScenarioHandlerInstance> provideMbleScenarioHandlerProvider;
        Provider<NetworkConnectionHelper> provideNetworkConnectionHelperProvider;
        Provider<RemoteConfig> provideRemoteConfigProvider;

        MbleComponentImpl(MBleScenarioHandlerModule mBleScenarioHandlerModuleParam, DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponentParam;
            initialize(mBleScenarioHandlerModuleParam, dclOnBoardCommonsComponentParam);
        }

        private void initialize(final MBleScenarioHandlerModule mBleScenarioHandlerModuleParam, final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.provideRemoteConfigProvider = new ProvideRemoteConfigProvider(dclOnBoardCommonsComponentParam);
            this.provideGuestDataProvider = new ProvideGuestDataProvider(dclOnBoardCommonsComponentParam);
            ProvideNetworkConnectionHelperProvider provideNetworkConnectionHelperProvider = new ProvideNetworkConnectionHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideNetworkConnectionHelperProvider = provideNetworkConnectionHelperProvider;
            this.provideMbleScenarioHandlerProvider = DoubleCheck.provider(MBleScenarioHandlerModule_ProvideMbleScenarioHandlerFactory.create(mBleScenarioHandlerModuleParam, this.provideRemoteConfigProvider, this.provideGuestDataProvider, provideNetworkConnectionHelperProvider));
        }

        @Override // com.go.disney.disneycruise.mble.di.component.MbleComponent
        public RemoteConfig getRemoteConfig() {
            return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
        }

        @Override // com.go.disney.disneycruise.mble.di.component.MbleComponent
        public MBleScenarioHandlerInstance getMbleScenarioHandler() {
            return (MBleScenarioHandlerInstance) this.provideMbleScenarioHandlerProvider.get();
        }

        private static final class ProvideRemoteConfigProvider implements Provider<RemoteConfig> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRemoteConfigProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RemoteConfig m1149get() {
                return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGuestDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GuestData m1147get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData());
            }
        }

        private static final class ProvideNetworkConnectionHelperProvider implements Provider<NetworkConnectionHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideNetworkConnectionHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public NetworkConnectionHelper m1148get() {
                return (NetworkConnectionHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNetworkConnectionHelper());
            }
        }
    }
}
