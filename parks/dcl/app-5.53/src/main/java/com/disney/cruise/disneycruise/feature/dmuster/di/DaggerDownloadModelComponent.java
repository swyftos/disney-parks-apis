package com.disney.cruise.disneycruise.feature.dmuster.di;

import androidx.work.ListenableWorker;
import com.disney.cruise.disneycruise.feature.dmuster.DownloadModelNewRelicHandler;
import com.disney.cruise.disneycruise.feature.dmuster.DownloadModelNewRelicHandler_Factory;
import com.disney.cruise.disneycruise.feature.dmuster.workers.DownloadModelWorker;
import com.disney.cruise.disneycruise.feature.dmuster.workers.DownloadModelWorker_Factory_Factory;
import com.disney.cruise.disneycruise.feature.dmuster.workers.factories.DownloadModelFactory;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.factories.ListenableWorkerFactory;
import com.go.disney.disneycruise.onboard.data.muster.DownloadModelManager;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.google.common.collect.ImmutableMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DaggerDownloadModelComponent {
    private DaggerDownloadModelComponent() {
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

        public DownloadModelComponent build() {
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new DownloadModelComponentImpl(this.dclOnBoardCommonsComponent);
        }
    }

    private static final class DownloadModelComponentImpl implements DownloadModelComponent {
        private final DownloadModelComponentImpl downloadModelComponentImpl = this;
        Provider<DownloadModelNewRelicHandler> downloadModelNewRelicHandlerProvider;
        Provider<DownloadModelWorker.Factory> factoryProvider;
        Provider<AppMetricsHelper> provideAppMetricsHelperProvider;
        Provider<ParkAppConfiguration> provideApplicationConfigurationProvider;
        Provider<DownloadModelManager> provideDownloadModelManagerProvider;
        Provider<GuestData> provideGuestDataProvider;
        Provider<RemoteConfig> provideRemoteConfigProvider;

        DownloadModelComponentImpl(DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            initialize(dclOnBoardCommonsComponentParam);
        }

        Map<Class<? extends ListenableWorker>, javax.inject.Provider<ListenableWorkerFactory>> mapOfClassOfAndProviderOfListenableWorkerFactory() {
            return ImmutableMap.of(DownloadModelWorker.class, this.factoryProvider);
        }

        private void initialize(final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.provideDownloadModelManagerProvider = new ProvideDownloadModelManagerProvider(dclOnBoardCommonsComponentParam);
            ProvideAppMetricsHelperProvider provideAppMetricsHelperProvider = new ProvideAppMetricsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideAppMetricsHelperProvider = provideAppMetricsHelperProvider;
            this.downloadModelNewRelicHandlerProvider = DownloadModelNewRelicHandler_Factory.create(provideAppMetricsHelperProvider);
            this.provideRemoteConfigProvider = new ProvideRemoteConfigProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationConfigurationProvider = new ProvideApplicationConfigurationProvider(dclOnBoardCommonsComponentParam);
            ProvideGuestDataProvider provideGuestDataProvider = new ProvideGuestDataProvider(dclOnBoardCommonsComponentParam);
            this.provideGuestDataProvider = provideGuestDataProvider;
            this.factoryProvider = DownloadModelWorker_Factory_Factory.create(this.provideDownloadModelManagerProvider, this.downloadModelNewRelicHandlerProvider, this.provideRemoteConfigProvider, this.provideApplicationConfigurationProvider, provideGuestDataProvider);
        }

        @Override // com.disney.cruise.disneycruise.feature.dmuster.di.DownloadModelComponent
        public DownloadModelFactory provideDownloadModelFactory() {
            return new DownloadModelFactory(mapOfClassOfAndProviderOfListenableWorkerFactory());
        }

        private static final class ProvideDownloadModelManagerProvider implements Provider<DownloadModelManager> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDownloadModelManagerProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public DownloadModelManager get() {
                return (DownloadModelManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDownloadModelManager());
            }
        }

        private static final class ProvideAppMetricsHelperProvider implements Provider<AppMetricsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAppMetricsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public AppMetricsHelper get() {
                return (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper());
            }
        }

        private static final class ProvideRemoteConfigProvider implements Provider<RemoteConfig> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRemoteConfigProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public RemoteConfig get() {
                return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
            }
        }

        private static final class ProvideApplicationConfigurationProvider implements Provider<ParkAppConfiguration> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationConfigurationProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public ParkAppConfiguration get() {
                return (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationConfiguration());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGuestDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            @Override // javax.inject.Provider
            public GuestData get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData());
            }
        }
    }
}
