package com.disney.id.android.dependencyinjection;

import com.disney.id.android.telemetry.TelemetryHolder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideTelemetryHolderFactory implements Factory<TelemetryHolder> {
    private final DIModule module;

    private DIModule_ProvideTelemetryHolderFactory(DIModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TelemetryHolder m376get() {
        return provideTelemetryHolder(this.module);
    }

    public static DIModule_ProvideTelemetryHolderFactory create(DIModule module) {
        return new DIModule_ProvideTelemetryHolderFactory(module);
    }

    public static TelemetryHolder provideTelemetryHolder(DIModule instance) {
        return (TelemetryHolder) Preconditions.checkNotNullFromProvides(instance.provideTelemetryHolder());
    }
}
