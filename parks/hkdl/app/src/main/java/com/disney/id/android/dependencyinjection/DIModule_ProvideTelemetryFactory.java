package com.disney.id.android.dependencyinjection;

import com.disney.id.android.telemetry.Telemetry;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideTelemetryFactory implements e<Telemetry> {
    private final DIModule module;

    private DIModule_ProvideTelemetryFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideTelemetryFactory create(DIModule dIModule) {
        return new DIModule_ProvideTelemetryFactory(dIModule);
    }

    public static Telemetry provideTelemetry(DIModule dIModule) {
        return (Telemetry) i.e(dIModule.provideTelemetry());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Telemetry m206get() {
        return provideTelemetry(this.module);
    }
}
