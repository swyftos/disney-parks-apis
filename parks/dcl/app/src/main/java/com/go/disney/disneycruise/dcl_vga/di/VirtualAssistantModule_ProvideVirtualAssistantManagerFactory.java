package com.go.disney.disneycruise.dcl_vga.di;

import com.go.disney.disneycruise.dcl_vga.adapter.UjetSDKWrapper;
import com.go.disney.disneycruise.dcl_vga.analytics.VirtualAssistantAnalyticsManager;
import com.go.disney.disneycruise.dcl_vga.domain.UjetCustomDataMapper;
import com.go.disney.disneycruise.dcl_vga.domain.VirtualAssistantRepository;
import com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManager;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualAssistantModule_ProvideVirtualAssistantManagerFactory implements Factory<VirtualAssistantManager> {
    public static VirtualAssistantManager provideVirtualAssistantManager(VirtualAssistantModule virtualAssistantModule, UjetSDKWrapper ujetSDKWrapper, VirtualAssistantRepository virtualAssistantRepository, RemoteConfig remoteConfig, VirtualAssistantAnalyticsManager virtualAssistantAnalyticsManager, UjetCustomDataMapper ujetCustomDataMapper) {
        return (VirtualAssistantManager) Preconditions.checkNotNullFromProvides(virtualAssistantModule.provideVirtualAssistantManager(ujetSDKWrapper, virtualAssistantRepository, remoteConfig, virtualAssistantAnalyticsManager, ujetCustomDataMapper));
    }
}
