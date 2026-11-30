package com.disney.wdpro.dlr.di;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class i2 implements tk0.e<List<ro.z>> {
    private final a1 module;

    private i2(a1 a1Var) {
        this.module = a1Var;
    }

    public static i2 a(a1 a1Var) {
        return new i2(a1Var);
    }

    public static List<ro.z> c(a1 a1Var) {
        return (List) tk0.i.e(a1Var.J());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<ro.z> get() {
        return c(this.module);
    }
}
