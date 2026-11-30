package com.disney.wdpro.opp.dine.di;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideApplicationFactory implements tk0.e<Application> {
    private final tk0.j<Context> contextProvider;
    private final OppDineModule module;

    private OppDineModule_ProvideApplicationFactory(OppDineModule oppDineModule, tk0.j<Context> jVar) {
        this.module = oppDineModule;
        this.contextProvider = jVar;
    }

    public static OppDineModule_ProvideApplicationFactory create(OppDineModule oppDineModule, tk0.j<Context> jVar) {
        return new OppDineModule_ProvideApplicationFactory(oppDineModule, jVar);
    }

    public static Application provideApplication(OppDineModule oppDineModule, Context context) {
        return (Application) tk0.i.e(oppDineModule.provideApplication(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Application m1253get() {
        return provideApplication(this.module, (Context) this.contextProvider.get());
    }
}
