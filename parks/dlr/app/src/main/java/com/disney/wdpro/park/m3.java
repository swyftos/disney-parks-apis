package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class m3 implements tk0.e<com.disney.wdpro.commons.deeplink.v> {
    private final n1 module;

    private m3(n1 n1Var) {
        this.module = n1Var;
    }

    public static m3 a(n1 n1Var) {
        return new m3(n1Var);
    }

    public static com.disney.wdpro.commons.deeplink.v c(n1 n1Var) {
        return (com.disney.wdpro.commons.deeplink.v) tk0.i.e(n1Var.x0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.v get() {
        return c(this.module);
    }
}
