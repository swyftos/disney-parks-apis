package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xu0 {
    public final List a;
    public final int b;
    public final float c;
    public final String d;

    public xu0(List list, int i, float f, String str) {
        this.a = list;
        this.b = i;
        this.c = f;
        this.d = str;
    }

    public static xu0 a(t70 t70Var) throws z11 {
        boolean z;
        boolean z2 = true;
        try {
            t70Var.l(t70Var.b + 21);
            int iP = t70Var.p() & 3;
            int iP2 = t70Var.p();
            int i = t70Var.b;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < iP2; i4++) {
                t70Var.l(t70Var.b + 1);
                int iU = t70Var.u();
                for (int i5 = 0; i5 < iU; i5++) {
                    int iU2 = t70Var.u();
                    i3 += iU2 + 4;
                    t70Var.l(t70Var.b + iU2);
                }
            }
            t70Var.l(i);
            byte[] bArr = new byte[i3];
            float f = 1.0f;
            String strA = null;
            int i6 = 0;
            int i7 = 0;
            while (i6 < iP2) {
                int iP3 = t70Var.p() & n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER;
                int iU3 = t70Var.u();
                int i8 = i2;
                while (i8 < iU3) {
                    int iU4 = t70Var.u();
                    z = z2;
                    try {
                        System.arraycopy(c26.a, i2, bArr, i7, 4);
                        int i9 = i7 + 4;
                        System.arraycopy(t70Var.a, t70Var.b, bArr, i9, iU4);
                        if (iP3 == 33 && i8 == 0) {
                            fi5 fi5VarA = c26.a(bArr, i9, i9 + iU4);
                            f = fi5VarA.g;
                            strA = nm2.a(fi5VarA.a, fi5VarA.b, fi5VarA.c, fi5VarA.d, fi5VarA.e, fi5VarA.f);
                        }
                        i7 = i9 + iU4;
                        t70Var.l(t70Var.b + iU4);
                        i8++;
                        z2 = z;
                        iP = iP;
                        i2 = 0;
                    } catch (ArrayIndexOutOfBoundsException e) {
                        e = e;
                        boolean z3 = z;
                        throw new z11("Error parsing HEVC config", e, z3, z3 ? 1 : 0);
                    }
                }
                i6++;
                i2 = 0;
            }
            z = z2;
            return new xu0(i3 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iP + 1, f, strA);
        } catch (ArrayIndexOutOfBoundsException e2) {
            e = e2;
            z = z2;
        }
    }
}
