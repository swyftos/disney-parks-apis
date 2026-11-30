package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderOrchestrationEnvironment;
import com.disney.wdpro.opp.dine.settings.MooSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class x8 implements tk0.e<MobileOrderOrchestrationEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final r8 module;
    private final tk0.j<MooSecretConfig> mooSecretConfigProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.b> oppMooAppSettingsProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private x8(r8 r8Var, tk0.j<com.disney.wdpro.commons.settings.b> jVar, tk0.j<MooSecretConfig> jVar2, tk0.j<DLREnvironment> jVar3, tk0.j<com.disney.wdpro.commons.n> jVar4) {
        this.module = r8Var;
        this.oppMooAppSettingsProvider = jVar;
        this.mooSecretConfigProvider = jVar2;
        this.dlrEnvironmentProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
    }

    public static x8 a(r8 r8Var, tk0.j<com.disney.wdpro.commons.settings.b> jVar, tk0.j<MooSecretConfig> jVar2, tk0.j<DLREnvironment> jVar3, tk0.j<com.disney.wdpro.commons.n> jVar4) {
        return new x8(r8Var, jVar, jVar2, jVar3, jVar4);
    }

    public static MobileOrderOrchestrationEnvironment c(r8 r8Var, com.disney.wdpro.commons.settings.b bVar, MooSecretConfig mooSecretConfig, DLREnvironment dLREnvironment, com.disney.wdpro.commons.n nVar) {
        return (MobileOrderOrchestrationEnvironment) tk0.i.e(r8Var.i(bVar, mooSecretConfig, dLREnvironment, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobileOrderOrchestrationEnvironment get() {
        return c(this.module, (com.disney.wdpro.commons.settings.b) this.oppMooAppSettingsProvider.get(), (MooSecretConfig) this.mooSecretConfigProvider.get(), (DLREnvironment) this.dlrEnvironmentProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
