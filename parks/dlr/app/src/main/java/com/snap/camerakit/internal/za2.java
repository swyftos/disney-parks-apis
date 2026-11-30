package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class za2 implements mo2 {
    public final /* synthetic */ gb2 a;

    public za2(gb2 gb2Var) {
        this.a = gb2Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        gb2 gb2Var = this.a;
        gb2Var.d.a(gb2Var.b(new y02(iIntValue)));
    }
}
