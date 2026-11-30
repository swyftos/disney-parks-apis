package com.disney.wdpro.android.mdx.application;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class e implements jm0.e<d> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final jm0.j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;

    private e(jm0.j<Context> jVar, jm0.j<TicketsAndPassesConfiguration> jVar2, jm0.j<GlobalResourceManager> jVar3) {
        this.contextProvider = jVar;
        this.ticketsAndPassesConfigurationProvider = jVar2;
        this.globalResourceManagerProvider = jVar3;
    }

    public static e a(jm0.j<Context> jVar, jm0.j<TicketsAndPassesConfiguration> jVar2, jm0.j<GlobalResourceManager> jVar3) {
        return new e(jVar, jVar2, jVar3);
    }

    public static d c(Context context, im0.a<TicketsAndPassesConfiguration> aVar, GlobalResourceManager globalResourceManager) {
        return new d(context, aVar, globalResourceManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((Context) this.contextProvider.get(), jm0.d.c(this.ticketsAndPassesConfigurationProvider), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
