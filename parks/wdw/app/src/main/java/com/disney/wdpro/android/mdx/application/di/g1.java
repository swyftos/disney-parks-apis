package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.key.actions.ActivationAction;
import com.disney.wdpro.eservices_ui.key.actions.DeactivationAction;

/* JADX INFO: loaded from: classes32.dex */
public final class g1 implements jm0.e<l60.i> {
    private final jm0.j<ActivationAction> activationActionProvider;
    private final jm0.j<com.disney.wdpro.park.p> dbResetActionProvider;
    private final jm0.j<DeactivationAction> deactivationActionProvider;
    private final m0 module;

    private g1(m0 m0Var, jm0.j<com.disney.wdpro.park.p> jVar, jm0.j<DeactivationAction> jVar2, jm0.j<ActivationAction> jVar3) {
        this.module = m0Var;
        this.dbResetActionProvider = jVar;
        this.deactivationActionProvider = jVar2;
        this.activationActionProvider = jVar3;
    }

    public static g1 a(m0 m0Var, jm0.j<com.disney.wdpro.park.p> jVar, jm0.j<DeactivationAction> jVar2, jm0.j<ActivationAction> jVar3) {
        return new g1(m0Var, jVar, jVar2, jVar3);
    }

    public static l60.i c(m0 m0Var, com.disney.wdpro.park.p pVar, DeactivationAction deactivationAction, ActivationAction activationAction) {
        return (l60.i) jm0.i.e(m0Var.x(pVar, deactivationAction, activationAction));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l60.i get() {
        return c(this.module, (com.disney.wdpro.park.p) this.dbResetActionProvider.get(), (DeactivationAction) this.deactivationActionProvider.get(), (ActivationAction) this.activationActionProvider.get());
    }
}
