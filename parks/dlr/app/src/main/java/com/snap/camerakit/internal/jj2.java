package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jj2 extends wi0 {
    public final /* synthetic */ tl4 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ox3 g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj2(String str, tl4 tl4Var, int i, ox3 ox3Var, int i2, boolean z) {
        super(str, true);
        this.e = tl4Var;
        this.f = i;
        this.g = ox3Var;
        this.h = i2;
    }

    @Override // com.snap.camerakit.internal.wi0
    public final long a() {
        try {
            r23 r23Var = this.e.k;
            ox3 ox3Var = this.g;
            int i = this.h;
            r23Var.getClass();
            ox3Var.v0(i);
            this.e.w.b(this.f, ql2.CANCEL);
            synchronized (this.e) {
                this.e.y.remove(Integer.valueOf(this.f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
