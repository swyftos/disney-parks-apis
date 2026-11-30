package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lp1 extends wi0 {
    public final /* synthetic */ tl4 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp1(String str, tl4 tl4Var, int i, int i2) {
        super(str, true);
        this.e = tl4Var;
        this.f = i;
        this.g = i2;
    }

    @Override // com.snap.camerakit.internal.wi0
    public final long a() {
        tl4 tl4Var = this.e;
        int i = this.f;
        int i2 = this.g;
        tl4Var.getClass();
        try {
            tl4Var.w.b1(i, i2, true);
            return -1L;
        } catch (IOException e) {
            ql2 ql2Var = ql2.PROTOCOL_ERROR;
            tl4Var.n(ql2Var, ql2Var, e);
            return -1L;
        }
    }
}
