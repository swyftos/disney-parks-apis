package com.go.disney.disneycruise.dcl_vga.di;

import com.google.gson.Gson;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualAssistantModule_ProvideGsonFactory implements Factory<Gson> {
    public static Gson provideGson(VirtualAssistantModule virtualAssistantModule) {
        return (Gson) Preconditions.checkNotNullFromProvides(virtualAssistantModule.provideGson());
    }
}
