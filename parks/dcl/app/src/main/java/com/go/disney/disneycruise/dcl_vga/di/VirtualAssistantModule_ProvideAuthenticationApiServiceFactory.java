package com.go.disney.disneycruise.dcl_vga.di;

import com.go.disney.disneycruise.dcl_vga.data.remote.VirtualAssistantAuthenticationApiService;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualAssistantModule_ProvideAuthenticationApiServiceFactory implements Factory<VirtualAssistantAuthenticationApiService> {
    public static VirtualAssistantAuthenticationApiService provideAuthenticationApiService(VirtualAssistantModule virtualAssistantModule, RetrofitHelper retrofitHelper, RemoteConfig remoteConfig) {
        return (VirtualAssistantAuthenticationApiService) Preconditions.checkNotNullFromProvides(virtualAssistantModule.provideAuthenticationApiService(retrofitHelper, remoteConfig));
    }
}
