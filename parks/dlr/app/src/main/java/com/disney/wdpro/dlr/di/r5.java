package com.disney.wdpro.dlr.di;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class r5 implements tk0.e<List<com.disney.wdpro.park.deeplink.u>> {
    private final q5 module;

    private r5(q5 q5Var) {
        this.module = q5Var;
    }

    public static r5 a(q5 q5Var) {
        return new r5(q5Var);
    }

    public static List<com.disney.wdpro.park.deeplink.u> c(q5 q5Var) {
        return (List) tk0.i.e(q5Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<com.disney.wdpro.park.deeplink.u> get() {
        return c(this.module);
    }
}
