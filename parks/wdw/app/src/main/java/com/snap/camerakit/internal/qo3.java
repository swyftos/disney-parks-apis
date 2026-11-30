package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes31.dex */
public final class qo3 extends wi0 {
    public final /* synthetic */ tl4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo3(String str, tl4 tl4Var) {
        super(str, true);
        this.e = tl4Var;
    }

    @Override // com.snap.camerakit.internal.wi0
    public final long a() {
        tl4 tl4Var = this.e;
        tl4Var.getClass();
        try {
            tl4Var.w.Y0(2, 0, false);
            return -1L;
        } catch (IOException e) {
            ql2 ql2Var = ql2.PROTOCOL_ERROR;
            tl4Var.m(ql2Var, ql2Var, e);
            return -1L;
        }
    }
}
