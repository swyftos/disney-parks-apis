package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ti0 extends dx2 {
    public int[] c = vr5.a;

    public ti0() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        int[] iArr = this.c;
        if (iArr == null || iArr.length <= 0) {
            return iA;
        }
        int i = 0;
        int iA2 = 0;
        while (true) {
            int[] iArr2 = this.c;
            if (i >= iArr2.length) {
                return iA + iA2 + iArr2.length;
            }
            int i2 = iArr2[i];
            iA2 += i2 >= 0 ? py4.a(i2) : 10;
            i++;
        }
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP == 0) {
                break;
            }
            if (iP == 8) {
                int iA = vr5.a(sw2Var, 8);
                int[] iArr = this.c;
                int length = iArr.length;
                int i = iA + length;
                int[] iArr2 = new int[i];
                if (length != 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, length);
                }
                while (length < i - 1) {
                    iArr2[length] = sw2Var.m();
                    sw2Var.p();
                    length++;
                }
                iArr2[length] = sw2Var.m();
                this.c = iArr2;
            } else if (iP == 10) {
                int iB = sw2Var.b(sw2Var.m());
                int i2 = sw2Var.d;
                int i3 = 0;
                while (sw2Var.a() > 0) {
                    sw2Var.m();
                    i3++;
                }
                sw2Var.f(i2);
                int[] iArr3 = this.c;
                int length2 = iArr3.length;
                int i4 = i3 + length2;
                int[] iArr4 = new int[i4];
                if (length2 != 0) {
                    System.arraycopy(iArr3, 0, iArr4, 0, length2);
                }
                while (length2 < i4) {
                    iArr4[length2] = sw2Var.m();
                    length2++;
                }
                this.c = iArr4;
                sw2Var.f = iB;
                sw2Var.q();
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        int[] iArr = this.c;
        if (iArr != null && iArr.length > 0) {
            int i = 0;
            while (true) {
                int[] iArr2 = this.c;
                if (i >= iArr2.length) {
                    break;
                }
                int i2 = iArr2[i];
                py4Var.w(1, 0);
                py4Var.z(i2);
                i++;
            }
        }
        super.c(py4Var);
    }
}
