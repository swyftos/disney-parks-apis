package com.disney.wdpro.dlr.di;

import com.disney.wdpro.eservices_ui.key.actions.ActivationAction;
import com.disney.wdpro.eservices_ui.key.actions.DeactivationAction;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class l2 implements tk0.e<z50.i> {
    private final tk0.j<ActivationAction> activationActionProvider;
    private final tk0.j<com.disney.wdpro.park.p> dbResetActionProvider;
    private final tk0.j<DeactivationAction> deactivationActionProvider;
    private final a1 module;

    private l2(a1 a1Var, tk0.j<com.disney.wdpro.park.p> jVar, tk0.j<DeactivationAction> jVar2, tk0.j<ActivationAction> jVar3) {
        this.module = a1Var;
        this.dbResetActionProvider = jVar;
        this.deactivationActionProvider = jVar2;
        this.activationActionProvider = jVar3;
    }

    public static l2 a(a1 a1Var, tk0.j<com.disney.wdpro.park.p> jVar, tk0.j<DeactivationAction> jVar2, tk0.j<ActivationAction> jVar3) {
        return new l2(a1Var, jVar, jVar2, jVar3);
    }

    public static z50.i c(a1 a1Var, com.disney.wdpro.park.p pVar, DeactivationAction deactivationAction, ActivationAction activationAction) {
        return (z50.i) tk0.i.e(a1Var.M(pVar, deactivationAction, activationAction));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z50.i get() {
        return c(this.module, (com.disney.wdpro.park.p) this.dbResetActionProvider.get(), (DeactivationAction) this.deactivationActionProvider.get(), (ActivationAction) this.activationActionProvider.get());
    }
}
