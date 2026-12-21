package com.go.disney.disneycruise.dcl_vga.di;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.dcl_vga.analytics.VirtualAssistantAnalyticsManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class VirtualAssistantModule_ProvideVirtualAssistantAnalyticsManagerFactory implements Factory<VirtualAssistantAnalyticsManager> {
    public static VirtualAssistantAnalyticsManager provideVirtualAssistantAnalyticsManager(VirtualAssistantModule virtualAssistantModule, AppMetricsHelper appMetricsHelper) {
        return (VirtualAssistantAnalyticsManager) Preconditions.checkNotNullFromProvides(virtualAssistantModule.provideVirtualAssistantAnalyticsManager(appMetricsHelper));
    }
}
