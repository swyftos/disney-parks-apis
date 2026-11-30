package com.disney.wdpro.eservices_ui.commons.component;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.config.ResortDatabase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortDataBaseModule_ProvideResortDatabaseFactory implements e<ResortDatabase> {
    private final j<Context> contextProvider;
    private final ResortDataBaseModule module;

    private ResortDataBaseModule_ProvideResortDatabaseFactory(ResortDataBaseModule resortDataBaseModule, j<Context> jVar) {
        this.module = resortDataBaseModule;
        this.contextProvider = jVar;
    }

    public static ResortDataBaseModule_ProvideResortDatabaseFactory create(ResortDataBaseModule resortDataBaseModule, j<Context> jVar) {
        return new ResortDataBaseModule_ProvideResortDatabaseFactory(resortDataBaseModule, jVar);
    }

    public static ResortDatabase provideResortDatabase(ResortDataBaseModule resortDataBaseModule, Context context) {
        return (ResortDatabase) i.e(resortDataBaseModule.provideResortDatabase(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortDatabase m20get() {
        return provideResortDatabase(this.module, (Context) this.contextProvider.get());
    }
}
