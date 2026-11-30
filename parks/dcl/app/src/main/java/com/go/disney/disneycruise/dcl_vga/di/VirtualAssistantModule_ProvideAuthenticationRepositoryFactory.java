package com.go.disney.disneycruise.dcl_vga.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.dcl_vga.data.local.VirtualAssistantPreferences;
import com.go.disney.disneycruise.dcl_vga.data.mappers.VirtualAssistantAuthenticationRequestMapper;
import com.go.disney.disneycruise.dcl_vga.data.remote.VirtualAssistantAuthenticationApiClient;
import com.go.disney.disneycruise.dcl_vga.domain.VirtualAssistantRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualAssistantModule_ProvideAuthenticationRepositoryFactory implements Factory<VirtualAssistantRepository> {
    public static VirtualAssistantRepository provideAuthenticationRepository(VirtualAssistantModule virtualAssistantModule, VirtualAssistantAuthenticationApiClient virtualAssistantAuthenticationApiClient, VirtualAssistantPreferences virtualAssistantPreferences, GuestData guestData, VoyageShipData voyageShipData, ParkAppConfiguration parkAppConfiguration, VirtualAssistantAuthenticationRequestMapper virtualAssistantAuthenticationRequestMapper, RemoteConfig remoteConfig) {
        return (VirtualAssistantRepository) Preconditions.checkNotNullFromProvides(virtualAssistantModule.provideAuthenticationRepository(virtualAssistantAuthenticationApiClient, virtualAssistantPreferences, guestData, voyageShipData, parkAppConfiguration, virtualAssistantAuthenticationRequestMapper, remoteConfig));
    }
}
