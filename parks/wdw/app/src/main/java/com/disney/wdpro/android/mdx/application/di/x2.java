package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: classes32.dex */
public final class x2 implements jm0.e<DestinationCode> {
    private final w2 module;

    private x2(w2 w2Var) {
        this.module = w2Var;
    }

    public static x2 a(w2 w2Var) {
        return new x2(w2Var);
    }

    public static DestinationCode c(w2 w2Var) {
        return (DestinationCode) jm0.i.e(w2Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DestinationCode get() {
        return c(this.module);
    }
}
