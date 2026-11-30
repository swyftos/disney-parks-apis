package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n94 extends wi0 {
    public final /* synthetic */ tl4 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n94(String str, tl4 tl4Var, int i, long j) {
        super(str, true);
        this.e = tl4Var;
        this.f = i;
        this.g = j;
    }

    @Override // com.snap.camerakit.internal.wi0
    public final long a() {
        try {
            this.e.w.d(this.f, this.g);
            return -1L;
        } catch (IOException e) {
            tl4 tl4Var = this.e;
            ql2 ql2Var = ql2.PROTOCOL_ERROR;
            tl4Var.n(ql2Var, ql2Var, e);
            return -1L;
        }
    }
}
