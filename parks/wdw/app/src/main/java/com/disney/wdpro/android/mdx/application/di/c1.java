package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.eservices_ui.olci.config.OlciConfig;

/* JADX INFO: loaded from: classes32.dex */
public final class c1 implements jm0.e<OlciConfig> {
    private final jm0.j<Context> contextProvider;
    private final m0 module;

    private c1(m0 m0Var, jm0.j<Context> jVar) {
        this.module = m0Var;
        this.contextProvider = jVar;
    }

    public static c1 a(m0 m0Var, jm0.j<Context> jVar) {
        return new c1(m0Var, jVar);
    }

    public static OlciConfig c(m0 m0Var, Context context) {
        return (OlciConfig) jm0.i.e(m0Var.t(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OlciConfig get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
