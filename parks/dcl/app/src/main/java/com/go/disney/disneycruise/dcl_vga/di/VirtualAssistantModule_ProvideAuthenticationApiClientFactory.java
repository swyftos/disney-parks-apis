package com.go.disney.disneycruise.dcl_vga.di;

import com.go.disney.disneycruise.dcl_vga.data.remote.VirtualAssistantAuthenticationApiClient;
import com.go.disney.disneycruise.dcl_vga.data.remote.VirtualAssistantAuthenticationApiService;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualAssistantModule_ProvideAuthenticationApiClientFactory implements Factory<VirtualAssistantAuthenticationApiClient> {
    public static VirtualAssistantAuthenticationApiClient provideAuthenticationApiClient(VirtualAssistantModule virtualAssistantModule, VirtualAssistantAuthenticationApiService virtualAssistantAuthenticationApiService, RemoteConfig remoteConfig) {
        return (VirtualAssistantAuthenticationApiClient) Preconditions.checkNotNullFromProvides(virtualAssistantModule.provideAuthenticationApiClient(virtualAssistantAuthenticationApiService, remoteConfig));
    }
}
