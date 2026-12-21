package com.disney.id.android.dagger;

import android.content.Context;
import com.disney.id.android.ConfigHandler;
import com.disney.id.android.tracker.EventQueue;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class OneIDModule_ProvideEventQueueFactory implements Factory<EventQueue> {
    private final Provider appContextProvider;
    private final Provider configHandlerProvider;
    private final OneIDModule module;

    public OneIDModule_ProvideEventQueueFactory(OneIDModule oneIDModule, Provider<Context> provider, Provider<ConfigHandler> provider2) {
        this.module = oneIDModule;
        this.appContextProvider = provider;
        this.configHandlerProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EventQueue m1120get() {
        return provideEventQueue(this.module, (Context) this.appContextProvider.get(), (ConfigHandler) this.configHandlerProvider.get());
    }

    public static OneIDModule_ProvideEventQueueFactory create(OneIDModule oneIDModule, Provider<Context> provider, Provider<ConfigHandler> provider2) {
        return new OneIDModule_ProvideEventQueueFactory(oneIDModule, provider, provider2);
    }

    public static EventQueue provideEventQueue(OneIDModule oneIDModule, Context context, ConfigHandler configHandler) {
        return (EventQueue) Preconditions.checkNotNullFromProvides(oneIDModule.provideEventQueue(context, configHandler));
    }
}
