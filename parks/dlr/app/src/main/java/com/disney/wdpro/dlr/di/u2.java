package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class u2 implements tk0.e<com.disney.wdpro.facilityui.maps.provider.m> {
    private final a1 module;

    private u2(a1 a1Var) {
        this.module = a1Var;
    }

    public static u2 a(a1 a1Var) {
        return new u2(a1Var);
    }

    public static com.disney.wdpro.facilityui.maps.provider.m c(a1 a1Var) {
        return (com.disney.wdpro.facilityui.maps.provider.m) tk0.i.e(a1Var.V());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.maps.provider.m get() {
        return c(this.module);
    }
}
