package com.go.disney.disneycruise.dcl_vga.di;

import com.go.disney.disneycruise.dcl_vga.data.mappers.VirtualAssistantAuthenticationRequestMapper;
import com.google.gson.Gson;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualAssistantModule_ProvideVirtualAssistantAuthenticationRequestMapperFactory implements Factory<VirtualAssistantAuthenticationRequestMapper> {
    public static VirtualAssistantAuthenticationRequestMapper provideVirtualAssistantAuthenticationRequestMapper(VirtualAssistantModule virtualAssistantModule, Gson gson) {
        return (VirtualAssistantAuthenticationRequestMapper) Preconditions.checkNotNullFromProvides(virtualAssistantModule.provideVirtualAssistantAuthenticationRequestMapper(gson));
    }
}
