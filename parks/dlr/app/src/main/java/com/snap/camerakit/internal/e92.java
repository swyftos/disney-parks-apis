package com.snap.camerakit.internal;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.UByte;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e92 {
    public final t41 b;
    public final ArrayList a = new ArrayList();
    public se5[] e = new se5[8];
    public int f = 7;
    public int g = 0;
    public int h = 0;
    public int c = ConstantsKt.DEFAULT_BLOCK_SIZE;
    public int d = ConstantsKt.DEFAULT_BLOCK_SIZE;

    public e92(dp5 dp5Var) {
        this.b = new t41(dp5Var);
    }

    public final int a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.e.length;
            while (true) {
                length--;
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                int i4 = this.e[length].c;
                i -= i4;
                this.h -= i4;
                this.g--;
                i3++;
            }
            se5[] se5VarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(se5VarArr, i5, se5VarArr, i5 + i3, this.g);
            this.f += i3;
        }
        return i3;
    }

    public final int b(int i, int i2) throws EOFException {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            t41 t41Var = this.b;
            t41Var.w(1L);
            byte bK0 = t41Var.b.K0();
            int i5 = bK0 & UByte.MAX_VALUE;
            if ((bK0 & ByteCompanionObject.MIN_VALUE) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (bK0 & ByteCompanionObject.MAX_VALUE) << i4;
            i4 += 7;
        }
    }

    public final yn3 c() throws EOFException {
        t41 t41Var = this.b;
        t41Var.w(1L);
        byte bK0 = t41Var.b.K0();
        int i = bK0 & UByte.MAX_VALUE;
        boolean z = (bK0 & ByteCompanionObject.MIN_VALUE) == 128;
        int iB = b(i, n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER);
        if (!z) {
            t41 t41Var2 = this.b;
            long j = iB;
            t41Var2.w(j);
            return t41Var2.b.j0(j);
        }
        dw4 dw4Var = dw4.d;
        t41 t41Var3 = this.b;
        long j2 = iB;
        t41Var3.w(j2);
        byte[] bArrD0 = t41Var3.b.d0(j2);
        dw4Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ba4 ba4Var = dw4Var.a;
        int i2 = 0;
        int i3 = 0;
        for (byte b : bArrD0) {
            i2 = (i2 << 8) | (b & UByte.MAX_VALUE);
            i3 += 8;
            while (i3 >= 8) {
                ba4Var = ba4Var.a[(i2 >>> (i3 - 8)) & 255];
                if (ba4Var.a == null) {
                    byteArrayOutputStream.write(ba4Var.b);
                    i3 -= ba4Var.c;
                    ba4Var = dw4Var.a;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            ba4 ba4Var2 = ba4Var.a[(i2 << (8 - i3)) & 255];
            if (ba4Var2.a != null || ba4Var2.c > i3) {
                break;
            }
            byteArrayOutputStream.write(ba4Var2.b);
            i3 -= ba4Var2.c;
            ba4Var = dw4Var.a;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        yn3 yn3Var = yn3.d;
        return si2.b(byteArray);
    }

    public final void d(se5 se5Var) {
        this.a.add(se5Var);
        int i = se5Var.c;
        int i2 = this.d;
        if (i > i2) {
            Arrays.fill(this.e, (Object) null);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        a((this.h + i) - i2);
        int i3 = this.g + 1;
        se5[] se5VarArr = this.e;
        if (i3 > se5VarArr.length) {
            se5[] se5VarArr2 = new se5[se5VarArr.length * 2];
            System.arraycopy(se5VarArr, 0, se5VarArr2, se5VarArr.length, se5VarArr.length);
            this.f = this.e.length - 1;
            this.e = se5VarArr2;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        this.e[i4] = se5Var;
        this.g++;
        this.h += i;
    }

    public final yn3 e(int i) throws IOException {
        if (i >= 0) {
            se5[] se5VarArr = ld3.b;
            if (i <= se5VarArr.length - 1) {
                return se5VarArr[i].a;
            }
        }
        int length = this.f + 1 + (i - ld3.b.length);
        if (length >= 0) {
            se5[] se5VarArr2 = this.e;
            if (length < se5VarArr2.length) {
                return se5VarArr2[length].a;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }
}
