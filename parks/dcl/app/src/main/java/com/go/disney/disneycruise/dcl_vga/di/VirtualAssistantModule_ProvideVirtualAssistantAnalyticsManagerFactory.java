package com.go.disney.disneycruise.dcl_vga.di;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.dcl_vga.analytics.VirtualAssistantAnalyticsManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualAssistantModule_ProvideVirtualAssistantAnalyticsManagerFactory implements Factory<VirtualAssistantAnalyticsManager> {
    public static VirtualAssistantAnalyticsManager provideVirtualAssistantAnalyticsManager(VirtualAssistantModule virtualAssistantModule, AppMetricsHelper appMetricsHelper) {
        return (VirtualAssistantAnalyticsManager) Preconditions.checkNotNullFromProvides(virtualAssistantModule.provideVirtualAssistantAnalyticsManager(appMetricsHelper));
    }
}
