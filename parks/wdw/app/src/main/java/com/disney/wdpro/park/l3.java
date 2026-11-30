package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class l3 implements jm0.e<com.disney.wdpro.commons.deeplink.w> {
    private final n1 module;

    private l3(n1 n1Var) {
        this.module = n1Var;
    }

    public static l3 a(n1 n1Var) {
        return new l3(n1Var);
    }

    public static com.disney.wdpro.commons.deeplink.w c(n1 n1Var) {
        return (com.disney.wdpro.commons.deeplink.w) jm0.i.e(n1Var.w0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.w get() {
        return c(this.module);
    }
}
