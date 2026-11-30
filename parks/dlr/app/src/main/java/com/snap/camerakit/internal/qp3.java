package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qp3 extends i61 {
    public Object[] d;
    public int e;

    public qp3(int i) {
        super(i);
        this.d = new Object[xz3.h(i)];
    }

    public final xz3 f() {
        xz3 xz3VarG;
        int i = this.b;
        if (i == 0) {
            return lq.i;
        }
        if (i == 1) {
            return new if2(this.a[0]);
        }
        if (this.d == null || xz3.h(i) != this.d.length) {
            xz3VarG = xz3.g(this.b, this.a);
            this.b = xz3VarG.size();
        } else {
            int i2 = this.b;
            Object[] objArrCopyOf = this.a;
            int length = objArrCopyOf.length;
            if (i2 < (length >> 1) + (length >> 2)) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i2);
            }
            int i3 = this.e;
            Object[] objArr = this.d;
            xz3VarG = new lq(objArrCopyOf, i3, objArr, objArr.length - 1, this.b);
        }
        this.c = true;
        this.d = null;
        return xz3VarG;
    }

    @Override // com.snap.camerakit.internal.ig1
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final qp3 b(Object obj) {
        obj.getClass();
        if (this.d != null) {
            int iH = xz3.h(this.b);
            Object[] objArr = this.d;
            if (iH <= objArr.length) {
                int length = objArr.length - 1;
                int iHashCode = obj.hashCode();
                int iA = yx3.a(iHashCode);
                while (true) {
                    int i = iA & length;
                    Object[] objArr2 = this.d;
                    Object obj2 = objArr2[i];
                    if (obj2 == null) {
                        objArr2[i] = obj;
                        this.e += iHashCode;
                        d(obj);
                        return this;
                    }
                    if (obj2.equals(obj)) {
                        return this;
                    }
                    iA = i + 1;
                }
            }
        }
        this.d = null;
        d(obj);
        return this;
    }
}
