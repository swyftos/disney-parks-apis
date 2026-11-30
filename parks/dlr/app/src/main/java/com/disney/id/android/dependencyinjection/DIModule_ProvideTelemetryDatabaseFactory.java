package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.disney.id.android.telemetry.persistence.TelemetryDatabase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DIModule_ProvideTelemetryDatabaseFactory implements e<TelemetryDatabase> {
    private final j<Context> appContextProvider;
    private final DIModule module;

    private DIModule_ProvideTelemetryDatabaseFactory(DIModule dIModule, j<Context> jVar) {
        this.module = dIModule;
        this.appContextProvider = jVar;
    }

    public static DIModule_ProvideTelemetryDatabaseFactory create(DIModule dIModule, j<Context> jVar) {
        return new DIModule_ProvideTelemetryDatabaseFactory(dIModule, jVar);
    }

    public static TelemetryDatabase provideTelemetryDatabase(DIModule dIModule, Context context) {
        return (TelemetryDatabase) i.e(dIModule.provideTelemetryDatabase(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TelemetryDatabase m100get() {
        return provideTelemetryDatabase(this.module, (Context) this.appContextProvider.get());
    }
}
