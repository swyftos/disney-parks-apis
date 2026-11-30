package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sd3 extends wi0 {
    public final /* synthetic */ tl4 e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd3(String str, tl4 tl4Var, int i, ql2 ql2Var) {
        super(str, true);
        this.e = tl4Var;
        this.f = i;
    }

    @Override // com.snap.camerakit.internal.wi0
    public final long a() {
        this.e.k.getClass();
        synchronized (this.e) {
            this.e.y.remove(Integer.valueOf(this.f));
        }
        return -1L;
    }
}
