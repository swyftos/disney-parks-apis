package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class n implements tk0.e<CommerceHybridConfiguration> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final tk0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final a module;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private n(a aVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2, tk0.j<DLRSecretConfig> jVar3, tk0.j<GlobalResourceManager> jVar4) {
        this.module = aVar;
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.dlrSecretConfigProvider = jVar3;
        this.globalResourceManagerProvider = jVar4;
    }

    public static n a(a aVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2, tk0.j<DLRSecretConfig> jVar3, tk0.j<GlobalResourceManager> jVar4) {
        return new n(aVar, jVar, jVar2, jVar3, jVar4);
    }

    public static CommerceHybridConfiguration c(a aVar, Context context, com.disney.wdpro.commons.n nVar, DLRSecretConfig dLRSecretConfig, GlobalResourceManager globalResourceManager) {
        return (CommerceHybridConfiguration) tk0.i.e(aVar.m(context, nVar, dLRSecretConfig, globalResourceManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CommerceHybridConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (DLRSecretConfig) this.dlrSecretConfigProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
