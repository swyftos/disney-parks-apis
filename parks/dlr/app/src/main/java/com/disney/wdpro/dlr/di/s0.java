package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class s0 implements tk0.e<ay.a> {
    private final n0 module;

    private s0(n0 n0Var) {
        this.module = n0Var;
    }

    public static s0 a(n0 n0Var) {
        return new s0(n0Var);
    }

    public static ay.a c(n0 n0Var) {
        return (ay.a) tk0.i.e(n0Var.e());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ay.a get() {
        return c(this.module);
    }
}
