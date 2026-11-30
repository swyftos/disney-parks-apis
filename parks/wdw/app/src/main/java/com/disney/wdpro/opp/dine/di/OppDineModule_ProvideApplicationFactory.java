package com.disney.wdpro.opp.dine.di;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes14.dex */
public final class OppDineModule_ProvideApplicationFactory implements jm0.e<Application> {
    private final jm0.j<Context> contextProvider;
    private final OppDineModule module;

    private OppDineModule_ProvideApplicationFactory(OppDineModule oppDineModule, jm0.j<Context> jVar) {
        this.module = oppDineModule;
        this.contextProvider = jVar;
    }

    public static OppDineModule_ProvideApplicationFactory create(OppDineModule oppDineModule, jm0.j<Context> jVar) {
        return new OppDineModule_ProvideApplicationFactory(oppDineModule, jVar);
    }

    public static Application provideApplication(OppDineModule oppDineModule, Context context) {
        return (Application) jm0.i.e(oppDineModule.provideApplication(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Application m1253get() {
        return provideApplication(this.module, (Context) this.contextProvider.get());
    }
}
