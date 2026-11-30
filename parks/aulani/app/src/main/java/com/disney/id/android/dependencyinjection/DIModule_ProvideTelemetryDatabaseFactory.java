package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.disney.id.android.telemetry.persistence.TelemetryDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideTelemetryDatabaseFactory implements Factory<TelemetryDatabase> {
    private final Provider<Context> appContextProvider;
    private final DIModule module;

    private DIModule_ProvideTelemetryDatabaseFactory(DIModule module, Provider<Context> appContextProvider) {
        this.module = module;
        this.appContextProvider = appContextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TelemetryDatabase m374get() {
        return provideTelemetryDatabase(this.module, (Context) this.appContextProvider.get());
    }

    public static DIModule_ProvideTelemetryDatabaseFactory create(DIModule module, Provider<Context> appContextProvider) {
        return new DIModule_ProvideTelemetryDatabaseFactory(module, appContextProvider);
    }

    public static TelemetryDatabase provideTelemetryDatabase(DIModule instance, Context appContext) {
        return (TelemetryDatabase) Preconditions.checkNotNullFromProvides(instance.provideTelemetryDatabase(appContext));
    }
}
