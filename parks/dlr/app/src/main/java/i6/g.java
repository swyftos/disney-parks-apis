package i6;

import androidx.security.crypto.MasterKey;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.google.common.base.s;
import com.google.common.collect.v0;
import h6.t;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class g {
    public static final byte[] a = {0, 0, 0, 1};
    public static final float[] b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object c = new Object();
    private static int[] d = new int[10];

    public static final class a {
        public final int a;
        public final int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public static final class b {
        public final int a;
        public final int b;
        public final int c;

        public b(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    public static final class c {
        public final int a;
        public final boolean b;
        public final int c;
        public final int d;
        public final int[] e;
        public final int f;

        public c(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
            this.a = i;
            this.b = z;
            this.c = i2;
            this.d = i3;
            this.e = iArr;
            this.f = i4;
        }
    }

    public static final class d {
        public final v0<c> a;
        public final int[] b;

        public d(List<c> list, int[] iArr) {
            this.a = v0.r(list);
            this.b = iArr;
        }
    }

    public static final class e {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        public e(int i, int i2, int i3, int i4, int i5) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
        }
    }

    public static final class f {
        public final v0<e> a;
        public final int[] b;

        public f(List<e> list, int[] iArr) {
            this.a = v0.r(list);
            this.b = iArr;
        }
    }

    /* JADX INFO: renamed from: i6.g$g, reason: collision with other inner class name */
    public static final class C0232g {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;

        public C0232g(int i, int i2, int i3, int i4, int i5, int i10, int i11, int i12, int i13) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i10;
            this.g = i11;
            this.h = i12;
            this.i = i13;
        }
    }

    public static final class h {
        public final b a;
        public final int b;
        public final c c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final int k;
        public final float l;
        public final int m;
        public final int n;
        public final int o;
        public final int p;

        public h(b bVar, int i, c cVar, int i2, int i3, int i4, int i5, int i10, int i11, int i12, int i13, float f, int i14, int i15, int i16, int i17) {
            this.a = bVar;
            this.b = i;
            this.c = cVar;
            this.d = i2;
            this.e = i3;
            this.f = i4;
            this.g = i5;
            this.h = i10;
            this.i = i11;
            this.l = f;
            this.m = i14;
            this.n = i15;
            this.o = i16;
            this.p = i17;
            this.j = i12;
            this.k = i13;
        }
    }

    public static final class i {
        public final int a;
        public final int b;
        public final int c;

        public i(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    public static final class j {
        public final v0<i> a;
        public final int[] b;

        public j(List<i> list, int[] iArr) {
            this.a = v0.r(list);
            this.b = iArr;
        }
    }

    public static final class k {
        public final b a;
        public final v0<a> b;
        public final d c;
        public final f d;
        public final j e;

        public k(b bVar, List<a> list, d dVar, f fVar, j jVar) {
            this.a = bVar;
            this.b = list != null ? v0.r(list) : v0.y();
            this.c = dVar;
            this.d = fVar;
            this.e = jVar;
        }
    }

    public static final class l {
        public final int a;
        public final int b;
        public final boolean c;

        public l(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = z;
        }
    }

    public static final class m {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final float h;
        public final int i;
        public final int j;
        public final boolean k;
        public final boolean l;
        public final int m;
        public final int n;
        public final int o;
        public final boolean p;
        public final int q;
        public final int r;
        public final int s;
        public final int t;

        public m(int i, int i2, int i3, int i4, int i5, int i10, int i11, float f, int i12, int i13, boolean z, boolean z2, int i14, int i15, int i16, boolean z3, int i17, int i18, int i19, int i20) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i10;
            this.g = i11;
            this.h = f;
            this.i = i12;
            this.j = i13;
            this.k = z;
            this.l = z2;
            this.m = i14;
            this.n = i15;
            this.o = i16;
            this.p = z3;
            this.q = i17;
            this.r = i18;
            this.s = i19;
            this.t = i20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static k A(i6.i iVar, b bVar) {
        int[] iArr;
        int i2;
        int i3;
        j jVarY;
        int i4;
        int i5;
        int i10;
        int[] iArr2;
        v0 v0Var;
        int i11;
        boolean[][] zArr;
        int[] iArr3;
        int i12;
        iVar.m(4);
        boolean zE = iVar.e();
        boolean zE2 = iVar.e();
        int iF = iVar.f(6);
        int i13 = iF + 1;
        int iF2 = iVar.f(3);
        iVar.m(17);
        c cVarR = r(iVar, true, iF2, null);
        boolean z = false;
        for (int i14 = iVar.e() ? 0 : iF2; i14 <= iF2; i14++) {
            iVar.i();
            iVar.i();
            iVar.i();
        }
        int iF3 = iVar.f(6);
        int i15 = iVar.i() + 1;
        d dVar = new d(v0.z(cVarR), new int[1]);
        Object[] objArr = i13 >= 2 && i15 >= 2;
        Object[] objArr2 = zE && zE2;
        int i16 = iF3 + 1;
        Object[] objArr3 = i16 >= i13;
        if (objArr != true || objArr2 != true || objArr3 != true) {
            return new k(bVar, null, dVar, null, null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) cls, i15, i16);
        int i17 = 1;
        int[] iArr5 = new int[i15];
        int[] iArr6 = new int[i15];
        iArr4[0][0] = 0;
        iArr5[0] = 1;
        iArr6[0] = 0;
        for (int i18 = 1; i18 < i15; i18++) {
            int i19 = 0;
            for (int i20 = 0; i20 <= iF3; i20++) {
                if (iVar.e()) {
                    iArr4[i18][i19] = i20;
                    iArr6[i18] = i20;
                    i19++;
                }
                iArr5[i18] = i19;
            }
        }
        if (iVar.e()) {
            iVar.m(64);
            if (iVar.e()) {
                iVar.i();
            }
            int i21 = iVar.i();
            int i22 = 0;
            while (i22 < i21) {
                iVar.i();
                if (i22 == 0 || iVar.e()) {
                    z = true;
                }
                G(iVar, z, iF2);
                i22++;
                z = false;
            }
        }
        if (!iVar.e()) {
            return new k(bVar, null, dVar, null, null);
        }
        iVar.b();
        c cVarR2 = r(iVar, false, iF2, cVarR);
        boolean zE3 = iVar.e();
        int i23 = 6;
        boolean[] zArr2 = new boolean[16];
        int i24 = 0;
        for (int i25 = 0; i25 < 16; i25++) {
            boolean zE4 = iVar.e();
            zArr2[i25] = zE4;
            if (zE4) {
                i24++;
            }
        }
        if (i24 == 0 || !zArr2[1]) {
            return new k(bVar, null, dVar, null, null);
        }
        int[] iArr7 = new int[i24];
        for (int i26 = 0; i26 < i24 - (zE3 ? 1 : 0); i26++) {
            iArr7[i26] = iVar.f(3);
        }
        int[] iArr8 = new int[i24 + 1];
        if (zE3) {
            int i27 = 1;
            while (i27 < i24) {
                int[] iArr9 = iArr8;
                for (int i28 = 0; i28 < i27; i28++) {
                    iArr9[i27] = iArr9[i27] + iArr7[i28] + 1;
                }
                i27++;
                iArr8 = iArr9;
            }
            iArr = iArr8;
            iArr[i24] = 6;
        } else {
            iArr = iArr8;
        }
        int[][] iArr10 = (int[][]) Array.newInstance((Class<?>) cls, i13, i24);
        int[] iArr11 = new int[i13];
        iArr11[0] = 0;
        boolean zE5 = iVar.e();
        int i29 = 1;
        while (i29 < i13) {
            if (zE5) {
                i12 = i29;
                iArr11[i12] = iVar.f(i23);
            } else {
                i12 = i29;
                iArr11[i12] = i12;
            }
            if (zE3) {
                int i30 = 0;
                while (i30 < i24) {
                    int i31 = i30 + 1;
                    iArr10[i12][i30] = (iArr11[i12] & ((1 << iArr[i31]) - 1)) >> iArr[i30];
                    i30 = i31;
                }
            } else {
                int i32 = 0;
                while (i32 < i24) {
                    int i33 = i32;
                    iArr10[i12][i33] = iVar.f(iArr7[i32] + 1);
                    i32 = i33 + 1;
                }
            }
            i29 = i12 + 1;
            i23 = 6;
        }
        int[] iArr12 = new int[i16];
        int i34 = 1;
        int i35 = 0;
        while (i35 < i13) {
            iArr12[iArr11[i35]] = -1;
            int[] iArr13 = iArr12;
            int i36 = 0;
            int i37 = 0;
            while (i36 < 16) {
                if (zArr2[i36]) {
                    if (i36 == i17) {
                        iArr13[iArr11[i35]] = iArr10[i35][i37];
                    }
                    i37++;
                }
                i36++;
                i17 = 1;
            }
            if (i35 > 0) {
                int i38 = 0;
                while (true) {
                    if (i38 >= i35) {
                        i34++;
                        break;
                    }
                    int i39 = i38;
                    if (iArr13[iArr11[i35]] == iArr13[iArr11[i38]]) {
                        break;
                    }
                    i38 = i39 + 1;
                }
            }
            i35++;
            iArr12 = iArr13;
            i17 = 1;
        }
        int[] iArr14 = iArr12;
        int iF4 = iVar.f(4);
        if (i34 < 2 || iF4 == 0) {
            return new k(bVar, null, dVar, null, null);
        }
        int[] iArr15 = new int[i34];
        for (int i40 = 0; i40 < i34; i40++) {
            iArr15[i40] = iVar.f(iF4);
        }
        int[] iArr16 = new int[i16];
        int i41 = 0;
        while (i41 < i13) {
            int[] iArr17 = iArr16;
            iArr17[Math.min(iArr11[i41], iF3)] = i41;
            i41++;
            iArr16 = iArr17;
        }
        int[] iArr18 = iArr16;
        v0.a aVarM = v0.m();
        int i42 = 0;
        while (i42 <= iF3) {
            int i43 = i34;
            int[] iArr19 = iArr6;
            int iMin = Math.min(iArr14[i42], i43 - 1);
            aVarM.i(new a(iArr18[i42], iMin >= 0 ? iArr15[iMin] : -1));
            i42++;
            i34 = i43;
            iArr6 = iArr19;
            iArr15 = iArr15;
        }
        int[] iArr20 = iArr6;
        v0 v0VarM = aVarM.m();
        if (((a) v0VarM.get(0)).b == -1) {
            return new k(bVar, null, dVar, null, null);
        }
        int i44 = 1;
        while (true) {
            if (i44 > iF3) {
                i2 = -1;
                i3 = -1;
                break;
            }
            i2 = -1;
            if (((a) v0VarM.get(i44)).b != -1) {
                i3 = i44;
                break;
            }
            i44++;
        }
        if (i3 == i2) {
            return new k(bVar, null, dVar, null, null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr3 = (boolean[][]) Array.newInstance((Class<?>) cls2, i13, i13);
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i13, i13);
        int i45 = 1;
        while (i45 < i13) {
            boolean[][] zArr5 = zArr4;
            for (int i46 = 0; i46 < i45; i46++) {
                boolean[] zArr6 = zArr3[i45];
                boolean[] zArr7 = zArr5[i45];
                boolean zE6 = iVar.e();
                zArr7[i46] = zE6;
                zArr6[i46] = zE6;
            }
            i45++;
            zArr4 = zArr5;
        }
        boolean[][] zArr8 = zArr4;
        for (int i47 = 1; i47 < i13; i47++) {
            int i48 = 0;
            while (i48 < iF) {
                int[] iArr21 = iArr11;
                for (int i49 = 0; i49 < i47; i49++) {
                    boolean[] zArr9 = zArr8[i47];
                    if (zArr9[i49] && zArr8[i49][i48]) {
                        zArr9[i48] = true;
                        break;
                    }
                }
                i48++;
                iArr11 = iArr21;
            }
        }
        int[] iArr22 = iArr11;
        int[] iArr23 = new int[i16];
        for (int i50 = 0; i50 < i13; i50++) {
            int i51 = 0;
            for (int i52 = 0; i52 < i50; i52++) {
                i51 += zArr3[i50][i52] ? 1 : 0;
            }
            iArr23[iArr22[i50]] = i51;
        }
        int i53 = 0;
        for (int i54 = 0; i54 < i13; i54++) {
            if (iArr23[iArr22[i54]] == 0) {
                i53++;
            }
        }
        if (i53 > 1) {
            return new k(bVar, null, dVar, null, null);
        }
        int[] iArr24 = new int[i13];
        int[] iArr25 = new int[i15];
        if (iVar.e()) {
            int i55 = 0;
            while (i55 < i13) {
                int i56 = i55;
                iArr24[i56] = iVar.f(3);
                i55 = i56 + 1;
            }
        } else {
            Arrays.fill(iArr24, 0, i13, iF2);
        }
        int i57 = 0;
        while (i57 < i15) {
            int i58 = i57;
            boolean[][] zArr10 = zArr3;
            int[] iArr26 = iArr24;
            int iMax = 0;
            for (int i59 = 0; i59 < iArr5[i58]; i59++) {
                iMax = Math.max(iMax, iArr26[((a) v0VarM.get(iArr4[i58][i59])).a]);
            }
            iArr25[i58] = iMax + 1;
            i57 = i58 + 1;
            iArr24 = iArr26;
            zArr3 = zArr10;
        }
        boolean[][] zArr11 = zArr3;
        if (iVar.e()) {
            int i60 = 0;
            while (i60 < iF) {
                int i61 = i60 + 1;
                int i62 = i61;
                while (i62 < i13) {
                    if (zArr11[i62][i60]) {
                        iVar.m(3);
                    }
                    i62++;
                    i60 = i60;
                }
                i60 = i61;
            }
        }
        iVar.l();
        int i63 = iVar.i() + 1;
        v0.a aVarM2 = v0.m();
        aVarM2.i(cVarR);
        if (i63 > 1) {
            aVarM2.i(cVarR2);
            for (int i64 = 2; i64 < i63; i64++) {
                cVarR2 = r(iVar, iVar.e(), iF2, cVarR2);
                aVarM2.i(cVarR2);
            }
        }
        v0 v0VarM2 = aVarM2.m();
        int i65 = iVar.i() + i15;
        if (i65 > i15) {
            return new k(bVar, null, dVar, null, null);
        }
        int iF5 = iVar.f(2);
        boolean[][] zArr12 = (boolean[][]) Array.newInstance((Class<?>) cls2, i65, i16);
        int[] iArr27 = new int[i65];
        int i66 = 0;
        int[] iArr28 = new int[i65];
        int i67 = 0;
        while (i67 < i15) {
            iArr27[i67] = i66;
            iArr28[i67] = iArr20[i67];
            if (iF5 == 0) {
                i11 = i67;
                zArr = zArr12;
                v0Var = v0VarM2;
                iArr3 = iArr27;
                Arrays.fill(zArr12[i11], i66, iArr5[i11], true);
                iArr3[i11] = iArr5[i11];
            } else {
                v0Var = v0VarM2;
                i11 = i67;
                zArr = zArr12;
                iArr3 = iArr27;
                if (iF5 == 1) {
                    int i68 = iArr20[i11];
                    for (int i69 = 0; i69 < iArr5[i11]; i69++) {
                        zArr[i11][i69] = iArr4[i11][i69] == i68;
                    }
                    iArr3[i11] = 1;
                } else {
                    i66 = 0;
                    zArr[0][0] = true;
                    iArr3[0] = 1;
                }
                i67 = i11 + 1;
                zArr12 = zArr;
                iArr27 = iArr3;
                v0VarM2 = v0Var;
            }
            i66 = 0;
            i67 = i11 + 1;
            zArr12 = zArr;
            iArr27 = iArr3;
            v0VarM2 = v0Var;
        }
        v0 v0Var2 = v0VarM2;
        boolean[][] zArr13 = zArr12;
        int[] iArr29 = iArr27;
        int[] iArr30 = new int[i16];
        int i70 = 2;
        int[] iArr31 = new int[2];
        iArr31[1] = i16;
        iArr31[i66] = i65;
        boolean[][] zArr14 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr31);
        int i71 = 1;
        int i72 = 0;
        while (i71 < i65) {
            if (iF5 == i70) {
                for (int i73 = 0; i73 < iArr5[i71]; i73++) {
                    zArr13[i71][i73] = iVar.e();
                    int i74 = iArr29[i71];
                    boolean z2 = zArr13[i71][i73];
                    iArr29[i71] = i74 + (z2 ? 1 : 0);
                    if (z2) {
                        iArr28[i71] = iArr4[i71][i73];
                    }
                }
            }
            if (i72 == 0) {
                i4 = 0;
                if (iArr4[i71][0] == 0 && zArr13[i71][0]) {
                    for (int i75 = 1; i75 < iArr5[i71]; i75++) {
                        if (iArr4[i71][i75] == i3 && zArr13[i71][i3]) {
                            i72 = i71;
                        }
                    }
                }
            } else {
                i4 = 0;
            }
            int i76 = i4;
            while (i76 < iArr5[i71]) {
                if (i63 > 1) {
                    zArr14[i71][i76] = zArr13[i71][i76];
                    i10 = i3;
                    iArr2 = iArr30;
                    i5 = i63;
                    int iD = ka0.b.d(i63, RoundingMode.CEILING);
                    if (!zArr14[i71][i76]) {
                        int i77 = ((a) v0VarM.get(iArr4[i71][i76])).a;
                        int i78 = i4;
                        while (i78 < i76) {
                            int i79 = i77;
                            if (zArr8[i79][((a) v0VarM.get(iArr4[i71][i78])).a]) {
                                zArr14[i71][i76] = true;
                                break;
                            }
                            i78++;
                            i77 = i79;
                        }
                    }
                    if (zArr14[i71][i76]) {
                        if (i72 <= 0 || i71 != i72) {
                            iVar.m(iD);
                        } else {
                            iArr2[i76] = iVar.f(iD);
                        }
                    }
                } else {
                    i5 = i63;
                    i10 = i3;
                    iArr2 = iArr30;
                }
                i76++;
                i3 = i10;
                iArr30 = iArr2;
                i63 = i5;
            }
            int i80 = i63;
            int i81 = i3;
            int[] iArr32 = iArr30;
            if (iArr29[i71] == 1 && iArr23[iArr28[i71]] > 0) {
                iVar.l();
            }
            i71++;
            i3 = i81;
            iArr30 = iArr32;
            i63 = i80;
            i70 = 2;
        }
        int[] iArr33 = iArr30;
        if (i72 == 0) {
            return new k(bVar, null, dVar, null, null);
        }
        f fVarT = t(iVar, i13);
        iVar.m(2);
        for (int i82 = 1; i82 < i13; i82++) {
            if (iArr23[iArr22[i82]] == 0) {
                iVar.l();
            }
        }
        F(iVar, i65, iArr25, iArr5, zArr14);
        L(iVar, i13, zArr11);
        if (iVar.e()) {
            iVar.b();
            jVarY = y(iVar, i13, i15, iArr25);
        } else {
            jVarY = null;
        }
        return new k(bVar, v0VarM, new d(v0Var2, iArr33), fVarT, jVarY);
    }

    public static l B(byte[] bArr, int i2, int i3) {
        return C(bArr, i2 + 1, i3);
    }

    public static l C(byte[] bArr, int i2, int i3) {
        i6.i iVar = new i6.i(bArr, i2, i3);
        int i4 = iVar.i();
        int i5 = iVar.i();
        iVar.l();
        return new l(i4, i5, iVar.e());
    }

    public static m D(byte[] bArr, int i2, int i3) {
        return E(bArr, i2 + 1, i3);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:119:0x0203  */
    /* JADX WARN: Code duplicated, block: B:122:0x020c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0213  */
    /* JADX WARN: Code duplicated, block: B:128:0x021f  */
    public static m E(byte[] bArr, int i2, int i3) {
        int i4;
        boolean zE;
        int i5;
        int i10;
        int i11;
        boolean z;
        int i12;
        int i13;
        float f2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean zE2;
        boolean zE3;
        int i20;
        int i21;
        i6.i iVar = new i6.i(bArr, i2, i3);
        int iF = iVar.f(8);
        int iF2 = iVar.f(8);
        int iF3 = iVar.f(8);
        int i22 = iVar.i();
        if (iF == 100 || iF == 110 || iF == 122 || iF == 244 || iF == 44 || iF == 83 || iF == 86 || iF == 118 || iF == 128 || iF == 138) {
            i4 = iVar.i();
            zE = i4 == 3 ? iVar.e() : false;
            i5 = iVar.i();
            int i23 = iVar.i();
            iVar.l();
            if (iVar.e()) {
                int i24 = i4 != 3 ? 8 : 12;
                i10 = 16;
                int i25 = 0;
                while (i25 < i24) {
                    if (iVar.e()) {
                        K(iVar, i25 < 6 ? 16 : 64);
                    }
                    i25++;
                }
            } else {
                i10 = 16;
            }
            i11 = i23;
        } else {
            i4 = 1;
            i10 = 16;
            i11 = 0;
            zE = false;
            i5 = 0;
        }
        int i26 = iVar.i() + 4;
        int i27 = iVar.i();
        if (i27 == 0) {
            i12 = iVar.i() + 4;
            iF = iF;
            i27 = i27;
            z = false;
        } else {
            if (i27 == 1) {
                boolean zE4 = iVar.e();
                iVar.h();
                iVar.h();
                long jI = iVar.i();
                for (int i28 = 0; i28 < jI; i28++) {
                    iVar.i();
                }
                z = zE4;
            } else {
                z = false;
            }
            i12 = 0;
        }
        int i29 = iVar.i();
        iVar.l();
        int i30 = iVar.i() + 1;
        int i31 = iVar.i() + 1;
        boolean zE5 = iVar.e();
        int i32 = (2 - (zE5 ? 1 : 0)) * i31;
        if (!zE5) {
            iVar.l();
        }
        iVar.l();
        int i33 = i30 * 16;
        int i34 = i32 * 16;
        if (iVar.e()) {
            int i35 = iVar.i();
            int i36 = iVar.i();
            int i37 = iVar.i();
            int i38 = iVar.i();
            if (i4 == 0) {
                i21 = 2 - (zE5 ? 1 : 0);
                i20 = 1;
            } else {
                i20 = i4 == 3 ? 1 : 2;
                i21 = (i4 == 1 ? 2 : 1) * (2 - (zE5 ? 1 : 0));
            }
            i33 -= (i35 + i36) * i20;
            i34 -= (i37 + i38) * i21;
        }
        int i39 = i33;
        int i40 = iF;
        int i41 = ((i40 == 44 || i40 == 86 || i40 == 100 || i40 == 110 || i40 == 122 || i40 == 244) && (iF2 & 16) != 0) ? 0 : i10;
        float f3 = 1.0f;
        if (iVar.e()) {
            if (iVar.e()) {
                int iF4 = iVar.f(8);
                if (iF4 == 255) {
                    int i42 = i10;
                    int iF5 = iVar.f(i42);
                    int iF6 = iVar.f(i42);
                    if (iF5 != 0 && iF6 != 0) {
                        f3 = iF5 / iF6;
                    }
                } else {
                    float[] fArr = b;
                    if (iF4 < fArr.length) {
                        f3 = fArr[iF4];
                    } else {
                        t.h("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iF4);
                    }
                }
            }
            if (iVar.e()) {
                iVar.l();
            }
            if (iVar.e()) {
                iVar.m(3);
                i18 = iVar.e() ? 1 : 2;
                if (iVar.e()) {
                    int iF7 = iVar.f(8);
                    int iF8 = iVar.f(8);
                    iVar.m(8);
                    int iJ = e6.g.j(iF7);
                    int iK = e6.g.k(iF8);
                    i19 = iJ;
                    i17 = iK;
                } else {
                    i17 = -1;
                }
                if (iVar.e()) {
                    iVar.i();
                    iVar.i();
                }
                if (iVar.e()) {
                    iVar.m(65);
                }
                zE2 = iVar.e();
                if (zE2) {
                    J(iVar);
                }
                zE3 = iVar.e();
                if (zE3) {
                    J(iVar);
                }
                if (zE2 || zE3) {
                    iVar.l();
                }
                iVar.l();
                if (iVar.e()) {
                    iVar.l();
                    iVar.i();
                    iVar.i();
                    iVar.i();
                    iVar.i();
                    i41 = iVar.i();
                    iVar.i();
                }
                i16 = i17;
                i15 = i18;
                i13 = i41;
                f2 = f3;
                i14 = i19;
            } else {
                i17 = -1;
                i18 = -1;
            }
            i19 = -1;
            if (iVar.e()) {
                iVar.i();
                iVar.i();
            }
            if (iVar.e()) {
                iVar.m(65);
            }
            zE2 = iVar.e();
            if (zE2) {
                J(iVar);
            }
            zE3 = iVar.e();
            if (zE3) {
                J(iVar);
            }
            if (zE2) {
                iVar.l();
            } else {
                iVar.l();
            }
            iVar.l();
            if (iVar.e()) {
                iVar.l();
                iVar.i();
                iVar.i();
                iVar.i();
                iVar.i();
                i41 = iVar.i();
                iVar.i();
            }
            i16 = i17;
            i15 = i18;
            i13 = i41;
            f2 = f3;
            i14 = i19;
        } else {
            i13 = i41;
            f2 = 1.0f;
            i14 = -1;
            i15 = -1;
            i16 = -1;
        }
        return new m(i40, iF2, iF3, i22, i29, i39, i34, f2, i5, i11, zE, zE5, i26, i27, i12, z, i14, i15, i16, i13);
    }

    private static void F(i6.i iVar, int i2, int[] iArr, int[] iArr2, boolean[][] zArr) {
        for (int i3 = 1; i3 < i2; i3++) {
            boolean zE = iVar.e();
            int i4 = 0;
            while (i4 < iArr[i3]) {
                if ((i4 <= 0 || !zE) ? i4 == 0 : iVar.e()) {
                    for (int i5 = 0; i5 < iArr2[i3]; i5++) {
                        if (zArr[i3][i5]) {
                            iVar.i();
                        }
                    }
                    iVar.i();
                    iVar.i();
                }
                i4++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    private static void G(i6.i iVar, boolean z, int i2) {
        ?? r10;
        ?? r1;
        boolean zE;
        boolean zE2;
        if (z) {
            boolean zE3 = iVar.e();
            boolean zE4 = iVar.e();
            if (zE3 || zE4) {
                zE = iVar.e();
                if (zE) {
                    iVar.m(19);
                }
                iVar.m(8);
                if (zE) {
                    iVar.m(4);
                }
                iVar.m(15);
                r1 = zE4;
                r10 = zE3;
            } else {
                zE = false;
                r1 = zE4;
                r10 = zE3;
            }
        } else {
            r10 = 0;
            r1 = 0;
            zE = false;
        }
        for (int i3 = 0; i3 <= i2; i3++) {
            boolean zE5 = iVar.e();
            if (!zE5) {
                zE5 = iVar.e();
            }
            if (zE5) {
                iVar.i();
                zE2 = false;
            } else {
                zE2 = iVar.e();
            }
            int i4 = !zE2 ? iVar.i() : 0;
            int i5 = r10 + r1;
            for (int i10 = 0; i10 < i5; i10++) {
                for (int i11 = 0; i11 <= i4; i11++) {
                    iVar.i();
                    iVar.i();
                    if (zE) {
                        iVar.i();
                        iVar.i();
                    }
                    iVar.l();
                }
            }
        }
    }

    private static void H(i6.i iVar) {
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = 0;
            while (i3 < 6) {
                int i4 = 1;
                if (iVar.e()) {
                    int iMin = Math.min(64, 1 << ((i2 << 1) + 4));
                    if (i2 > 1) {
                        iVar.h();
                    }
                    for (int i5 = 0; i5 < iMin; i5++) {
                        iVar.h();
                    }
                } else {
                    iVar.i();
                }
                if (i2 == 3) {
                    i4 = 3;
                }
                i3 += i4;
            }
        }
    }

    private static void I(i6.i iVar) {
        int i2 = iVar.i();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < i2; i5++) {
            if (i5 == 0 || !iVar.e()) {
                int i10 = iVar.i();
                int i11 = iVar.i();
                int[] iArr2 = new int[i10];
                int i12 = 0;
                while (i12 < i10) {
                    iArr2[i12] = (i12 > 0 ? iArr2[i12 - 1] : 0) - (iVar.i() + 1);
                    iVar.l();
                    i12++;
                }
                int[] iArr3 = new int[i11];
                int i13 = 0;
                while (i13 < i11) {
                    iArr3[i13] = (i13 > 0 ? iArr3[i13 - 1] : 0) + iVar.i() + 1;
                    iVar.l();
                    i13++;
                }
                i3 = i10;
                iArr = iArr2;
                i4 = i11;
                iArrCopyOf = iArr3;
            } else {
                int i14 = i3 + i4;
                int i15 = (1 - ((iVar.e() ? 1 : 0) * 2)) * (iVar.i() + 1);
                int i16 = i14 + 1;
                boolean[] zArr = new boolean[i16];
                for (int i17 = 0; i17 <= i14; i17++) {
                    if (iVar.e()) {
                        zArr[i17] = true;
                    } else {
                        zArr[i17] = iVar.e();
                    }
                }
                int[] iArr4 = new int[i16];
                int[] iArr5 = new int[i16];
                int i18 = 0;
                for (int i19 = i4 - 1; i19 >= 0; i19--) {
                    int i20 = iArrCopyOf[i19] + i15;
                    if (i20 < 0 && zArr[i3 + i19]) {
                        iArr4[i18] = i20;
                        i18++;
                    }
                }
                if (i15 < 0 && zArr[i14]) {
                    iArr4[i18] = i15;
                    i18++;
                }
                for (int i21 = 0; i21 < i3; i21++) {
                    int i22 = iArr[i21] + i15;
                    if (i22 < 0 && zArr[i21]) {
                        iArr4[i18] = i22;
                        i18++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i18);
                int i23 = 0;
                for (int i24 = i3 - 1; i24 >= 0; i24--) {
                    int i25 = iArr[i24] + i15;
                    if (i25 > 0 && zArr[i24]) {
                        iArr5[i23] = i25;
                        i23++;
                    }
                }
                if (i15 > 0 && zArr[i14]) {
                    iArr5[i23] = i15;
                    i23++;
                }
                for (int i26 = 0; i26 < i4; i26++) {
                    int i27 = iArrCopyOf[i26] + i15;
                    if (i27 > 0 && zArr[i3 + i26]) {
                        iArr5[i23] = i27;
                        i23++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i23);
                iArr = iArrCopyOf2;
                i3 = i18;
                i4 = i23;
            }
        }
    }

    private static void J(i6.i iVar) {
        int i2 = iVar.i() + 1;
        iVar.m(8);
        for (int i3 = 0; i3 < i2; i3++) {
            iVar.i();
            iVar.i();
            iVar.l();
        }
        iVar.m(20);
    }

    private static void K(i6.i iVar, int i2) {
        int iH = 8;
        int i3 = 8;
        for (int i4 = 0; i4 < i2; i4++) {
            if (iH != 0) {
                iH = ((iVar.h() + i3) + MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) % MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            }
            if (iH != 0) {
                i3 = iH;
            }
        }
    }

    private static void L(i6.i iVar, int i2, boolean[][] zArr) {
        int i3 = iVar.i() + 2;
        if (iVar.e()) {
            iVar.m(i3);
        } else {
            for (int i4 = 1; i4 < i2; i4++) {
                for (int i5 = 0; i5 < i4; i5++) {
                    if (zArr[i4][i5]) {
                        iVar.m(i3);
                    }
                }
            }
        }
        int i10 = iVar.i();
        for (int i11 = 1; i11 <= i10; i11++) {
            iVar.m(8);
        }
    }

    public static int M(byte[] bArr, int i2) {
        int i3;
        synchronized (c) {
            int iG = 0;
            int i4 = 0;
            while (iG < i2) {
                try {
                    iG = g(bArr, iG, i2);
                    if (iG < i2) {
                        int[] iArr = d;
                        if (iArr.length <= i4) {
                            d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        d[i4] = iG;
                        iG += 3;
                        i4++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            i3 = i2 - i4;
            int i5 = 0;
            int i10 = 0;
            for (int i11 = 0; i11 < i4; i11++) {
                int i12 = d[i11] - i10;
                System.arraycopy(bArr, i10, bArr, i5, i12);
                int i13 = i5 + i12;
                int i14 = i13 + 1;
                bArr[i13] = 0;
                i5 = i13 + 2;
                bArr[i14] = 0;
                i10 += i12 + 3;
            }
            System.arraycopy(bArr, i10, bArr, i5, i3 - i5);
        }
        return i3;
    }

    private static int a(int i2, int i3, int i4, int i5) {
        return i2 - ((i3 == 1 ? 2 : 1) * (i4 + i5));
    }

    private static int b(int i2, int i3, int i4, int i5) {
        int i10 = 2;
        if (i3 != 1 && i3 != 2) {
            i10 = 1;
        }
        return i2 - (i10 * (i4 + i5));
    }

    public static void c(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    private static String d(i6.i iVar) {
        iVar.m(4);
        int iF = iVar.f(3);
        iVar.l();
        c cVarR = r(iVar, true, iF, null);
        return h6.h.i(cVarR.a, cVarR.b, cVarR.c, cVarR.d, cVarR.e, cVarR.f);
    }

    public static int e(byte[] bArr, int i2, int i3, boolean[] zArr) {
        int i4 = i3 - i2;
        s.y(i4 >= 0);
        if (i4 == 0) {
            return i3;
        }
        if (zArr[0]) {
            c(zArr);
            return i2 - 3;
        }
        if (i4 > 1 && zArr[1] && bArr[i2] == 1) {
            c(zArr);
            return i2 - 2;
        }
        if (i4 > 2 && zArr[2] && bArr[i2] == 0 && bArr[i2 + 1] == 1) {
            c(zArr);
            return i2 - 1;
        }
        int i5 = i3 - 1;
        int i10 = i2 + 2;
        while (i10 < i5) {
            byte b2 = bArr[i10];
            if ((b2 & 254) == 0) {
                int i11 = i10 - 2;
                if (bArr[i11] == 0 && bArr[i10 - 1] == 0 && b2 == 1) {
                    c(zArr);
                    return i11;
                }
                i10 -= 2;
            }
            i10 += 3;
        }
        zArr[0] = i4 <= 2 ? !(i4 != 2 ? !(zArr[1] && bArr[i5] == 1) : !(zArr[2] && bArr[i3 + (-2)] == 0 && bArr[i5] == 1)) : bArr[i3 + (-3)] == 0 && bArr[i3 + (-2)] == 0 && bArr[i5] == 1;
        zArr[1] = i4 <= 1 ? zArr[2] && bArr[i5] == 0 : bArr[i3 + (-2)] == 0 && bArr[i5] == 0;
        zArr[2] = bArr[i5] == 0;
        return i3;
    }

    private static v0<Integer> f(byte[] bArr) {
        boolean[] zArr = new boolean[3];
        v0.a aVarM = v0.m();
        int i2 = 0;
        while (i2 < bArr.length) {
            int iE = e(bArr, i2, bArr.length, zArr);
            if (iE != bArr.length) {
                aVarM.i(Integer.valueOf(iE));
            }
            i2 = iE + 3;
        }
        return aVarM.m();
    }

    private static int g(byte[] bArr, int i2, int i3) {
        while (i2 < i3 - 2) {
            if (bArr[i2] == 0 && bArr[i2 + 1] == 0 && bArr[i2 + 2] == 3) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static String h(List<byte[]> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            byte[] bArr = list.get(i2);
            int length = bArr.length;
            if (length > 3) {
                v0<Integer> v0VarF = f(bArr);
                for (int i3 = 0; i3 < v0VarF.size(); i3++) {
                    if (((Integer) v0VarF.get(i3)).intValue() + 3 < length) {
                        i6.i iVar = new i6.i(bArr, ((Integer) v0VarF.get(i3)).intValue() + 3, length);
                        b bVarQ = q(iVar);
                        if (bVarQ.a == 33 && bVarQ.b == 0) {
                            return d(iVar);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static int i(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & 126) >> 1;
    }

    private static String j(androidx.media3.common.a aVar) {
        String str;
        if (Objects.equals(aVar.o, "video/dolby-vision") && (str = aVar.k) != null) {
            if (str.startsWith("dva1") || aVar.k.startsWith("dvav")) {
                return "video/avc";
            }
            if (aVar.k.startsWith("dvh1") || aVar.k.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return aVar.o;
    }

    public static int k(byte[] bArr, int i2) {
        return bArr[i2 + 3] & 31;
    }

    public static boolean l(byte[] bArr, int i2, int i3, androidx.media3.common.a aVar) {
        if (Objects.equals(aVar.o, "video/avc")) {
            return m(bArr[i2]);
        }
        if (Objects.equals(aVar.o, "video/hevc")) {
            return n(bArr, i2, i3, aVar);
        }
        return true;
    }

    public static boolean m(byte b2) {
        if (((b2 & 96) >> 5) != 0) {
            return true;
        }
        int i2 = b2 & 31;
        return (i2 == 1 || i2 == 9 || i2 == 14) ? false : true;
    }

    private static boolean n(byte[] bArr, int i2, int i3, androidx.media3.common.a aVar) {
        b bVarQ = q(new i6.i(bArr, i2, i3 + i2));
        int i4 = bVarQ.a;
        if (i4 == 35) {
            return false;
        }
        return (i4 <= 14 && i4 % 2 == 0 && bVarQ.c == aVar.F - 1) ? false : true;
    }

    public static boolean o(androidx.media3.common.a aVar, byte b2) {
        String strJ = j(aVar);
        return (Objects.equals(strJ, "video/avc") && (b2 & 31) == 6) || (Objects.equals(strJ, "video/hevc") && ((b2 & 126) >> 1) == 39);
    }

    public static int p(androidx.media3.common.a aVar) {
        String strJ = j(aVar);
        if (Objects.equals(strJ, "video/avc")) {
            return 1;
        }
        return Objects.equals(strJ, "video/hevc") ? 2 : 0;
    }

    private static b q(i6.i iVar) {
        iVar.l();
        return new b(iVar.f(6), iVar.f(6), iVar.f(3) - 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e A[SYNTHETIC] */
    private static c r(i6.i iVar, boolean z, int i2, c cVar) {
        int[] iArr;
        int i3;
        boolean z2;
        int i4;
        int i5;
        boolean zE;
        int iF;
        int i10;
        int i11;
        int[] iArr2 = new int[6];
        if (!z) {
            if (cVar != null) {
                int i12 = cVar.a;
                zE = cVar.b;
                iF = cVar.c;
                i10 = cVar.d;
                iArr2 = cVar.e;
                i3 = i12;
            } else {
                iArr = iArr2;
                i3 = 0;
                z2 = false;
                i4 = 0;
                i5 = 0;
            }
            int iF2 = iVar.f(8);
            i11 = 0;
            for (int i13 = 0; i13 < i2; i13++) {
                if (iVar.e()) {
                    i11 += 88;
                }
                if (iVar.e()) {
                    i11 += 8;
                }
            }
            iVar.m(i11);
            if (i2 > 0) {
                iVar.m((8 - i2) * 2);
            }
            return new c(i3, z2, i4, i5, iArr, iF2);
        }
        int iF3 = iVar.f(2);
        zE = iVar.e();
        iF = iVar.f(5);
        i10 = 0;
        for (int i14 = 0; i14 < 32; i14++) {
            if (iVar.e()) {
                i10 |= 1 << i14;
            }
        }
        for (int i15 = 0; i15 < 6; i15++) {
            iArr2[i15] = iVar.f(8);
        }
        i3 = iF3;
        iArr = iArr2;
        z2 = zE;
        i4 = iF;
        i5 = i10;
        int iF4 = iVar.f(8);
        i11 = 0;
        while (i13 < i2) {
            if (iVar.e()) {
                i11 += 88;
            }
            if (iVar.e()) {
                i11 += 8;
            }
        }
        iVar.m(i11);
        if (i2 > 0) {
            iVar.m((8 - i2) * 2);
        }
        return new c(i3, z2, i4, i5, iArr, iF4);
    }

    private static e s(i6.i iVar) {
        int i2;
        int i3;
        int iF;
        int iF2 = iVar.f(16);
        int iF3 = iVar.f(16);
        if (iVar.e()) {
            int iF4 = iVar.f(2);
            if (iF4 == 3) {
                iVar.l();
            }
            int iF5 = iVar.f(4);
            iF = iVar.f(4);
            i3 = iF5;
            i2 = iF4;
        } else {
            i2 = 0;
            i3 = 0;
            iF = 0;
        }
        if (iVar.e()) {
            int i4 = iVar.i();
            int i5 = iVar.i();
            int i10 = iVar.i();
            int i11 = iVar.i();
            iF2 = b(iF2, i2, i4, i5);
            iF3 = a(iF3, i2, i10, i11);
        }
        return new e(i2, i3, iF, iF2, iF3);
    }

    private static f t(i6.i iVar, int i2) {
        int i3 = iVar.i();
        int i4 = i3 + 1;
        v0.a aVarO = v0.o(i4);
        int[] iArr = new int[i2];
        for (int i5 = 0; i5 < i4; i5++) {
            aVarO.i(s(iVar));
        }
        int i10 = 1;
        if (i4 <= 1 || !iVar.e()) {
            while (i10 < i2) {
                iArr[i10] = Math.min(i10, i3);
                i10++;
            }
        } else {
            int iD = ka0.b.d(i4, RoundingMode.CEILING);
            while (i10 < i2) {
                iArr[i10] = iVar.f(iD);
                i10++;
            }
        }
        return new f(aVarO.m(), iArr);
    }

    public static C0232g u(byte[] bArr, int i2, int i3) {
        byte b2;
        int i4 = i2 + 2;
        int i5 = i3 - 1;
        while (true) {
            b2 = bArr[i5];
            if (b2 != 0 || i5 <= i4) {
                break;
            }
            i5--;
        }
        if (b2 != 0 && i5 > i4) {
            i6.i iVar = new i6.i(bArr, i4, i5 + 1);
            while (iVar.c(16)) {
                int iF = iVar.f(8);
                int i10 = 0;
                while (iF == 255) {
                    i10 += ApduCommand.APDU_DATA_MAX_LENGTH;
                    iF = iVar.f(8);
                }
                int i11 = i10 + iF;
                int iF2 = iVar.f(8);
                int i12 = 0;
                while (iF2 == 255) {
                    i12 += ApduCommand.APDU_DATA_MAX_LENGTH;
                    iF2 = iVar.f(8);
                }
                int i13 = i12 + iF2;
                if (i13 == 0 || !iVar.c(i13)) {
                    break;
                }
                if (i11 == 176) {
                    int i14 = iVar.i();
                    boolean zE = iVar.e();
                    int i15 = zE ? iVar.i() : 0;
                    int i16 = iVar.i();
                    int i17 = -1;
                    int i18 = -1;
                    int iF3 = -1;
                    int iF4 = -1;
                    int i19 = -1;
                    int iF5 = -1;
                    for (int i20 = 0; i20 <= i16; i20++) {
                        i17 = iVar.i();
                        i18 = iVar.i();
                        iF3 = iVar.f(6);
                        if (iF3 == 63) {
                            return null;
                        }
                        iF4 = iVar.f(iF3 == 0 ? Math.max(0, i14 - 30) : Math.max(0, (iF3 + i14) - 31));
                        if (zE) {
                            int iF6 = iVar.f(6);
                            if (iF6 == 63) {
                                return null;
                            }
                            i19 = iF6;
                            iF5 = iVar.f(iF6 == 0 ? Math.max(0, i15 - 30) : Math.max(0, (iF6 + i15) - 31));
                        }
                        if (iVar.e()) {
                            iVar.m(10);
                        }
                    }
                    return new C0232g(i14, i15, i16 + 1, i17, i18, iF3, iF4, i19, iF5);
                }
                iVar.m(i13 * 8);
            }
        }
        return null;
    }

    public static h v(byte[] bArr, int i2, int i3, k kVar) {
        return w(bArr, i2 + 2, i3, q(new i6.i(bArr, i2, i3)), kVar);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d8  */
    public static h w(byte[] bArr, int i2, int i3, b bVar, k kVar) {
        int i4;
        int iA;
        int iB;
        int i5;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iMax;
        float f2;
        int i15;
        int i16;
        int i17;
        int i18;
        j jVar;
        int i19;
        int iJ;
        int iK;
        f fVar;
        i6.i iVar = new i6.i(bArr, i2, i3);
        iVar.m(4);
        int iF = iVar.f(3);
        boolean z = bVar.b != 0 && iF == 7;
        int i20 = (kVar == null || kVar.b.isEmpty()) ? 0 : ((a) kVar.b.get(Math.min(bVar.b, kVar.b.size() - 1))).a;
        c cVarR = null;
        if (!z) {
            iVar.l();
            cVarR = r(iVar, true, iF, null);
        } else if (kVar != null) {
            d dVar = kVar.c;
            int i21 = dVar.b[i20];
            if (dVar.a.size() > i21) {
                cVarR = (c) kVar.c.a.get(i21);
            }
        }
        int i22 = iVar.i();
        if (z) {
            int iF2 = iVar.e() ? iVar.f(8) : -1;
            if (kVar == null || (fVar = kVar.d) == null) {
                i11 = 0;
                i10 = 0;
                i13 = 0;
                i14 = 0;
                i5 = 0;
                i4 = 0;
                i12 = 0;
            } else {
                if (iF2 == -1) {
                    iF2 = fVar.b[i20];
                }
                if (iF2 == -1 || fVar.a.size() <= iF2) {
                    i11 = 0;
                    i10 = 0;
                    i13 = 0;
                    i14 = 0;
                    i5 = 0;
                    i4 = 0;
                    i12 = 0;
                } else {
                    e eVar = (e) kVar.d.a.get(iF2);
                    i4 = eVar.a;
                    i12 = eVar.d;
                    i10 = eVar.e;
                    i13 = eVar.b;
                    i5 = eVar.c;
                    i11 = i10;
                    i14 = i12;
                }
            }
        } else {
            i4 = iVar.i();
            if (i4 == 3) {
                iVar.l();
            }
            int i23 = iVar.i();
            int i24 = iVar.i();
            if (iVar.e()) {
                int i25 = iVar.i();
                int i26 = iVar.i();
                int i27 = iVar.i();
                int i28 = iVar.i();
                iB = b(i23, i4, i25, i26);
                iA = a(i24, i4, i27, i28);
            } else {
                iA = i24;
                iB = i23;
            }
            int i29 = iVar.i();
            i5 = iVar.i();
            i10 = iA;
            i11 = i24;
            i12 = iB;
            i13 = i29;
            i14 = i23;
        }
        int i30 = iVar.i();
        if (z) {
            iMax = -1;
        } else {
            int i31 = iVar.e() ? 0 : iF;
            iMax = -1;
            while (i31 <= iF) {
                iVar.i();
                iMax = Math.max(iVar.i(), iMax);
                iVar.i();
                i31++;
                i11 = i11;
            }
        }
        int i32 = i11;
        iVar.i();
        iVar.i();
        iVar.i();
        iVar.i();
        iVar.i();
        iVar.i();
        if (iVar.e()) {
            if (z ? iVar.e() : false) {
                iVar.m(6);
            } else if (iVar.e()) {
                H(iVar);
            }
        }
        int i33 = 2;
        iVar.m(2);
        if (iVar.e()) {
            iVar.m(8);
            iVar.i();
            iVar.i();
            iVar.l();
        }
        I(iVar);
        if (iVar.e()) {
            int i34 = iVar.i();
            int i35 = 0;
            while (i35 < i34) {
                iVar.m(i30 + 5);
                i35++;
                i33 = 2;
            }
        }
        iVar.m(i33);
        if (iVar.e()) {
            if (iVar.e()) {
                int iF3 = iVar.f(8);
                if (iF3 == 255) {
                    int iF4 = iVar.f(16);
                    int iF5 = iVar.f(16);
                    if (iF4 == 0 || iF5 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = iF4 / iF5;
                    }
                } else {
                    float[] fArr = b;
                    if (iF3 < fArr.length) {
                        f2 = fArr[iF3];
                    } else {
                        t.h("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iF3);
                        f2 = 1.0f;
                    }
                }
            } else {
                f2 = 1.0f;
            }
            if (iVar.e()) {
                iVar.l();
            }
            if (iVar.e()) {
                iVar.m(3);
                i18 = iVar.e() ? 1 : 2;
                if (iVar.e()) {
                    int iF6 = iVar.f(8);
                    int iF7 = iVar.f(8);
                    iVar.m(8);
                    iJ = e6.g.j(iF6);
                    iK = e6.g.k(iF7);
                } else {
                    iJ = -1;
                    iK = -1;
                }
            } else if (kVar == null || (jVar = kVar.e) == null || jVar.a.size() <= (i19 = jVar.b[i20])) {
                i18 = -1;
                iJ = -1;
                iK = -1;
            } else {
                i iVar2 = (i) kVar.e.a.get(i19);
                iJ = iVar2.a;
                int i36 = iVar2.b;
                iK = iVar2.c;
                i18 = i36;
            }
            if (iVar.e()) {
                iVar.i();
                iVar.i();
            }
            iVar.l();
            if (iVar.e()) {
                i10 *= 2;
            }
            i17 = iK;
            i16 = i18;
            i15 = iJ;
        } else {
            f2 = 1.0f;
            i15 = -1;
            i16 = -1;
            i17 = -1;
        }
        return new h(bVar, iF, cVarR, i4, i13, i5, i22, i12, i10, i14, i32, f2, iMax, i15, i16, i17);
    }

    private static i x(i6.i iVar) {
        iVar.m(3);
        int i2 = iVar.e() ? 1 : 2;
        int iJ = e6.g.j(iVar.f(8));
        int iK = e6.g.k(iVar.f(8));
        iVar.m(8);
        return new i(iJ, i2, iK);
    }

    private static j y(i6.i iVar, int i2, int i3, int[] iArr) {
        if (!iVar.e() ? iVar.e() : true) {
            iVar.l();
        }
        boolean zE = iVar.e();
        boolean zE2 = iVar.e();
        if (zE || zE2) {
            for (int i4 = 0; i4 < i3; i4++) {
                for (int i5 = 0; i5 < iArr[i4]; i5++) {
                    boolean zE3 = zE ? iVar.e() : false;
                    boolean zE4 = zE2 ? iVar.e() : false;
                    if (zE3) {
                        iVar.m(32);
                    }
                    if (zE4) {
                        iVar.m(18);
                    }
                }
            }
        }
        boolean zE5 = iVar.e();
        int iF = zE5 ? iVar.f(4) + 1 : i2;
        v0.a aVarO = v0.o(iF);
        int[] iArr2 = new int[i2];
        for (int i10 = 0; i10 < iF; i10++) {
            aVarO.i(x(iVar));
        }
        if (zE5 && iF > 1) {
            for (int i11 = 0; i11 < i2; i11++) {
                iArr2[i11] = iVar.f(4);
            }
        }
        return new j(aVarO.m(), iArr2);
    }

    public static k z(byte[] bArr, int i2, int i3) {
        i6.i iVar = new i6.i(bArr, i2, i3);
        return A(iVar, q(iVar));
    }
}
