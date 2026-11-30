package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.mmdp.services.MmdpEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class a9 implements jm0.e<MmdpEnvironment> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final w8 module;

    private a9(w8 w8Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = w8Var;
        this.environmentProvider = jVar;
    }

    public static a9 a(w8 w8Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new a9(w8Var, jVar);
    }

    public static MmdpEnvironment c(w8 w8Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (MmdpEnvironment) jm0.i.e(w8Var.d(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MmdpEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
