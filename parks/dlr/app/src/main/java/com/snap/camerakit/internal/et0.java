package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class et0 extends dx2 {
    public rd2[] c;

    public et0() {
        if (rd2.f == null) {
            synchronized (a12.b) {
                try {
                    if (rd2.f == null) {
                        rd2.f = new rd2[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.c = rd2.f;
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        rd2[] rd2VarArr = this.c;
        if (rd2VarArr != null && rd2VarArr.length > 0) {
            int i = 0;
            while (true) {
                rd2[] rd2VarArr2 = this.c;
                if (i >= rd2VarArr2.length) {
                    break;
                }
                rd2 rd2Var = rd2VarArr2[i];
                if (rd2Var != null) {
                    iA = py4.f(1, rd2Var) + iA;
                }
                i++;
            }
        }
        return iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 10) {
                int iA = vr5.a(sw2Var, 10);
                rd2[] rd2VarArr = this.c;
                int length = rd2VarArr == null ? 0 : rd2VarArr.length;
                int i = iA + length;
                rd2[] rd2VarArr2 = new rd2[i];
                if (length != 0) {
                    System.arraycopy(rd2VarArr, 0, rd2VarArr2, 0, length);
                }
                while (length < i - 1) {
                    rd2 rd2Var = new rd2();
                    rd2VarArr2[length] = rd2Var;
                    sw2Var.c(rd2Var);
                    sw2Var.p();
                    length++;
                }
                rd2 rd2Var2 = new rd2();
                rd2VarArr2[length] = rd2Var2;
                sw2Var.c(rd2Var2);
                this.c = rd2VarArr2;
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) {
        rd2[] rd2VarArr = this.c;
        if (rd2VarArr != null && rd2VarArr.length > 0) {
            int i = 0;
            while (true) {
                rd2[] rd2VarArr2 = this.c;
                if (i >= rd2VarArr2.length) {
                    break;
                }
                rd2 rd2Var = rd2VarArr2[i];
                if (rd2Var != null) {
                    py4Var.s(1, rd2Var);
                }
                i++;
            }
        }
        super.c(py4Var);
    }
}
