package com.disney.id.android.core.token;

import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.telemetry.Telemetry;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class JWTBuilder_MembersInjector implements b<JWTBuilder> {
    private final j<ClaimAnomalyReporter> claimAnomalyReporterProvider;
    private final j<Stumper> stumperProvider;
    private final j<Telemetry> telemetryProvider;

    private JWTBuilder_MembersInjector(j<Stumper> jVar, j<Telemetry> jVar2, j<ClaimAnomalyReporter> jVar3) {
        this.stumperProvider = jVar;
        this.telemetryProvider = jVar2;
        this.claimAnomalyReporterProvider = jVar3;
    }

    public static b<JWTBuilder> create(j<Stumper> jVar, j<Telemetry> jVar2, j<ClaimAnomalyReporter> jVar3) {
        return new JWTBuilder_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectClaimAnomalyReporter(JWTBuilder jWTBuilder, ClaimAnomalyReporter claimAnomalyReporter) {
        jWTBuilder.claimAnomalyReporter = claimAnomalyReporter;
    }

    public static void injectStumper(JWTBuilder jWTBuilder, Stumper stumper) {
        jWTBuilder.stumper = stumper;
    }

    public static void injectTelemetry(JWTBuilder jWTBuilder, Telemetry telemetry) {
        jWTBuilder.telemetry = telemetry;
    }

    public void injectMembers(JWTBuilder jWTBuilder) {
        injectStumper(jWTBuilder, (Stumper) this.stumperProvider.get());
        injectTelemetry(jWTBuilder, (Telemetry) this.telemetryProvider.get());
        injectClaimAnomalyReporter(jWTBuilder, (ClaimAnomalyReporter) this.claimAnomalyReporterProvider.get());
    }
}
