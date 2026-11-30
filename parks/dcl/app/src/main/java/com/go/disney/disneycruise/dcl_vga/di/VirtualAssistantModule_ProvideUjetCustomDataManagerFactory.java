package com.go.disney.disneycruise.dcl_vga.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.dcl_vga.domain.UjetCustomDataMapper;
import com.go.disney.disneycruise.dcl_vga.domain.VirtualAssistantRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualAssistantModule_ProvideUjetCustomDataManagerFactory implements Factory<UjetCustomDataMapper> {
    public static UjetCustomDataMapper provideUjetCustomDataManager(VirtualAssistantModule virtualAssistantModule, ParkAppConfiguration parkAppConfiguration, VirtualAssistantRepository virtualAssistantRepository, RemoteConfig remoteConfig) {
        return (UjetCustomDataMapper) Preconditions.checkNotNullFromProvides(virtualAssistantModule.provideUjetCustomDataManager(parkAppConfiguration, virtualAssistantRepository, remoteConfig));
    }
}
