package com.disney.wdpro.dlr.di;

import com.disney.wdpro.flutter.park.das.DasEligibilityProvider;
import com.disney.wdpro.ma.das.api.DasApi;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class n1 implements tk0.e<DasEligibilityProvider> {
    private final tk0.j<DasApi> dasApiProvider;
    private final a1 module;

    private n1(a1 a1Var, tk0.j<DasApi> jVar) {
        this.module = a1Var;
        this.dasApiProvider = jVar;
    }

    public static n1 a(a1 a1Var, tk0.j<DasApi> jVar) {
        return new n1(a1Var, jVar);
    }

    public static DasEligibilityProvider c(a1 a1Var, DasApi dasApi) {
        return (DasEligibilityProvider) tk0.i.e(a1Var.o(dasApi));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DasEligibilityProvider get() {
        return c(this.module, (DasApi) this.dasApiProvider.get());
    }
}
