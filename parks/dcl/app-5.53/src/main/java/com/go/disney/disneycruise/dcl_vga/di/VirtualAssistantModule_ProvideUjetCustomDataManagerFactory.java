package com.go.disney.disneycruise.dcl_vga.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.dcl_vga.domain.UjetCustomDataMapper;
import com.go.disney.disneycruise.dcl_vga.domain.VirtualAssistantRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class VirtualAssistantModule_ProvideUjetCustomDataManagerFactory implements Factory<UjetCustomDataMapper> {
    public static UjetCustomDataMapper provideUjetCustomDataManager(VirtualAssistantModule virtualAssistantModule, ParkAppConfiguration parkAppConfiguration, VirtualAssistantRepository virtualAssistantRepository, RemoteConfig remoteConfig) {
        return (UjetCustomDataMapper) Preconditions.checkNotNullFromProvides(virtualAssistantModule.provideUjetCustomDataManager(parkAppConfiguration, virtualAssistantRepository, remoteConfig));
    }
}
