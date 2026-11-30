package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class fa implements tk0.e<RoomDetailsEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final t9 module;

    private fa(t9 t9Var, tk0.j<DLREnvironment> jVar) {
        this.module = t9Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static fa a(t9 t9Var, tk0.j<DLREnvironment> jVar) {
        return new fa(t9Var, jVar);
    }

    public static RoomDetailsEnvironment c(t9 t9Var, DLREnvironment dLREnvironment) {
        return (RoomDetailsEnvironment) tk0.i.e(t9Var.l(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RoomDetailsEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
