package com.disney.id.android.core.token;

import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.telemetry.Telemetry;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ClaimAnomalyReporter_Factory implements e<ClaimAnomalyReporter> {
    private final j<Stumper> stumperProvider;
    private final j<Telemetry> telemetryProvider;

    private ClaimAnomalyReporter_Factory(j<Stumper> jVar, j<Telemetry> jVar2) {
        this.stumperProvider = jVar;
        this.telemetryProvider = jVar2;
    }

    public static ClaimAnomalyReporter_Factory create(j<Stumper> jVar, j<Telemetry> jVar2) {
        return new ClaimAnomalyReporter_Factory(jVar, jVar2);
    }

    public static ClaimAnomalyReporter newInstance(Stumper stumper, Telemetry telemetry) {
        return new ClaimAnomalyReporter(stumper, telemetry);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ClaimAnomalyReporter m18get() {
        return newInstance((Stumper) this.stumperProvider.get(), (Telemetry) this.telemetryProvider.get());
    }
}
