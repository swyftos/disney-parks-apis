package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ri0 implements pq2 {
    public final /* synthetic */ fn1 a;
    public final /* synthetic */ String b;

    public ri0(fn1 fn1Var, String str) {
        this.a = fn1Var;
        this.b = str;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            return lt5.a;
        }
        bd4 bd4Var = (bd4) this.a.i.getValue();
        bd4Var.getClass();
        return new ke2(bd4Var).m(m13.a).q0(kb3.a).q0(new or2(this.b));
    }
}
