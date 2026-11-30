package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class w5 implements tk0.e<DineCheckInConfiguration> {
    private final tk0.j<Context> contextProvider;
    private final v5 module;

    private w5(v5 v5Var, tk0.j<Context> jVar) {
        this.module = v5Var;
        this.contextProvider = jVar;
    }

    public static w5 a(v5 v5Var, tk0.j<Context> jVar) {
        return new w5(v5Var, jVar);
    }

    public static DineCheckInConfiguration c(v5 v5Var, Context context) {
        return (DineCheckInConfiguration) tk0.i.e(v5Var.a(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DineCheckInConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
