package com.disney.id.android.dependencyinjection;

import com.disney.id.android.telemetry.Telemetry;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideTelemetryFactory implements Factory<Telemetry> {
    private final DIModule module;

    private DIModule_ProvideTelemetryFactory(DIModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Telemetry m375get() {
        return provideTelemetry(this.module);
    }

    public static DIModule_ProvideTelemetryFactory create(DIModule module) {
        return new DIModule_ProvideTelemetryFactory(module);
    }

    public static Telemetry provideTelemetry(DIModule instance) {
        return (Telemetry) Preconditions.checkNotNullFromProvides(instance.provideTelemetry());
    }
}
