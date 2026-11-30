package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.resort.self_encode.utils.MagicBandEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class x5 implements jm0.e<MagicBandEnvironment> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private x5(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static x5 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new x5(f5Var, jVar);
    }

    public static MagicBandEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (MagicBandEnvironment) jm0.i.e(f5Var.s(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicBandEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
