package com.go.disney.disneycruise.dcl_vga.di;

import com.go.disney.disneycruise.dcl_vga.adapter.UjetSDKWrapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualAssistantModule_ProvideUjetSDKWrapperFactory implements Factory<UjetSDKWrapper> {
    public static UjetSDKWrapper provideUjetSDKWrapper(VirtualAssistantModule virtualAssistantModule) {
        return (UjetSDKWrapper) Preconditions.checkNotNullFromProvides(virtualAssistantModule.provideUjetSDKWrapper());
    }
}
