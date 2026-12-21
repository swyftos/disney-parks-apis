package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesChatSettings;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideVirtualGuestServicesManagerFactory implements Factory<VirtualGuestServicesManager> {
    private final Provider<AssemblyServiceApiClient> clientProvider;
    private final Provider<GuestData> guestDataProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<VirtualGuestServicesChatSettings> virtualGuestServicesChatSettingsProvider;

    private DclOnBoardCommonsModule_ProvideVirtualGuestServicesManagerFactory(DclOnBoardCommonsModule module, Provider<GuestData> guestDataProvider, Provider<AssemblyServiceApiClient> clientProvider, Provider<VirtualGuestServicesChatSettings> virtualGuestServicesChatSettingsProvider) {
        this.module = module;
        this.guestDataProvider = guestDataProvider;
        this.clientProvider = clientProvider;
        this.virtualGuestServicesChatSettingsProvider = virtualGuestServicesChatSettingsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualGuestServicesManager m1406get() {
        return provideVirtualGuestServicesManager(this.module, (GuestData) this.guestDataProvider.get(), (AssemblyServiceApiClient) this.clientProvider.get(), (VirtualGuestServicesChatSettings) this.virtualGuestServicesChatSettingsProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideVirtualGuestServicesManagerFactory create(DclOnBoardCommonsModule module, Provider<GuestData> guestDataProvider, Provider<AssemblyServiceApiClient> clientProvider, Provider<VirtualGuestServicesChatSettings> virtualGuestServicesChatSettingsProvider) {
        return new DclOnBoardCommonsModule_ProvideVirtualGuestServicesManagerFactory(module, guestDataProvider, clientProvider, virtualGuestServicesChatSettingsProvider);
    }

    public static VirtualGuestServicesManager provideVirtualGuestServicesManager(DclOnBoardCommonsModule instance, GuestData guestData, AssemblyServiceApiClient client, VirtualGuestServicesChatSettings virtualGuestServicesChatSettings) {
        return (VirtualGuestServicesManager) Preconditions.checkNotNullFromProvides(instance.provideVirtualGuestServicesManager(guestData, client, virtualGuestServicesChatSettings));
    }
}
