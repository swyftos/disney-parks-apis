package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class or2 implements pq2 {
    public final /* synthetic */ String a;

    public or2(String str) {
        this.a = str;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        su2 su2Var = (su2) obj;
        vc0.j(su2Var, "it");
        if (su2Var instanceof jk2) {
            String str = this.a;
            tb0 tb0Var = ((jk2) su2Var).a;
            vc0.j(tb0Var, "lensId");
            return new jk2(tb0Var, str);
        }
        if (su2Var instanceof fg1) {
            return new fg1(this.a, ((fg1) su2Var).a);
        }
        if (su2Var instanceof iq1) {
            return new iq1(this.a);
        }
        if (!(su2Var instanceof h02)) {
            throw new vh3();
        }
        String str2 = this.a;
        tb0 tb0Var2 = ((h02) su2Var).a;
        vc0.j(tb0Var2, "lensId");
        return new h02(tb0Var2, str2);
    }
}
