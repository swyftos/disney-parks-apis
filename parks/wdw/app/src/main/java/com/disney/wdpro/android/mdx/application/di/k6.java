package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class k6 implements jm0.e<RoomDetailsEnvironment> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private k6(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static k6 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new k6(f5Var, jVar);
    }

    public static RoomDetailsEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (RoomDetailsEnvironment) jm0.i.e(f5Var.F(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RoomDetailsEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
