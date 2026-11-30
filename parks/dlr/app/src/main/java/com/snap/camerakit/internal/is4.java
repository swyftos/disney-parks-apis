package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class is4 extends dx2 {
    public String[] c = vr5.b;

    public is4() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if (this.c.length <= 0) {
            return iA;
        }
        int i = 0;
        int iA2 = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.c;
            if (i >= strArr.length) {
                return iA + iA2 + i2;
            }
            String str = strArr[i];
            if (str != null) {
                i2++;
                int i3 = py4.i(str);
                iA2 = py4.a(i3) + i3 + iA2;
            }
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
            if (iP == 10) {
                int iA = vr5.a(sw2Var, 10);
                String[] strArr = this.c;
                int length = strArr == null ? 0 : strArr.length;
                int i = iA + length;
                String[] strArr2 = new String[i];
                if (length != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length);
                }
                while (length < i - 1) {
                    strArr2[length] = sw2Var.o();
                    sw2Var.p();
                    length++;
                }
                strArr2[length] = sw2Var.o();
                this.c = strArr2;
            } else if (!d(sw2Var, iP)) {
                break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        String[] strArr = this.c;
        if (strArr != null && strArr.length > 0) {
            int i = 0;
            while (true) {
                String[] strArr2 = this.c;
                if (i >= strArr2.length) {
                    break;
                }
                String str = strArr2[i];
                if (str != null) {
                    py4Var.w(1, 2);
                    py4Var.t(str);
                }
                i++;
            }
        }
        super.c(py4Var);
    }
}
