package com.snap.camerakit.internal;

import android.util.Pair;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class lx3 extends ve5 {
    /* JADX WARN: Code duplicated, block: B:79:0x019c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // com.snap.camerakit.internal.ve5
    public final so5 a(k80[] k80VarArr, ct2 ct2Var, i6 i6Var, ps2 ps2Var) throws mi1 {
        boolean z;
        int[] iArr;
        ct2 ct2Var2 = ct2Var;
        boolean z2 = true;
        int[] iArr2 = new int[k80VarArr.length + 1];
        int length = k80VarArr.length + 1;
        ri2[][] ri2VarArr = new ri2[length][];
        int[][][] iArr3 = new int[k80VarArr.length + 1][][];
        int iMax = 0;
        for (int i = 0; i < length; i++) {
            int i2 = ct2Var2.a;
            ri2VarArr[i] = new ri2[i2];
            iArr3[i] = new int[i2][];
        }
        int length2 = k80VarArr.length;
        int[] iArr4 = new int[length2];
        for (int i3 = 0; i3 < length2; i3++) {
            k80VarArr[i3].getClass();
            iArr4[i3] = 8;
        }
        int i4 = 0;
        while (i4 < ct2Var2.a) {
            ri2 ri2Var = ct2Var2.b[i4];
            ?? r8 = el2.d(ri2Var.b[iMax].l) == 5 ? z2 : iMax;
            int length3 = k80VarArr.length;
            boolean z3 = z2;
            int i5 = iMax;
            int i6 = i5;
            while (i5 < k80VarArr.length) {
                k80 k80Var = k80VarArr[i5];
                boolean z4 = z2;
                int i7 = iMax;
                while (i7 < ri2Var.a) {
                    th4 th4Var = ri2Var.b[i7];
                    int[] iArr5 = iArr2;
                    a94 a94Var = (a94) k80Var;
                    a94Var.getClass();
                    int i8 = i7;
                    try {
                        iMax = Math.max(iMax, a94Var.u(a94Var.m, th4Var) & 7);
                        i7 = i8 + 1;
                        iArr2 = iArr5;
                    } catch (xo5 e) {
                        throw a94Var.c(e, th4Var);
                    }
                }
                int[] iArr6 = iArr2;
                boolean z5 = iArr6[i5] == 0 ? z4 : false;
                if (iMax > i6 || (iMax == i6 && r8 != 0 && !z3 && z5)) {
                    z3 = z5;
                    i6 = iMax;
                    length3 = i5;
                }
                i5++;
                z2 = z4;
                iArr2 = iArr6;
                iMax = 0;
            }
            int[] iArr7 = iArr2;
            boolean z6 = z2;
            if (length3 == k80VarArr.length) {
                iArr = new int[ri2Var.a];
            } else {
                k80 k80Var2 = k80VarArr[length3];
                int[] iArr8 = new int[ri2Var.a];
                for (int i9 = 0; i9 < ri2Var.a; i9++) {
                    th4 th4Var2 = ri2Var.b[i9];
                    a94 a94Var2 = (a94) k80Var2;
                    a94Var2.getClass();
                    try {
                        iArr8[i9] = a94Var2.u(a94Var2.m, th4Var2);
                    } catch (xo5 e2) {
                        throw a94Var2.c(e2, th4Var2);
                    }
                }
                iArr = iArr8;
            }
            int i10 = iArr7[length3];
            ri2VarArr[length3][i10] = ri2Var;
            iArr3[length3][i10] = iArr;
            iArr7[length3] = i10 + 1;
            i4++;
            ct2Var2 = ct2Var;
            z2 = z6;
            iArr2 = iArr7;
            iMax = 0;
        }
        int[] iArr9 = iArr2;
        boolean z7 = z2;
        ct2[] ct2VarArr = new ct2[k80VarArr.length];
        String[] strArr = new String[k80VarArr.length];
        int[] iArr10 = new int[k80VarArr.length];
        for (int i11 = 0; i11 < k80VarArr.length; i11++) {
            int i12 = iArr9[i11];
            ct2VarArr[i11] = new ct2((ri2[]) up3.q(i12, ri2VarArr[i11]));
            iArr3[i11] = (int[][]) up3.q(i12, iArr3[i11]);
            strArr[i11] = k80VarArr[i11].k();
            iArr10[i11] = k80VarArr[i11].a;
        }
        hn3 hn3Var = new hn3(iArr10, ct2VarArr, iArr3, new ct2((ri2[]) up3.q(iArr9[k80VarArr.length], ri2VarArr[k80VarArr.length])));
        Pair pairB = b(hn3Var, iArr3, iArr4, i6Var, ps2Var);
        ji0[] ji0VarArr = (ji0[]) pairB.second;
        na2 na2Var = new na2();
        for (int i13 = 0; i13 < hn3Var.a; i13++) {
            ct2 ct2Var3 = hn3Var.c[i13];
            ji0 ji0Var = ji0VarArr[i13];
            for (int i14 = 0; i14 < ct2Var3.a; i14++) {
                ri2 ri2Var2 = ct2Var3.b[i14];
                int i15 = ri2Var2.a;
                int[] iArr11 = new int[i15];
                boolean[] zArr = new boolean[i15];
                for (int i16 = 0; i16 < ri2Var2.a; i16++) {
                    iArr11[i16] = hn3Var.d[i13][i14][i16] & 7;
                    if (ji0Var == null || ji0Var.a != ri2Var2) {
                        z = false;
                    } else {
                        int i17 = 0;
                        while (true) {
                            if (i17 >= ji0Var.b) {
                                i17 = -1;
                                break;
                            }
                            if (ji0Var.c[i17] == i16) {
                                break;
                            }
                            i17++;
                        }
                        if (i17 != -1) {
                            z = z7;
                        } else {
                            z = false;
                        }
                    }
                    zArr[i16] = z;
                }
                na2Var.d(new yy1(ri2Var2, iArr11, hn3Var.b[i13], zArr));
            }
        }
        ct2 ct2Var4 = hn3Var.e;
        for (int i18 = 0; i18 < ct2Var4.a; i18++) {
            ri2 ri2Var3 = ct2Var4.b[i18];
            int[] iArr12 = new int[ri2Var3.a];
            Arrays.fill(iArr12, 0);
            na2Var.d(new yy1(ri2Var3, iArr12, el2.d(ri2Var3.b[0].l), new boolean[ri2Var3.a]));
        }
        return new so5((km4[]) pairB.first, (ji0[]) pairB.second, new a92(na2Var.f()), hn3Var);
    }

    public abstract Pair b(hn3 hn3Var, int[][][] iArr, int[] iArr2, i6 i6Var, ps2 ps2Var);
}
