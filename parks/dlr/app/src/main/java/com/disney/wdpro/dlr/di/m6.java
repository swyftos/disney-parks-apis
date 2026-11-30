package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.locationservices.location_regions.services.environment.LocationRegionsEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class m6 implements tk0.e<LocationRegionsEnvironment> {
    private final tk0.j<DLREnvironment> environmentProvider;
    private final j6 module;

    private m6(j6 j6Var, tk0.j<DLREnvironment> jVar) {
        this.module = j6Var;
        this.environmentProvider = jVar;
    }

    public static m6 a(j6 j6Var, tk0.j<DLREnvironment> jVar) {
        return new m6(j6Var, jVar);
    }

    public static LocationRegionsEnvironment c(j6 j6Var, DLREnvironment dLREnvironment) {
        return (LocationRegionsEnvironment) tk0.i.e(j6Var.c(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationRegionsEnvironment get() {
        return c(this.module, (DLREnvironment) this.environmentProvider.get());
    }
}
