package com.disney.wdpro.dlr.di;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class w9 implements tk0.e<Executor> {
    private final t9 module;

    private w9(t9 t9Var) {
        this.module = t9Var;
    }

    public static w9 a(t9 t9Var) {
        return new w9(t9Var);
    }

    public static Executor c(t9 t9Var) {
        return (Executor) tk0.i.e(t9Var.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return c(this.module);
    }
}
