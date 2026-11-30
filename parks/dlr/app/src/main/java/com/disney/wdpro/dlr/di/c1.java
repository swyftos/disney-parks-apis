package com.disney.wdpro.dlr.di;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class c1 implements tk0.e<List<ro.w>> {
    private final a1 module;

    private c1(a1 a1Var) {
        this.module = a1Var;
    }

    public static c1 a(a1 a1Var) {
        return new c1(a1Var);
    }

    public static List<ro.w> c(a1 a1Var) {
        return (List) tk0.i.e(a1Var.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<ro.w> get() {
        return c(this.module);
    }
}
