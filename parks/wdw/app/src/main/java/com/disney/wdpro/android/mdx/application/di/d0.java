package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;

/* JADX INFO: loaded from: classes32.dex */
public final class d0 implements jm0.e<CommerceHybridConfiguration> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final w module;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private d0(w wVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2, jm0.j<c5> jVar3, jm0.j<GlobalResourceManager> jVar4) {
        this.module = wVar;
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.mdxSecretConfigProvider = jVar3;
        this.globalResourceManagerProvider = jVar4;
    }

    public static d0 a(w wVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2, jm0.j<c5> jVar3, jm0.j<GlobalResourceManager> jVar4) {
        return new d0(wVar, jVar, jVar2, jVar3, jVar4);
    }

    public static CommerceHybridConfiguration c(w wVar, Context context, com.disney.wdpro.commons.n nVar, c5 c5Var, GlobalResourceManager globalResourceManager) {
        return (CommerceHybridConfiguration) jm0.i.e(wVar.g(context, nVar, c5Var, globalResourceManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CommerceHybridConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (c5) this.mdxSecretConfigProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
