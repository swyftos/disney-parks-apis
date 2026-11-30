package com.disney.id.android.core.token;

import bl0.b;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.telemetry.Telemetry;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class JWTBuilder_MembersInjector implements b<JWTBuilder> {
    private final j<Stumper> stumperProvider;
    private final j<Telemetry> telemetryProvider;

    private JWTBuilder_MembersInjector(j<Stumper> jVar, j<Telemetry> jVar2) {
        this.stumperProvider = jVar;
        this.telemetryProvider = jVar2;
    }

    public static b<JWTBuilder> create(j<Stumper> jVar, j<Telemetry> jVar2) {
        return new JWTBuilder_MembersInjector(jVar, jVar2);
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
    }
}
