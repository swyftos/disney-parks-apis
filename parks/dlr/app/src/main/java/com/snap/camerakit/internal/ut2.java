package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ut2 extends wi0 {
    public final /* synthetic */ tl4 e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut2(String str, tl4 tl4Var, int i, List list, boolean z) {
        super(str, true);
        this.e = tl4Var;
        this.f = i;
    }

    @Override // com.snap.camerakit.internal.wi0
    public final long a() {
        this.e.k.getClass();
        try {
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
