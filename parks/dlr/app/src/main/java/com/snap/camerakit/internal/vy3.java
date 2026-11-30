package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vy3 extends wi0 {
    public final /* synthetic */ tl4 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ql2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy3(String str, tl4 tl4Var, int i, ql2 ql2Var) {
        super(str, true);
        this.e = tl4Var;
        this.f = i;
        this.g = ql2Var;
    }

    @Override // com.snap.camerakit.internal.wi0
    public final long a() {
        try {
            tl4 tl4Var = this.e;
            int i = this.f;
            ql2 ql2Var = this.g;
            tl4Var.getClass();
            vc0.j(ql2Var, "statusCode");
            tl4Var.w.b(i, ql2Var);
            return -1L;
        } catch (IOException e) {
            tl4 tl4Var2 = this.e;
            ql2 ql2Var2 = ql2.PROTOCOL_ERROR;
            tl4Var2.n(ql2Var2, ql2Var2, e);
            return -1L;
        }
    }
}
