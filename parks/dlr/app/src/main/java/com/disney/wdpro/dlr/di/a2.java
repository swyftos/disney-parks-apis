package com.disney.wdpro.dlr.di;

import com.google.gson.Gson;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class a2 implements tk0.e<Gson> {
    private final a1 module;

    private a2(a1 a1Var) {
        this.module = a1Var;
    }

    public static a2 a(a1 a1Var) {
        return new a2(a1Var);
    }

    public static Gson c(a1 a1Var) {
        return (Gson) tk0.i.e(a1Var.B());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Gson get() {
        return c(this.module);
    }
}
