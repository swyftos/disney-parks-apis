package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class u2 implements jm0.e<DineCheckInConfiguration> {
    private final jm0.j<Context> contextProvider;
    private final t2 module;

    private u2(t2 t2Var, jm0.j<Context> jVar) {
        this.module = t2Var;
        this.contextProvider = jVar;
    }

    public static u2 a(t2 t2Var, jm0.j<Context> jVar) {
        return new u2(t2Var, jVar);
    }

    public static DineCheckInConfiguration c(t2 t2Var, Context context) {
        return (DineCheckInConfiguration) jm0.i.e(t2Var.a(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DineCheckInConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
