package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderOrchestrationEnvironment;
import com.disney.wdpro.opp.dine.settings.MooSecretConfig;

/* JADX INFO: loaded from: classes32.dex */
public final class hc implements jm0.e<MobileOrderOrchestrationEnvironment> {
    private final cc module;
    private final jm0.j<MooSecretConfig> mooSecretConfigProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.b> oppMooAppSettingsProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private hc(cc ccVar, jm0.j<com.disney.wdpro.commons.settings.b> jVar, jm0.j<MooSecretConfig> jVar2, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar3, jm0.j<com.disney.wdpro.commons.n> jVar4) {
        this.module = ccVar;
        this.oppMooAppSettingsProvider = jVar;
        this.mooSecretConfigProvider = jVar2;
        this.wdwEnvironmentProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
    }

    public static hc a(cc ccVar, jm0.j<com.disney.wdpro.commons.settings.b> jVar, jm0.j<MooSecretConfig> jVar2, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar3, jm0.j<com.disney.wdpro.commons.n> jVar4) {
        return new hc(ccVar, jVar, jVar2, jVar3, jVar4);
    }

    public static MobileOrderOrchestrationEnvironment c(cc ccVar, com.disney.wdpro.commons.settings.b bVar, MooSecretConfig mooSecretConfig, com.disney.wdpro.android.mdx.application.settings.e eVar, com.disney.wdpro.commons.n nVar) {
        return (MobileOrderOrchestrationEnvironment) jm0.i.e(ccVar.i(bVar, mooSecretConfig, eVar, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobileOrderOrchestrationEnvironment get() {
        return c(this.module, (com.disney.wdpro.commons.settings.b) this.oppMooAppSettingsProvider.get(), (MooSecretConfig) this.mooSecretConfigProvider.get(), (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
