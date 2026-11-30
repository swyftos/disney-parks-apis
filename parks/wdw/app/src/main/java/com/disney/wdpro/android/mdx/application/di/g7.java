package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.magicble.common.MbleFeatureConfig;

/* JADX INFO: loaded from: classes32.dex */
public final class g7 implements jm0.e<MbleFeatureConfig> {
    private final b7 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private g7(b7 b7Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = b7Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static g7 a(b7 b7Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new g7(b7Var, jVar);
    }

    public static MbleFeatureConfig c(b7 b7Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (MbleFeatureConfig) jm0.i.e(b7Var.e(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MbleFeatureConfig get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
