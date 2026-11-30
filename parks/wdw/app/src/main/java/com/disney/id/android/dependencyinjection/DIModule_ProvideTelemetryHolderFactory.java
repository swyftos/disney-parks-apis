package com.disney.id.android.dependencyinjection;

import com.disney.id.android.telemetry.TelemetryHolder;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes32.dex */
public final class DIModule_ProvideTelemetryHolderFactory implements e<TelemetryHolder> {
    private final DIModule module;

    private DIModule_ProvideTelemetryHolderFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideTelemetryHolderFactory create(DIModule dIModule) {
        return new DIModule_ProvideTelemetryHolderFactory(dIModule);
    }

    public static TelemetryHolder provideTelemetryHolder(DIModule dIModule) {
        return (TelemetryHolder) i.e(dIModule.provideTelemetryHolder());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TelemetryHolder m102get() {
        return provideTelemetryHolder(this.module);
    }
}
