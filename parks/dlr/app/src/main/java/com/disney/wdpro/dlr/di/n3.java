package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class n3 implements tk0.e<com.disney.wdpro.commons.v.a> {
    private final a1 module;

    private n3(a1 a1Var) {
        this.module = a1Var;
    }

    public static n3 a(a1 a1Var) {
        return new n3(a1Var);
    }

    public static com.disney.wdpro.commons.v.a c(a1 a1Var) {
        return (com.disney.wdpro.commons.v.a) tk0.i.e(a1Var.o0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.v.a get() {
        return c(this.module);
    }
}
