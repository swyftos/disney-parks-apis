package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class i3 implements tk0.e<com.disney.wdpro.park.monitor.j> {
    private final n1 module;

    private i3(n1 n1Var) {
        this.module = n1Var;
    }

    public static i3 a(n1 n1Var) {
        return new i3(n1Var);
    }

    public static com.disney.wdpro.park.monitor.j c(n1 n1Var) {
        return (com.disney.wdpro.park.monitor.j) tk0.i.e(n1Var.t0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.monitor.j get() {
        return c(this.module);
    }
}
