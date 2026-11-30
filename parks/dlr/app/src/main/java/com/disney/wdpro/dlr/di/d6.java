package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class d6 implements tk0.e<ro.w> {
    private final y5 module;

    private d6(y5 y5Var) {
        this.module = y5Var;
    }

    public static d6 a(y5 y5Var) {
        return new d6(y5Var);
    }

    public static ro.w c(y5 y5Var) {
        return (ro.w) tk0.i.e(y5Var.e());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ro.w get() {
        return c(this.module);
    }
}
