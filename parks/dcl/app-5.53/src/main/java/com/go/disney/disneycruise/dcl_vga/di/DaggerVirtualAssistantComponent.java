package com.go.disney.disneycruise.dcl_vga.di;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.dcl_vga.analytics.VirtualAssistantAnalyticsManager;
import com.go.disney.disneycruise.dcl_vga.data.local.VirtualAssistantPreferences;
import com.go.disney.disneycruise.dcl_vga.data.mappers.VirtualAssistantAuthenticationRequestMapper;
import com.go.disney.disneycruise.dcl_vga.data.remote.VirtualAssistantAuthenticationApiClient;
import com.go.disney.disneycruise.dcl_vga.data.remote.VirtualAssistantAuthenticationApiService;
import com.go.disney.disneycruise.dcl_vga.domain.UjetCustomDataMapper;
import com.go.disney.disneycruise.dcl_vga.domain.VirtualAssistantRepository;
import com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManager;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.data.config.remote.ConfigApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.DclSettings;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerVirtualAssistantComponent {
    private DaggerVirtualAssistantComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclCommonsComponent dclCommonsComponent;
        private VirtualAssistantModule virtualAssistantModule;

        private Builder() {
        }

        public Builder virtualAssistantModule(VirtualAssistantModule virtualAssistantModule) {
            this.virtualAssistantModule = (VirtualAssistantModule) Preconditions.checkNotNull(virtualAssistantModule);
            return this;
        }

        public Builder dclCommonsComponent(DclCommonsComponent dclCommonsComponent) {
            this.dclCommonsComponent = (DclCommonsComponent) Preconditions.checkNotNull(dclCommonsComponent);
            return this;
        }

        public VirtualAssistantComponent build() {
            Preconditions.checkBuilderRequirement(this.virtualAssistantModule, VirtualAssistantModule.class);
            Preconditions.checkBuilderRequirement(this.dclCommonsComponent, DclCommonsComponent.class);
            return new VirtualAssistantComponentImpl(this.virtualAssistantModule, this.dclCommonsComponent);
        }
    }

    private static final class VirtualAssistantComponentImpl implements VirtualAssistantComponent {
        private final DclCommonsComponent dclCommonsComponent;
        private final VirtualAssistantComponentImpl virtualAssistantComponentImpl = this;
        private final VirtualAssistantModule virtualAssistantModule;

        VirtualAssistantComponentImpl(VirtualAssistantModule virtualAssistantModule, DclCommonsComponent dclCommonsComponent) {
            this.virtualAssistantModule = virtualAssistantModule;
            this.dclCommonsComponent = dclCommonsComponent;
        }

        ConfigApiClient configApiClient() {
            return new ConfigApiClient((GtmConfig) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideGtmConfig()), (RetrofitHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideRetrofitHelper()));
        }

        RemoteConfig remoteConfig() {
            return new RemoteConfig(configApiClient(), (DclSettings) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideDclSettings()), (Context) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideApplicationContext()), (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideApplicationConfiguration()), (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideAppMetricsHelper()), (NetworkPreferences) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideNetworkPreferences()));
        }

        VirtualAssistantAuthenticationApiService virtualAssistantAuthenticationApiService() {
            return VirtualAssistantModule_ProvideAuthenticationApiServiceFactory.provideAuthenticationApiService(this.virtualAssistantModule, (RetrofitHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideRetrofitHelper()), remoteConfig());
        }

        VirtualAssistantAuthenticationApiClient virtualAssistantAuthenticationApiClient() {
            return VirtualAssistantModule_ProvideAuthenticationApiClientFactory.provideAuthenticationApiClient(this.virtualAssistantModule, virtualAssistantAuthenticationApiService(), remoteConfig());
        }

        VirtualAssistantPreferences virtualAssistantPreferences() {
            return new VirtualAssistantPreferences(VirtualAssistantModule_ProvideVirtualAssistantPreferencesFactory.provideVirtualAssistantPreferences(this.virtualAssistantModule));
        }

        VirtualAssistantAuthenticationRequestMapper virtualAssistantAuthenticationRequestMapper() {
            VirtualAssistantModule virtualAssistantModule = this.virtualAssistantModule;
            return VirtualAssistantModule_ProvideVirtualAssistantAuthenticationRequestMapperFactory.provideVirtualAssistantAuthenticationRequestMapper(virtualAssistantModule, VirtualAssistantModule_ProvideGsonFactory.provideGson(virtualAssistantModule));
        }

        VirtualAssistantRepository virtualAssistantRepository() {
            return VirtualAssistantModule_ProvideAuthenticationRepositoryFactory.provideAuthenticationRepository(this.virtualAssistantModule, virtualAssistantAuthenticationApiClient(), virtualAssistantPreferences(), (GuestData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideGuestData()), (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideVoyageShipData()), (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideApplicationConfiguration()), virtualAssistantAuthenticationRequestMapper(), remoteConfig());
        }

        VirtualAssistantAnalyticsManager virtualAssistantAnalyticsManager() {
            return VirtualAssistantModule_ProvideVirtualAssistantAnalyticsManagerFactory.provideVirtualAssistantAnalyticsManager(this.virtualAssistantModule, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideAppMetricsHelper()));
        }

        UjetCustomDataMapper ujetCustomDataMapper() {
            return VirtualAssistantModule_ProvideUjetCustomDataManagerFactory.provideUjetCustomDataManager(this.virtualAssistantModule, (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclCommonsComponent.provideApplicationConfiguration()), virtualAssistantRepository(), remoteConfig());
        }

        @Override // com.go.disney.disneycruise.dcl_vga.di.VirtualAssistantComponent
        public VirtualAssistantManager provideVirtualAssistantManager() {
            VirtualAssistantModule virtualAssistantModule = this.virtualAssistantModule;
            return VirtualAssistantModule_ProvideVirtualAssistantManagerFactory.provideVirtualAssistantManager(virtualAssistantModule, VirtualAssistantModule_ProvideUjetSDKWrapperFactory.provideUjetSDKWrapper(virtualAssistantModule), virtualAssistantRepository(), remoteConfig(), virtualAssistantAnalyticsManager(), ujetCustomDataMapper());
        }
    }
}
