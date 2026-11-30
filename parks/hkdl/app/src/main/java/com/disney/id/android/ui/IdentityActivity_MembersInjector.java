package com.disney.id.android.ui;

import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.telemetry.Telemetry;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class IdentityActivity_MembersInjector implements bl0.b<IdentityActivity> {
    private final dl0.j<IdentityConfig> identityConfigProvider;
    private final dl0.j<Stumper> stumperProvider;
    private final dl0.j<Telemetry> telemetryProvider;

    private IdentityActivity_MembersInjector(dl0.j<IdentityConfig> jVar, dl0.j<Telemetry> jVar2, dl0.j<Stumper> jVar3) {
        this.identityConfigProvider = jVar;
        this.telemetryProvider = jVar2;
        this.stumperProvider = jVar3;
    }

    public static bl0.b<IdentityActivity> create(dl0.j<IdentityConfig> jVar, dl0.j<Telemetry> jVar2, dl0.j<Stumper> jVar3) {
        return new IdentityActivity_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectIdentityConfig(IdentityActivity identityActivity, IdentityConfig identityConfig) {
        identityActivity.identityConfig = identityConfig;
    }

    public static void injectStumper(IdentityActivity identityActivity, Stumper stumper) {
        identityActivity.stumper = stumper;
    }

    public static void injectTelemetry(IdentityActivity identityActivity, Telemetry telemetry) {
        identityActivity.telemetry = telemetry;
    }

    public void injectMembers(IdentityActivity identityActivity) {
        injectIdentityConfig(identityActivity, (IdentityConfig) this.identityConfigProvider.get());
        injectTelemetry(identityActivity, (Telemetry) this.telemetryProvider.get());
        injectStumper(identityActivity, (Stumper) this.stumperProvider.get());
    }
}
