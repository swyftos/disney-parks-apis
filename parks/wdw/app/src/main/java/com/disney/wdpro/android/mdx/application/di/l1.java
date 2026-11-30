package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class l1 implements jm0.e<ResortConfiguration> {
    private final jm0.j<Context> contextProvider;
    private final m0 module;

    private l1(m0 m0Var, jm0.j<Context> jVar) {
        this.module = m0Var;
        this.contextProvider = jVar;
    }

    public static l1 a(m0 m0Var, jm0.j<Context> jVar) {
        return new l1(m0Var, jVar);
    }

    public static ResortConfiguration c(m0 m0Var, Context context) {
        return (ResortConfiguration) jm0.i.e(m0Var.C(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ResortConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
