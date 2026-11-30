package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRConfig;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class q1 implements tk0.e<EntitlementLinkingConfiguration> {
    private final tk0.j<DLRConfig> dlrConfigProvider;
    private final a1 module;

    private q1(a1 a1Var, tk0.j<DLRConfig> jVar) {
        this.module = a1Var;
        this.dlrConfigProvider = jVar;
    }

    public static q1 a(a1 a1Var, tk0.j<DLRConfig> jVar) {
        return new q1(a1Var, jVar);
    }

    public static EntitlementLinkingConfiguration c(a1 a1Var, DLRConfig dLRConfig) {
        return (EntitlementLinkingConfiguration) tk0.i.e(a1Var.r(dLRConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public EntitlementLinkingConfiguration get() {
        return c(this.module, (DLRConfig) this.dlrConfigProvider.get());
    }
}
