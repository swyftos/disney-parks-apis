package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.disney.id.android.telemetry.EventQueue;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideEventQueueFactory implements Factory<EventQueue> {
    private final Provider<Context> appContextProvider;
    private final DIModule module;
    private final Provider<CoroutineScope> senderScopeProvider;
    private final Provider<CoroutineScope> telemetryScopeProvider;

    private DIModule_ProvideEventQueueFactory(DIModule module, Provider<Context> appContextProvider, Provider<CoroutineScope> telemetryScopeProvider, Provider<CoroutineScope> senderScopeProvider) {
        this.module = module;
        this.appContextProvider = appContextProvider;
        this.telemetryScopeProvider = telemetryScopeProvider;
        this.senderScopeProvider = senderScopeProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EventQueue m346get() {
        return provideEventQueue(this.module, (Context) this.appContextProvider.get(), (CoroutineScope) this.telemetryScopeProvider.get(), (CoroutineScope) this.senderScopeProvider.get());
    }

    public static DIModule_ProvideEventQueueFactory create(DIModule module, Provider<Context> appContextProvider, Provider<CoroutineScope> telemetryScopeProvider, Provider<CoroutineScope> senderScopeProvider) {
        return new DIModule_ProvideEventQueueFactory(module, appContextProvider, telemetryScopeProvider, senderScopeProvider);
    }

    public static EventQueue provideEventQueue(DIModule instance, Context appContext, CoroutineScope telemetryScope, CoroutineScope senderScope) {
        return (EventQueue) Preconditions.checkNotNullFromProvides(instance.provideEventQueue(appContext, telemetryScope, senderScope));
    }
}
