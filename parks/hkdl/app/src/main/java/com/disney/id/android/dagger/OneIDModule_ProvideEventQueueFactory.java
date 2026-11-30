package com.disney.id.android.dagger;

import android.content.Context;
import com.disney.id.android.ConfigHandler;
import com.disney.id.android.tracker.EventQueue;
import dl0.e;
import dl0.i;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class OneIDModule_ProvideEventQueueFactory implements e<EventQueue> {
    private final Provider<Context> appContextProvider;
    private final Provider<ConfigHandler> configHandlerProvider;
    private final OneIDModule module;

    public OneIDModule_ProvideEventQueueFactory(OneIDModule oneIDModule, Provider<Context> provider, Provider<ConfigHandler> provider2) {
        this.module = oneIDModule;
        this.appContextProvider = provider;
        this.configHandlerProvider = provider2;
    }

    public static OneIDModule_ProvideEventQueueFactory create(OneIDModule oneIDModule, Provider<Context> provider, Provider<ConfigHandler> provider2) {
        return new OneIDModule_ProvideEventQueueFactory(oneIDModule, provider, provider2);
    }

    public static EventQueue provideEventQueue(OneIDModule oneIDModule, Context context, ConfigHandler configHandler) {
        return (EventQueue) i.e(oneIDModule.provideEventQueue(context, configHandler));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EventQueue m144get() {
        return provideEventQueue(this.module, (Context) this.appContextProvider.get(), (ConfigHandler) this.configHandlerProvider.get());
    }
}
