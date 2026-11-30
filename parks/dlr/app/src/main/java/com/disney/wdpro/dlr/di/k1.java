package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class k1 implements tk0.e<com.disney.wdpro.httpclient.authentication.a> {
    private final a1 module;

    private k1(a1 a1Var) {
        this.module = a1Var;
    }

    public static k1 a(a1 a1Var) {
        return new k1(a1Var);
    }

    public static com.disney.wdpro.httpclient.authentication.a c(a1 a1Var) {
        return (com.disney.wdpro.httpclient.authentication.a) tk0.i.e(a1Var.l());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.httpclient.authentication.a get() {
        return c(this.module);
    }
}
