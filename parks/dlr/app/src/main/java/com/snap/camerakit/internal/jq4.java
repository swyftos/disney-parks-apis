package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jq4 implements qo2 {
    public final AtomicReference a;
    public final ry2 b;

    public jq4(AtomicReference atomicReference, ry2 ry2Var) {
        this.a = atomicReference;
        this.b = ry2Var;
    }

    @Override // com.snap.camerakit.internal.qo2
    public final void d(ik3 ik3Var) {
        kg4 kg4Var;
        k83[] k83VarArr;
        k83[] k83VarArr2;
        while (true) {
            kg4Var = (kg4) this.a.get();
            if (kg4Var != null) {
                break;
            }
            kg4 kg4Var2 = new kg4(this.b.call(), this.a);
            if (a0.d1.a(this.a, (Object) null, kg4Var2)) {
                kg4Var = kg4Var2;
                break;
            }
        }
        k83 k83Var = new k83(kg4Var, ik3Var);
        ik3Var.c(k83Var);
        do {
            k83VarArr = (k83[]) kg4Var.c.get();
            if (k83VarArr == kg4.g) {
                break;
            }
            int length = k83VarArr.length;
            k83VarArr2 = new k83[length + 1];
            System.arraycopy(k83VarArr, 0, k83VarArr2, 0, length);
            k83VarArr2[length] = k83Var;
        } while (!a0.d1.a(kg4Var.c, k83VarArr, k83VarArr2));
        if (k83Var.d) {
            kg4Var.b(k83Var);
        } else {
            kg4Var.a.b(k83Var);
        }
    }
}
