package com.go.disney.disneycruise.dcl_vga.di;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualAssistantModule_ProvideVirtualAssistantPreferencesFactory implements Factory<SharedPreferences> {
    public static SharedPreferences provideVirtualAssistantPreferences(VirtualAssistantModule virtualAssistantModule) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(virtualAssistantModule.provideVirtualAssistantPreferences());
    }
}
