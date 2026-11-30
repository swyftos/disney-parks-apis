package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.beaconanalytics.models.BeaconAnalyticsEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class g5 implements jm0.e<BeaconAnalyticsEnvironment> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private g5(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static g5 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new g5(f5Var, jVar);
    }

    public static BeaconAnalyticsEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (BeaconAnalyticsEnvironment) jm0.i.e(f5Var.b(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BeaconAnalyticsEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
