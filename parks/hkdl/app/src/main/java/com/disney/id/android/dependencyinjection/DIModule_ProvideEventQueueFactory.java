package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.disney.id.android.telemetry.EventQueue;
import dl0.e;
import dl0.i;
import dl0.j;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideEventQueueFactory implements e<EventQueue> {
    private final j<Context> appContextProvider;
    private final DIModule module;
    private final j<p0> senderScopeProvider;
    private final j<p0> telemetryScopeProvider;

    private DIModule_ProvideEventQueueFactory(DIModule dIModule, j<Context> jVar, j<p0> jVar2, j<p0> jVar3) {
        this.module = dIModule;
        this.appContextProvider = jVar;
        this.telemetryScopeProvider = jVar2;
        this.senderScopeProvider = jVar3;
    }

    public static DIModule_ProvideEventQueueFactory create(DIModule dIModule, j<Context> jVar, j<p0> jVar2, j<p0> jVar3) {
        return new DIModule_ProvideEventQueueFactory(dIModule, jVar, jVar2, jVar3);
    }

    public static EventQueue provideEventQueue(DIModule dIModule, Context context, p0 p0Var, p0 p0Var2) {
        return (EventQueue) i.e(dIModule.provideEventQueue(context, p0Var, p0Var2));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EventQueue m176get() {
        return provideEventQueue(this.module, (Context) this.appContextProvider.get(), (p0) this.telemetryScopeProvider.get(), (p0) this.senderScopeProvider.get());
    }
}
