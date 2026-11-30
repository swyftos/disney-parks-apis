package com.disney.wdpro.dlr.di;

import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class p1 implements tk0.e<DestinationCode> {
    private final a1 module;

    private p1(a1 a1Var) {
        this.module = a1Var;
    }

    public static p1 a(a1 a1Var) {
        return new p1(a1Var);
    }

    public static DestinationCode c(a1 a1Var) {
        return (DestinationCode) tk0.i.e(a1Var.q());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DestinationCode get() {
        return c(this.module);
    }
}
