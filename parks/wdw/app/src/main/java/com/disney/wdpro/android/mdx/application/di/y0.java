package com.disney.wdpro.android.mdx.application.di;

import com.google.gson.GsonBuilder;

/* JADX INFO: loaded from: classes32.dex */
public final class y0 implements jm0.e<GsonBuilder> {
    private final m0 module;

    private y0(m0 m0Var) {
        this.module = m0Var;
    }

    public static y0 a(m0 m0Var) {
        return new y0(m0Var);
    }

    public static GsonBuilder c(m0 m0Var) {
        return (GsonBuilder) jm0.i.e(m0Var.q());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public GsonBuilder get() {
        return c(this.module);
    }
}
