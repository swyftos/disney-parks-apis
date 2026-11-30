package com.snap.camerakit.internal;

import java.util.Arrays;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nt2 {
    public final ox3 a;
    public int c;
    public int e;
    public se5[] b = new se5[8];
    public int d = 7;

    public nt2(ox3 ox3Var) {
        this.a = ox3Var;
    }

    public final void a(int i, int i2, int i3) {
        if (i < i2) {
            this.a.b0(i | i3);
            return;
        }
        this.a.b0(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            this.a.b0(128 | (i4 & n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER));
            i4 >>>= 7;
        }
        this.a.b0(i4);
    }

    public final void b(yn3 yn3Var) {
        a(yn3Var.h(), n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER, 0);
        yn3Var.e(this.a, yn3Var.h());
    }

    public final void c(se5 se5Var) {
        int i;
        int i2 = se5Var.c;
        if (i2 > 4096) {
            Arrays.fill(this.b, (Object) null);
            this.d = this.b.length - 1;
            this.c = 0;
            this.e = 0;
            return;
        }
        int i3 = (this.e + i2) - ConstantsKt.DEFAULT_BLOCK_SIZE;
        if (i3 > 0) {
            int length = this.b.length - 1;
            int i4 = 0;
            while (true) {
                i = this.d;
                if (length < i || i3 <= 0) {
                    break;
                }
                int i5 = this.b[length].c;
                i3 -= i5;
                this.e -= i5;
                this.c--;
                i4++;
                length--;
            }
            se5[] se5VarArr = this.b;
            int i6 = i + 1;
            System.arraycopy(se5VarArr, i6, se5VarArr, i6 + i4, this.c);
            this.d += i4;
        }
        int i7 = this.c + 1;
        se5[] se5VarArr2 = this.b;
        if (i7 > se5VarArr2.length) {
            se5[] se5VarArr3 = new se5[se5VarArr2.length * 2];
            System.arraycopy(se5VarArr2, 0, se5VarArr3, se5VarArr2.length, se5VarArr2.length);
            this.d = this.b.length - 1;
            this.b = se5VarArr3;
        }
        int i8 = this.d;
        this.d = i8 - 1;
        this.b[i8] = se5Var;
        this.c++;
        this.e += i2;
    }
}
