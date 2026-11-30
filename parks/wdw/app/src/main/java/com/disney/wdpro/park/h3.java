package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class h3 implements jm0.e<com.disney.wdpro.park.monitor.j> {
    private final n1 module;

    private h3(n1 n1Var) {
        this.module = n1Var;
    }

    public static h3 a(n1 n1Var) {
        return new h3(n1Var);
    }

    public static com.disney.wdpro.park.monitor.j c(n1 n1Var) {
        return (com.disney.wdpro.park.monitor.j) jm0.i.e(n1Var.s0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.monitor.j get() {
        return c(this.module);
    }
}
