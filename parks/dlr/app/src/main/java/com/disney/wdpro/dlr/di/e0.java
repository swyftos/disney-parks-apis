package com.disney.wdpro.dlr.di;

import com.disney.wdpro.mmdp.api.DigitalPass;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class e0 implements tk0.e<DigitalPass> {
    private final tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.f> digitalPassNoOpProvider;
    private final d0 module;

    private e0(d0 d0Var, tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.f> jVar) {
        this.module = d0Var;
        this.digitalPassNoOpProvider = jVar;
    }

    public static e0 a(d0 d0Var, tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.f> jVar) {
        return new e0(d0Var, jVar);
    }

    public static DigitalPass c(d0 d0Var, com.disney.wdpro.park.dashboard.module.onboarding.f fVar) {
        return (DigitalPass) tk0.i.e(d0Var.a(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DigitalPass get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.module.onboarding.f) this.digitalPassNoOpProvider.get());
    }
}
