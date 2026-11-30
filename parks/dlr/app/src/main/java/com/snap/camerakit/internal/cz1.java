package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.UByte;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cz1 {
    public final t41 c;
    public int f;
    public int g;
    public int a = ConstantsKt.DEFAULT_BLOCK_SIZE;
    public final ArrayList b = new ArrayList();
    public v45[] d = new v45[8];
    public int e = 7;

    public cz1(i96 i96Var) {
        this.c = new t41(i96Var);
    }

    public final int a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.d.length;
            while (true) {
                length--;
                i2 = this.e;
                if (length < i2 || i <= 0) {
                    break;
                }
                v45 v45Var = this.d[length];
                vc0.d(v45Var);
                int i4 = v45Var.c;
                i -= i4;
                this.g -= i4;
                this.f--;
                i3++;
            }
            v45[] v45VarArr = this.d;
            int i5 = i2 + 1;
            System.arraycopy(v45VarArr, i5, v45VarArr, i5 + i3, this.f);
            this.e += i3;
        }
        return i3;
    }

    public final int b(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            t41 t41Var = this.c;
            t41Var.w(1L);
            byte bK0 = t41Var.b.K0();
            byte[] bArr = bf3.a;
            int i5 = bK0 & UByte.MAX_VALUE;
            if ((bK0 & ByteCompanionObject.MIN_VALUE) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (bK0 & ByteCompanionObject.MAX_VALUE) << i4;
            i4 += 7;
        }
    }

    public final yn3 c() {
        t41 t41Var = this.c;
        t41Var.w(1L);
        byte bK0 = t41Var.b.K0();
        byte[] bArr = bf3.a;
        int i = bK0 & UByte.MAX_VALUE;
        int i2 = 0;
        boolean z = (bK0 & ByteCompanionObject.MIN_VALUE) == 128;
        long jB = b(i, n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER);
        if (!z) {
            t41 t41Var2 = this.c;
            t41Var2.w(jB);
            return t41Var2.b.j0(jB);
        }
        ox3 ox3Var = new ox3();
        int[] iArr = im4.a;
        t41 t41Var3 = this.c;
        vc0.j(t41Var3, "source");
        kz3 kz3Var = im4.c;
        int i3 = 0;
        for (long j = 0; j < jB; j++) {
            t41Var3.w(1L);
            byte bK1 = t41Var3.b.K0();
            byte[] bArr2 = bf3.a;
            i2 = (i2 << 8) | (bK1 & UByte.MAX_VALUE);
            i3 += 8;
            while (i3 >= 8) {
                kz3[] kz3VarArr = kz3Var.a;
                vc0.d(kz3VarArr);
                kz3Var = kz3VarArr[(i2 >>> (i3 - 8)) & 255];
                vc0.d(kz3Var);
                if (kz3Var.a == null) {
                    ox3Var.b0(kz3Var.b);
                    i3 -= kz3Var.c;
                    kz3Var = im4.c;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            kz3[] kz3VarArr2 = kz3Var.a;
            vc0.d(kz3VarArr2);
            kz3 kz3Var2 = kz3VarArr2[(i2 << (8 - i3)) & 255];
            vc0.d(kz3Var2);
            if (kz3Var2.a != null || kz3Var2.c > i3) {
                break;
            }
            ox3Var.b0(kz3Var2.b);
            i3 -= kz3Var2.c;
            kz3Var = im4.c;
        }
        return ox3Var.j0(ox3Var.b);
    }

    public final void d(v45 v45Var) {
        this.b.add(v45Var);
        int i = v45Var.c;
        int i2 = this.a;
        if (i > i2) {
            v45[] v45VarArr = this.d;
            Arrays.fill(v45VarArr, 0, v45VarArr.length, (Object) null);
            this.e = this.d.length - 1;
            this.f = 0;
            this.g = 0;
            return;
        }
        a((this.g + i) - i2);
        int i3 = this.f + 1;
        v45[] v45VarArr2 = this.d;
        if (i3 > v45VarArr2.length) {
            v45[] v45VarArr3 = new v45[v45VarArr2.length * 2];
            System.arraycopy(v45VarArr2, 0, v45VarArr3, v45VarArr2.length, v45VarArr2.length);
            this.e = this.d.length - 1;
            this.d = v45VarArr3;
        }
        int i4 = this.e;
        this.e = i4 - 1;
        this.d[i4] = v45Var;
        this.f++;
        this.g += i;
    }

    public final yn3 e(int i) {
        if (i >= 0) {
            v45[] v45VarArr = k33.a;
            if (i <= v45VarArr.length - 1) {
                return v45VarArr[i].a;
            }
        }
        int length = this.e + 1 + (i - k33.a.length);
        if (length >= 0) {
            v45[] v45VarArr2 = this.d;
            if (length < v45VarArr2.length) {
                v45 v45Var = v45VarArr2[length];
                vc0.d(v45Var);
                return v45Var.a;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }
}
