package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodingEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class m6 implements jm0.e<SelfEncodingEnvironment> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private m6(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static m6 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new m6(f5Var, jVar);
    }

    public static SelfEncodingEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (SelfEncodingEnvironment) jm0.i.e(f5Var.H(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SelfEncodingEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
