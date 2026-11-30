package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class m0 implements tk0.e<gm.a> {
    private final l0 module;

    private m0(l0 l0Var) {
        this.module = l0Var;
    }

    public static m0 a(l0 l0Var) {
        return new m0(l0Var);
    }

    public static gm.a c(l0 l0Var) {
        return (gm.a) tk0.i.e(l0Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public gm.a get() {
        return c(this.module);
    }
}
