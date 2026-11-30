package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t13 implements pq2 {
    public final /* synthetic */ mm2 a;

    public t13(mm2 mm2Var) {
        this.a = mm2Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            return this.a;
        }
        yb6 yb6Var = yb6.ALL_MEDIAS;
        mm2 mm2Var = this.a;
        if (mm2Var instanceof j22) {
            return new j22(((j22) mm2Var).a, new q8(yb6Var));
        }
        if (mm2Var instanceof gs1) {
            return new gs1(((gs1) mm2Var).a, new q8(yb6Var));
        }
        if (!(mm2Var instanceof hc2)) {
            throw new vh3();
        }
        return new hc2(((hc2) mm2Var).a, new q8(yb6Var));
    }
}
