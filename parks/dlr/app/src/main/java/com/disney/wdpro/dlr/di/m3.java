package com.disney.wdpro.dlr.di;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class m3 implements tk0.e<List<ro.a0>> {
    private final a1 module;

    private m3(a1 a1Var) {
        this.module = a1Var;
    }

    public static m3 a(a1 a1Var) {
        return new m3(a1Var);
    }

    public static List<ro.a0> c(a1 a1Var) {
        return (List) tk0.i.e(a1Var.n0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<ro.a0> get() {
        return c(this.module);
    }
}
