package com.disney.wdpro.dlr.di;

import com.disney.wdpro.beaconanalytics.models.BeaconAnalyticsEnvironment;
import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class b4 implements tk0.e<BeaconAnalyticsEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a4 module;

    private b4(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        this.module = a4Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static b4 a(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        return new b4(a4Var, jVar);
    }

    public static BeaconAnalyticsEnvironment c(a4 a4Var, DLREnvironment dLREnvironment) {
        return (BeaconAnalyticsEnvironment) tk0.i.e(a4Var.b(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BeaconAnalyticsEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
