package com.snap.camerakit.internal;

import com.venuenext.vnlocationservice.Analytics;
import java.io.EOFException;
import java.util.Arrays;
import kotlin.UByte;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cj2 {
    public final ox3 b;
    public boolean d;
    public int h;
    public int i;
    public final boolean a = true;
    public int c = IntCompanionObject.MAX_VALUE;
    public int e = ConstantsKt.DEFAULT_BLOCK_SIZE;
    public v45[] f = new v45[8];
    public int g = 7;

    public cj2(ox3 ox3Var) {
        this.b = ox3Var;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.f.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.g;
                if (length < i2 || i <= 0) {
                    break;
                }
                v45 v45Var = this.f[length];
                vc0.d(v45Var);
                i -= v45Var.c;
                int i4 = this.i;
                v45 v45Var2 = this.f[length];
                vc0.d(v45Var2);
                this.i = i4 - v45Var2.c;
                this.h--;
                i3++;
                length--;
            }
            v45[] v45VarArr = this.f;
            int i5 = i2 + 1;
            System.arraycopy(v45VarArr, i5, v45VarArr, i5 + i3, this.h);
            v45[] v45VarArr2 = this.f;
            int i6 = this.g + 1;
            Arrays.fill(v45VarArr2, i6, i6 + i3, (Object) null);
            this.g += i3;
        }
    }

    public final void b(int i, int i2, int i3) {
        if (i < i2) {
            this.b.b0(i | i3);
            return;
        }
        this.b.b0(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            this.b.b0(128 | (i4 & n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER));
            i4 >>>= 7;
        }
        this.b.b0(i4);
    }

    public final void c(yn3 yn3Var) throws EOFException {
        vc0.j(yn3Var, Analytics.DataStore.COLUMN);
        if (this.a) {
            int[] iArr = im4.a;
            int iH = yn3Var.h();
            long j = 0;
            for (int i = 0; i < iH; i++) {
                byte bA = yn3Var.a(i);
                byte[] bArr = bf3.a;
                j += (long) im4.b[bA & UByte.MAX_VALUE];
            }
            if (((int) ((j + ((long) 7)) >> 3)) < yn3Var.h()) {
                ox3 ox3Var = new ox3();
                int[] iArr2 = im4.a;
                int iH2 = yn3Var.h();
                long j2 = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < iH2; i3++) {
                    byte bA2 = yn3Var.a(i3);
                    byte[] bArr2 = bf3.a;
                    int i4 = bA2 & UByte.MAX_VALUE;
                    int i5 = im4.a[i4];
                    byte b = im4.b[i4];
                    j2 = (j2 << b) | ((long) i5);
                    i2 += b;
                    while (i2 >= 8) {
                        i2 -= 8;
                        ox3Var.b0((int) (j2 >> i2));
                    }
                }
                if (i2 > 0) {
                    ox3Var.b0((int) ((255 >>> i2) | (j2 << (8 - i2))));
                }
                yn3 yn3VarJ0 = ox3Var.j0(ox3Var.b);
                b(yn3VarJ0.h(), n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER, n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                yn3VarJ0.e(this.b, yn3VarJ0.h());
                return;
            }
        }
        b(yn3Var.h(), n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER, 0);
        yn3Var.e(this.b, yn3Var.h());
    }

    public final void d(v45 v45Var) {
        int i = v45Var.c;
        int i2 = this.e;
        if (i > i2) {
            v45[] v45VarArr = this.f;
            Arrays.fill(v45VarArr, 0, v45VarArr.length, (Object) null);
            this.g = this.f.length - 1;
            this.h = 0;
            this.i = 0;
            return;
        }
        a((this.i + i) - i2);
        int i3 = this.h + 1;
        v45[] v45VarArr2 = this.f;
        if (i3 > v45VarArr2.length) {
            v45[] v45VarArr3 = new v45[v45VarArr2.length * 2];
            System.arraycopy(v45VarArr2, 0, v45VarArr3, v45VarArr2.length, v45VarArr2.length);
            this.g = this.f.length - 1;
            this.f = v45VarArr3;
        }
        int i4 = this.g;
        this.g = i4 - 1;
        this.f[i4] = v45Var;
        this.h++;
        this.i += i;
    }
}
