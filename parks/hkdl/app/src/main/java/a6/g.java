package a6;

import com.google.common.base.p;
import com.google.common.collect.j0;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f610a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f611b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f612c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int[] f613d = new int[10];

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f615b;

        public a(int i6, int i7) {
            this.f614a = i6;
            this.f615b = i7;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f618c;

        public b(int i6, int i7, int i8) {
            this.f616a = i6;
            this.f617b = i7;
            this.f618c = i8;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f620b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f621c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f622d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f623e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f624f;

        public c(int i6, boolean z6, int i7, int i8, int[] iArr, int i9) {
            this.f619a = i6;
            this.f620b = z6;
            this.f621c = i7;
            this.f622d = i8;
            this.f623e = iArr;
            this.f624f = i9;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j0<c> f625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f626b;

        public d(List<c> list, int[] iArr) {
            this.f625a = j0.q(list);
            this.f626b = iArr;
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f629c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f630d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f631e;

        public e(int i6, int i7, int i8, int i9, int i10) {
            this.f627a = i6;
            this.f628b = i7;
            this.f629c = i8;
            this.f630d = i9;
            this.f631e = i10;
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j0<e> f632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f633b;

        public f(List<e> list, int[] iArr) {
            this.f632a = j0.q(list);
            this.f633b = iArr;
        }
    }

    /* JADX INFO: renamed from: a6.g$g, reason: collision with other inner class name */
    public static final class C0007g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f636c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f637d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f638e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f639f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f640g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f641h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f642i;

        public C0007g(int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
            this.f634a = i6;
            this.f635b = i7;
            this.f636c = i8;
            this.f637d = i9;
            this.f638e = i10;
            this.f639f = i11;
            this.f640g = i12;
            this.f641h = i13;
            this.f642i = i14;
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f646d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f647e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f648f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f649g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f650h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f651i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f652j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f653k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final float f654l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f655m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f656n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f657o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final int f658p;

        public h(b bVar, int i6, c cVar, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, float f6, int i15, int i16, int i17, int i18) {
            this.f643a = bVar;
            this.f644b = i6;
            this.f645c = cVar;
            this.f646d = i7;
            this.f647e = i8;
            this.f648f = i9;
            this.f649g = i10;
            this.f650h = i11;
            this.f651i = i12;
            this.f654l = f6;
            this.f655m = i15;
            this.f656n = i16;
            this.f657o = i17;
            this.f658p = i18;
            this.f652j = i13;
            this.f653k = i14;
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f661c;

        public i(int i6, int i7, int i8) {
            this.f659a = i6;
            this.f660b = i7;
            this.f661c = i8;
        }
    }

    public static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j0<i> f662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f663b;

        public j(List<i> list, int[] iArr) {
            this.f662a = j0.q(list);
            this.f663b = iArr;
        }
    }

    public static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j0<a> f665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final f f667d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final j f668e;

        public k(b bVar, List<a> list, d dVar, f fVar, j jVar) {
            this.f664a = bVar;
            this.f665b = list != null ? j0.q(list) : j0.w();
            this.f666c = dVar;
            this.f667d = fVar;
            this.f668e = jVar;
        }
    }

    public static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f671c;

        public l(int i6, int i7, boolean z6) {
            this.f669a = i6;
            this.f670b = i7;
            this.f671c = z6;
        }
    }

    public static final class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f674c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f675d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f676e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f677f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f678g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f679h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f680i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f681j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f682k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f683l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f684m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f685n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f686o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final boolean f687p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f688q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final int f689r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final int f690s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final int f691t;

        public m(int i6, int i7, int i8, int i9, int i10, int i11, int i12, float f6, int i13, int i14, boolean z6, boolean z7, int i15, int i16, int i17, boolean z8, int i18, int i19, int i20, int i21) {
            this.f672a = i6;
            this.f673b = i7;
            this.f674c = i8;
            this.f675d = i9;
            this.f676e = i10;
            this.f677f = i11;
            this.f678g = i12;
            this.f679h = f6;
            this.f680i = i13;
            this.f681j = i14;
            this.f682k = z6;
            this.f683l = z7;
            this.f684m = i15;
            this.f685n = i16;
            this.f686o = i17;
            this.f687p = z8;
            this.f688q = i18;
            this.f689r = i19;
            this.f690s = i20;
            this.f691t = i21;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static k A(a6.i iVar, b bVar) {
        int[] iArr;
        int i6;
        int i7;
        j jVarY;
        int i8;
        int i9;
        int i10;
        int[] iArr2;
        j0 j0Var;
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
        boolean z6 = false;
        for (int i14 = iVar.e() ? 0 : iF2; i14 <= iF2; i14++) {
            iVar.i();
            iVar.i();
            iVar.i();
        }
        int iF3 = iVar.f(6);
        int i15 = iVar.i() + 1;
        d dVar = new d(j0.x(cVarR), new int[1]);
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
                    z6 = true;
                }
                G(iVar, z6, iF2);
                i22++;
                z6 = false;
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
        j0.a aVarM = j0.m();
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
        j0 j0VarM = aVarM.m();
        if (((a) j0VarM.get(0)).f615b == -1) {
            return new k(bVar, null, dVar, null, null);
        }
        int i44 = 1;
        while (true) {
            if (i44 > iF3) {
                i6 = -1;
                i7 = -1;
                break;
            }
            i6 = -1;
            if (((a) j0VarM.get(i44)).f615b != -1) {
                i7 = i44;
                break;
            }
            i44++;
        }
        if (i7 == i6) {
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
                iMax = Math.max(iMax, iArr26[((a) j0VarM.get(iArr4[i58][i59])).f614a]);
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
        j0.a aVarM2 = j0.m();
        aVarM2.i(cVarR);
        if (i63 > 1) {
            aVarM2.i(cVarR2);
            for (int i64 = 2; i64 < i63; i64++) {
                cVarR2 = r(iVar, iVar.e(), iF2, cVarR2);
                aVarM2.i(cVarR2);
            }
        }
        j0 j0VarM2 = aVarM2.m();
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
                j0Var = j0VarM2;
                iArr3 = iArr27;
                Arrays.fill(zArr12[i11], i66, iArr5[i11], true);
                iArr3[i11] = iArr5[i11];
            } else {
                j0Var = j0VarM2;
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
                j0VarM2 = j0Var;
            }
            i66 = 0;
            i67 = i11 + 1;
            zArr12 = zArr;
            iArr27 = iArr3;
            j0VarM2 = j0Var;
        }
        j0 j0Var2 = j0VarM2;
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
                    boolean z7 = zArr13[i71][i73];
                    iArr29[i71] = i74 + (z7 ? 1 : 0);
                    if (z7) {
                        iArr28[i71] = iArr4[i71][i73];
                    }
                }
            }
            if (i72 == 0) {
                i8 = 0;
                if (iArr4[i71][0] == 0 && zArr13[i71][0]) {
                    for (int i75 = 1; i75 < iArr5[i71]; i75++) {
                        if (iArr4[i71][i75] == i7 && zArr13[i71][i7]) {
                            i72 = i71;
                        }
                    }
                }
            } else {
                i8 = 0;
            }
            int i76 = i8;
            while (i76 < iArr5[i71]) {
                if (i63 > 1) {
                    zArr14[i71][i76] = zArr13[i71][i76];
                    i10 = i7;
                    iArr2 = iArr30;
                    i9 = i63;
                    int iD = lb0.b.d(i63, RoundingMode.CEILING);
                    if (!zArr14[i71][i76]) {
                        int i77 = ((a) j0VarM.get(iArr4[i71][i76])).f614a;
                        int i78 = i8;
                        while (i78 < i76) {
                            int i79 = i77;
                            if (zArr8[i79][((a) j0VarM.get(iArr4[i71][i78])).f614a]) {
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
                    i9 = i63;
                    i10 = i7;
                    iArr2 = iArr30;
                }
                i76++;
                i7 = i10;
                iArr30 = iArr2;
                i63 = i9;
            }
            int i80 = i63;
            int i81 = i7;
            int[] iArr32 = iArr30;
            if (iArr29[i71] == 1 && iArr23[iArr28[i71]] > 0) {
                iVar.l();
            }
            i71++;
            i7 = i81;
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
        return new k(bVar, j0VarM, new d(j0Var2, iArr33), fVarT, jVarY);
    }

    public static l B(byte[] bArr, int i6, int i7) {
        return C(bArr, i6 + 1, i7);
    }

    public static l C(byte[] bArr, int i6, int i7) {
        a6.i iVar = new a6.i(bArr, i6, i7);
        int i8 = iVar.i();
        int i9 = iVar.i();
        iVar.l();
        return new l(i8, i9, iVar.e());
    }

    public static m D(byte[] bArr, int i6, int i7) {
        return E(bArr, i6 + 1, i7);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:119:0x0203  */
    /* JADX WARN: Code duplicated, block: B:122:0x020c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0213  */
    /* JADX WARN: Code duplicated, block: B:128:0x021f  */
    public static m E(byte[] bArr, int i6, int i7) {
        int i8;
        boolean zE;
        int i9;
        int i10;
        int i11;
        boolean z6;
        int i12;
        int i13;
        float f6;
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
        a6.i iVar = new a6.i(bArr, i6, i7);
        int iF = iVar.f(8);
        int iF2 = iVar.f(8);
        int iF3 = iVar.f(8);
        int i22 = iVar.i();
        if (iF == 100 || iF == 110 || iF == 122 || iF == 244 || iF == 44 || iF == 83 || iF == 86 || iF == 118 || iF == 128 || iF == 138) {
            i8 = iVar.i();
            zE = i8 == 3 ? iVar.e() : false;
            i9 = iVar.i();
            int i23 = iVar.i();
            iVar.l();
            if (iVar.e()) {
                int i24 = i8 != 3 ? 8 : 12;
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
            i8 = 1;
            i10 = 16;
            i11 = 0;
            zE = false;
            i9 = 0;
        }
        int i26 = iVar.i() + 4;
        int i27 = iVar.i();
        if (i27 == 0) {
            i12 = iVar.i() + 4;
            iF = iF;
            i27 = i27;
            z6 = false;
        } else {
            if (i27 == 1) {
                boolean zE4 = iVar.e();
                iVar.h();
                iVar.h();
                long jI = iVar.i();
                for (int i28 = 0; i28 < jI; i28++) {
                    iVar.i();
                }
                z6 = zE4;
            } else {
                z6 = false;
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
            if (i8 == 0) {
                i21 = 2 - (zE5 ? 1 : 0);
                i20 = 1;
            } else {
                i20 = i8 == 3 ? 1 : 2;
                i21 = (i8 == 1 ? 2 : 1) * (2 - (zE5 ? 1 : 0));
            }
            i33 -= (i35 + i36) * i20;
            i34 -= (i37 + i38) * i21;
        }
        int i39 = i33;
        int i40 = iF;
        int i41 = ((i40 == 44 || i40 == 86 || i40 == 100 || i40 == 110 || i40 == 122 || i40 == 244) && (iF2 & 16) != 0) ? 0 : i10;
        float f7 = 1.0f;
        if (iVar.e()) {
            if (iVar.e()) {
                int iF4 = iVar.f(8);
                if (iF4 == 255) {
                    int i42 = i10;
                    int iF5 = iVar.f(i42);
                    int iF6 = iVar.f(i42);
                    if (iF5 != 0 && iF6 != 0) {
                        f7 = iF5 / iF6;
                    }
                } else {
                    float[] fArr = f611b;
                    if (iF4 < fArr.length) {
                        f7 = fArr[iF4];
                    } else {
                        v.h("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iF4);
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
                    int iJ = x5.g.j(iF7);
                    int iK = x5.g.k(iF8);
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
                f6 = f7;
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
            f6 = f7;
            i14 = i19;
        } else {
            i13 = i41;
            f6 = 1.0f;
            i14 = -1;
            i15 = -1;
            i16 = -1;
        }
        return new m(i40, iF2, iF3, i22, i29, i39, i34, f6, i9, i11, zE, zE5, i26, i27, i12, z6, i14, i15, i16, i13);
    }

    private static void F(a6.i iVar, int i6, int[] iArr, int[] iArr2, boolean[][] zArr) {
        for (int i7 = 1; i7 < i6; i7++) {
            boolean zE = iVar.e();
            int i8 = 0;
            while (i8 < iArr[i7]) {
                if ((i8 <= 0 || !zE) ? i8 == 0 : iVar.e()) {
                    for (int i9 = 0; i9 < iArr2[i7]; i9++) {
                        if (zArr[i7][i9]) {
                            iVar.i();
                        }
                    }
                    iVar.i();
                    iVar.i();
                }
                i8++;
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
    private static void G(a6.i iVar, boolean z6, int i6) {
        ?? r9;
        ?? r6;
        boolean zE;
        boolean zE2;
        if (z6) {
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
                r6 = zE4;
                r9 = zE3;
            } else {
                zE = false;
                r6 = zE4;
                r9 = zE3;
            }
        } else {
            r9 = 0;
            r6 = 0;
            zE = false;
        }
        for (int i7 = 0; i7 <= i6; i7++) {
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
            int i8 = !zE2 ? iVar.i() : 0;
            int i9 = r9 + r6;
            for (int i10 = 0; i10 < i9; i10++) {
                for (int i11 = 0; i11 <= i8; i11++) {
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

    private static void H(a6.i iVar) {
        for (int i6 = 0; i6 < 4; i6++) {
            int i7 = 0;
            while (i7 < 6) {
                int i8 = 1;
                if (iVar.e()) {
                    int iMin = Math.min(64, 1 << ((i6 << 1) + 4));
                    if (i6 > 1) {
                        iVar.h();
                    }
                    for (int i9 = 0; i9 < iMin; i9++) {
                        iVar.h();
                    }
                } else {
                    iVar.i();
                }
                if (i6 == 3) {
                    i8 = 3;
                }
                i7 += i8;
            }
        }
    }

    private static void I(a6.i iVar) {
        int i6 = iVar.i();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i7 = -1;
        int i8 = -1;
        for (int i9 = 0; i9 < i6; i9++) {
            if (i9 == 0 || !iVar.e()) {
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
                i7 = i10;
                iArr = iArr2;
                i8 = i11;
                iArrCopyOf = iArr3;
            } else {
                int i14 = i7 + i8;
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
                for (int i19 = i8 - 1; i19 >= 0; i19--) {
                    int i20 = iArrCopyOf[i19] + i15;
                    if (i20 < 0 && zArr[i7 + i19]) {
                        iArr4[i18] = i20;
                        i18++;
                    }
                }
                if (i15 < 0 && zArr[i14]) {
                    iArr4[i18] = i15;
                    i18++;
                }
                for (int i21 = 0; i21 < i7; i21++) {
                    int i22 = iArr[i21] + i15;
                    if (i22 < 0 && zArr[i21]) {
                        iArr4[i18] = i22;
                        i18++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i18);
                int i23 = 0;
                for (int i24 = i7 - 1; i24 >= 0; i24--) {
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
                for (int i26 = 0; i26 < i8; i26++) {
                    int i27 = iArrCopyOf[i26] + i15;
                    if (i27 > 0 && zArr[i7 + i26]) {
                        iArr5[i23] = i27;
                        i23++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i23);
                iArr = iArrCopyOf2;
                i7 = i18;
                i8 = i23;
            }
        }
    }

    private static void J(a6.i iVar) {
        int i6 = iVar.i() + 1;
        iVar.m(8);
        for (int i7 = 0; i7 < i6; i7++) {
            iVar.i();
            iVar.i();
            iVar.l();
        }
        iVar.m(20);
    }

    private static void K(a6.i iVar, int i6) {
        int iH = 8;
        int i7 = 8;
        for (int i8 = 0; i8 < i6; i8++) {
            if (iH != 0) {
                iH = ((iVar.h() + i7) + 256) % 256;
            }
            if (iH != 0) {
                i7 = iH;
            }
        }
    }

    private static void L(a6.i iVar, int i6, boolean[][] zArr) {
        int i7 = iVar.i() + 2;
        if (iVar.e()) {
            iVar.m(i7);
        } else {
            for (int i8 = 1; i8 < i6; i8++) {
                for (int i9 = 0; i9 < i8; i9++) {
                    if (zArr[i8][i9]) {
                        iVar.m(i7);
                    }
                }
            }
        }
        int i10 = iVar.i();
        for (int i11 = 1; i11 <= i10; i11++) {
            iVar.m(8);
        }
    }

    public static int M(byte[] bArr, int i6) {
        int i7;
        synchronized (f612c) {
            int iG = 0;
            int i8 = 0;
            while (iG < i6) {
                try {
                    iG = g(bArr, iG, i6);
                    if (iG < i6) {
                        int[] iArr = f613d;
                        if (iArr.length <= i8) {
                            f613d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f613d[i8] = iG;
                        iG += 3;
                        i8++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i7 = i6 - i8;
            int i9 = 0;
            int i10 = 0;
            for (int i11 = 0; i11 < i8; i11++) {
                int i12 = f613d[i11] - i10;
                System.arraycopy(bArr, i10, bArr, i9, i12);
                int i13 = i9 + i12;
                int i14 = i13 + 1;
                bArr[i13] = 0;
                i9 = i13 + 2;
                bArr[i14] = 0;
                i10 += i12 + 3;
            }
            System.arraycopy(bArr, i10, bArr, i9, i7 - i9);
        }
        return i7;
    }

    private static int a(int i6, int i7, int i8, int i9) {
        return i6 - ((i7 == 1 ? 2 : 1) * (i8 + i9));
    }

    private static int b(int i6, int i7, int i8, int i9) {
        int i10 = 2;
        if (i7 != 1 && i7 != 2) {
            i10 = 1;
        }
        return i6 - (i10 * (i8 + i9));
    }

    public static void c(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    private static String d(a6.i iVar) {
        iVar.m(4);
        int iF = iVar.f(3);
        iVar.l();
        c cVarR = r(iVar, true, iF, null);
        return z5.j.i(cVarR.f619a, cVarR.f620b, cVarR.f621c, cVarR.f622d, cVarR.f623e, cVarR.f624f);
    }

    public static int e(byte[] bArr, int i6, int i7, boolean[] zArr) {
        int i8 = i7 - i6;
        p.y(i8 >= 0);
        if (i8 == 0) {
            return i7;
        }
        if (zArr[0]) {
            c(zArr);
            return i6 - 3;
        }
        if (i8 > 1 && zArr[1] && bArr[i6] == 1) {
            c(zArr);
            return i6 - 2;
        }
        if (i8 > 2 && zArr[2] && bArr[i6] == 0 && bArr[i6 + 1] == 1) {
            c(zArr);
            return i6 - 1;
        }
        int i9 = i7 - 1;
        int i10 = i6 + 2;
        while (i10 < i9) {
            byte b7 = bArr[i10];
            if ((b7 & 254) == 0) {
                int i11 = i10 - 2;
                if (bArr[i11] == 0 && bArr[i10 - 1] == 0 && b7 == 1) {
                    c(zArr);
                    return i11;
                }
                i10 -= 2;
            }
            i10 += 3;
        }
        zArr[0] = i8 <= 2 ? !(i8 != 2 ? !(zArr[1] && bArr[i9] == 1) : !(zArr[2] && bArr[i7 + (-2)] == 0 && bArr[i9] == 1)) : bArr[i7 + (-3)] == 0 && bArr[i7 + (-2)] == 0 && bArr[i9] == 1;
        zArr[1] = i8 <= 1 ? zArr[2] && bArr[i9] == 0 : bArr[i7 + (-2)] == 0 && bArr[i9] == 0;
        zArr[2] = bArr[i9] == 0;
        return i7;
    }

    private static j0<Integer> f(byte[] bArr) {
        boolean[] zArr = new boolean[3];
        j0.a aVarM = j0.m();
        int i6 = 0;
        while (i6 < bArr.length) {
            int iE = e(bArr, i6, bArr.length, zArr);
            if (iE != bArr.length) {
                aVarM.i(Integer.valueOf(iE));
            }
            i6 = iE + 3;
        }
        return aVarM.m();
    }

    private static int g(byte[] bArr, int i6, int i7) {
        while (i6 < i7 - 2) {
            if (bArr[i6] == 0 && bArr[i6 + 1] == 0 && bArr[i6 + 2] == 3) {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static String h(List<byte[]> list) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            byte[] bArr = list.get(i6);
            int length = bArr.length;
            if (length > 3) {
                j0<Integer> j0VarF = f(bArr);
                for (int i7 = 0; i7 < j0VarF.size(); i7++) {
                    if (((Integer) j0VarF.get(i7)).intValue() + 3 < length) {
                        a6.i iVar = new a6.i(bArr, ((Integer) j0VarF.get(i7)).intValue() + 3, length);
                        b bVarQ = q(iVar);
                        if (bVarQ.f616a == 33 && bVarQ.f617b == 0) {
                            return d(iVar);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static int i(byte[] bArr, int i6) {
        return (bArr[i6 + 3] & 126) >> 1;
    }

    private static String j(androidx.media3.common.a aVar) {
        String str;
        if (Objects.equals(aVar.f8727o, "video/dolby-vision") && (str = aVar.f8723k) != null) {
            if (str.startsWith("dva1") || aVar.f8723k.startsWith("dvav")) {
                return "video/avc";
            }
            if (aVar.f8723k.startsWith("dvh1") || aVar.f8723k.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return aVar.f8727o;
    }

    public static int k(byte[] bArr, int i6) {
        return bArr[i6 + 3] & 31;
    }

    public static boolean l(byte[] bArr, int i6, int i7, androidx.media3.common.a aVar) {
        if (Objects.equals(aVar.f8727o, "video/avc")) {
            return m(bArr[i6]);
        }
        if (Objects.equals(aVar.f8727o, "video/hevc")) {
            return n(bArr, i6, i7, aVar);
        }
        return true;
    }

    public static boolean m(byte b7) {
        if (((b7 & 96) >> 5) != 0) {
            return true;
        }
        int i6 = b7 & 31;
        return (i6 == 1 || i6 == 9 || i6 == 14) ? false : true;
    }

    private static boolean n(byte[] bArr, int i6, int i7, androidx.media3.common.a aVar) {
        b bVarQ = q(new a6.i(bArr, i6, i7 + i6));
        int i8 = bVarQ.f616a;
        if (i8 == 35) {
            return false;
        }
        return (i8 <= 14 && i8 % 2 == 0 && bVarQ.f618c == aVar.F - 1) ? false : true;
    }

    public static boolean o(androidx.media3.common.a aVar, byte b7) {
        String strJ = j(aVar);
        return (Objects.equals(strJ, "video/avc") && (b7 & 31) == 6) || (Objects.equals(strJ, "video/hevc") && ((b7 & 126) >> 1) == 39);
    }

    public static int p(androidx.media3.common.a aVar) {
        String strJ = j(aVar);
        if (Objects.equals(strJ, "video/avc")) {
            return 1;
        }
        return Objects.equals(strJ, "video/hevc") ? 2 : 0;
    }

    private static b q(a6.i iVar) {
        iVar.l();
        return new b(iVar.f(6), iVar.f(6), iVar.f(3) - 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e A[SYNTHETIC] */
    private static c r(a6.i iVar, boolean z6, int i6, c cVar) {
        int[] iArr;
        int i7;
        boolean z7;
        int i8;
        int i9;
        boolean zE;
        int iF;
        int i10;
        int i11;
        int[] iArr2 = new int[6];
        if (!z6) {
            if (cVar != null) {
                int i12 = cVar.f619a;
                zE = cVar.f620b;
                iF = cVar.f621c;
                i10 = cVar.f622d;
                iArr2 = cVar.f623e;
                i7 = i12;
            } else {
                iArr = iArr2;
                i7 = 0;
                z7 = false;
                i8 = 0;
                i9 = 0;
            }
            int iF2 = iVar.f(8);
            i11 = 0;
            for (int i13 = 0; i13 < i6; i13++) {
                if (iVar.e()) {
                    i11 += 88;
                }
                if (iVar.e()) {
                    i11 += 8;
                }
            }
            iVar.m(i11);
            if (i6 > 0) {
                iVar.m((8 - i6) * 2);
            }
            return new c(i7, z7, i8, i9, iArr, iF2);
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
        i7 = iF3;
        iArr = iArr2;
        z7 = zE;
        i8 = iF;
        i9 = i10;
        int iF4 = iVar.f(8);
        i11 = 0;
        while (i13 < i6) {
            if (iVar.e()) {
                i11 += 88;
            }
            if (iVar.e()) {
                i11 += 8;
            }
        }
        iVar.m(i11);
        if (i6 > 0) {
            iVar.m((8 - i6) * 2);
        }
        return new c(i7, z7, i8, i9, iArr, iF4);
    }

    private static e s(a6.i iVar) {
        int i6;
        int i7;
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
            i7 = iF5;
            i6 = iF4;
        } else {
            i6 = 0;
            i7 = 0;
            iF = 0;
        }
        if (iVar.e()) {
            int i8 = iVar.i();
            int i9 = iVar.i();
            int i10 = iVar.i();
            int i11 = iVar.i();
            iF2 = b(iF2, i6, i8, i9);
            iF3 = a(iF3, i6, i10, i11);
        }
        return new e(i6, i7, iF, iF2, iF3);
    }

    private static f t(a6.i iVar, int i6) {
        int i7 = iVar.i();
        int i8 = i7 + 1;
        j0.a aVarN = j0.n(i8);
        int[] iArr = new int[i6];
        for (int i9 = 0; i9 < i8; i9++) {
            aVarN.i(s(iVar));
        }
        int i10 = 1;
        if (i8 <= 1 || !iVar.e()) {
            while (i10 < i6) {
                iArr[i10] = Math.min(i10, i7);
                i10++;
            }
        } else {
            int iD = lb0.b.d(i8, RoundingMode.CEILING);
            while (i10 < i6) {
                iArr[i10] = iVar.f(iD);
                i10++;
            }
        }
        return new f(aVarN.m(), iArr);
    }

    public static C0007g u(byte[] bArr, int i6, int i7) {
        byte b7;
        int i8 = i6 + 2;
        int i9 = i7 - 1;
        while (true) {
            b7 = bArr[i9];
            if (b7 != 0 || i9 <= i8) {
                break;
            }
            i9--;
        }
        if (b7 != 0 && i9 > i8) {
            a6.i iVar = new a6.i(bArr, i8, i9 + 1);
            while (iVar.c(16)) {
                int iF = iVar.f(8);
                int i10 = 0;
                while (iF == 255) {
                    i10 += 255;
                    iF = iVar.f(8);
                }
                int i11 = i10 + iF;
                int iF2 = iVar.f(8);
                int i12 = 0;
                while (iF2 == 255) {
                    i12 += 255;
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
                    return new C0007g(i14, i15, i16 + 1, i17, i18, iF3, iF4, i19, iF5);
                }
                iVar.m(i13 * 8);
            }
        }
        return null;
    }

    public static h v(byte[] bArr, int i6, int i7, k kVar) {
        return w(bArr, i6 + 2, i7, q(new a6.i(bArr, i6, i7)), kVar);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d8  */
    public static h w(byte[] bArr, int i6, int i7, b bVar, k kVar) {
        int i8;
        int iA;
        int iB;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iMax;
        float f6;
        int i15;
        int i16;
        int i17;
        int i18;
        j jVar;
        int i19;
        int iJ;
        int iK;
        f fVar;
        a6.i iVar = new a6.i(bArr, i6, i7);
        iVar.m(4);
        int iF = iVar.f(3);
        boolean z6 = bVar.f617b != 0 && iF == 7;
        int i20 = (kVar == null || kVar.f665b.isEmpty()) ? 0 : ((a) kVar.f665b.get(Math.min(bVar.f617b, kVar.f665b.size() - 1))).f614a;
        c cVarR = null;
        if (!z6) {
            iVar.l();
            cVarR = r(iVar, true, iF, null);
        } else if (kVar != null) {
            d dVar = kVar.f666c;
            int i21 = dVar.f626b[i20];
            if (dVar.f625a.size() > i21) {
                cVarR = (c) kVar.f666c.f625a.get(i21);
            }
        }
        int i22 = iVar.i();
        if (z6) {
            int iF2 = iVar.e() ? iVar.f(8) : -1;
            if (kVar == null || (fVar = kVar.f667d) == null) {
                i11 = 0;
                i10 = 0;
                i13 = 0;
                i14 = 0;
                i9 = 0;
                i8 = 0;
                i12 = 0;
            } else {
                if (iF2 == -1) {
                    iF2 = fVar.f633b[i20];
                }
                if (iF2 == -1 || fVar.f632a.size() <= iF2) {
                    i11 = 0;
                    i10 = 0;
                    i13 = 0;
                    i14 = 0;
                    i9 = 0;
                    i8 = 0;
                    i12 = 0;
                } else {
                    e eVar = (e) kVar.f667d.f632a.get(iF2);
                    i8 = eVar.f627a;
                    i12 = eVar.f630d;
                    i10 = eVar.f631e;
                    i13 = eVar.f628b;
                    i9 = eVar.f629c;
                    i11 = i10;
                    i14 = i12;
                }
            }
        } else {
            i8 = iVar.i();
            if (i8 == 3) {
                iVar.l();
            }
            int i23 = iVar.i();
            int i24 = iVar.i();
            if (iVar.e()) {
                int i25 = iVar.i();
                int i26 = iVar.i();
                int i27 = iVar.i();
                int i28 = iVar.i();
                iB = b(i23, i8, i25, i26);
                iA = a(i24, i8, i27, i28);
            } else {
                iA = i24;
                iB = i23;
            }
            int i29 = iVar.i();
            i9 = iVar.i();
            i10 = iA;
            i11 = i24;
            i12 = iB;
            i13 = i29;
            i14 = i23;
        }
        int i30 = iVar.i();
        if (z6) {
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
            if (z6 ? iVar.e() : false) {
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
                        f6 = 1.0f;
                    } else {
                        f6 = iF4 / iF5;
                    }
                } else {
                    float[] fArr = f611b;
                    if (iF3 < fArr.length) {
                        f6 = fArr[iF3];
                    } else {
                        v.h("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iF3);
                        f6 = 1.0f;
                    }
                }
            } else {
                f6 = 1.0f;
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
                    iJ = x5.g.j(iF6);
                    iK = x5.g.k(iF7);
                } else {
                    iJ = -1;
                    iK = -1;
                }
            } else if (kVar == null || (jVar = kVar.f668e) == null || jVar.f662a.size() <= (i19 = jVar.f663b[i20])) {
                i18 = -1;
                iJ = -1;
                iK = -1;
            } else {
                i iVar2 = (i) kVar.f668e.f662a.get(i19);
                iJ = iVar2.f659a;
                int i36 = iVar2.f660b;
                iK = iVar2.f661c;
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
            f6 = 1.0f;
            i15 = -1;
            i16 = -1;
            i17 = -1;
        }
        return new h(bVar, iF, cVarR, i8, i13, i9, i22, i12, i10, i14, i32, f6, iMax, i15, i16, i17);
    }

    private static i x(a6.i iVar) {
        iVar.m(3);
        int i6 = iVar.e() ? 1 : 2;
        int iJ = x5.g.j(iVar.f(8));
        int iK = x5.g.k(iVar.f(8));
        iVar.m(8);
        return new i(iJ, i6, iK);
    }

    private static j y(a6.i iVar, int i6, int i7, int[] iArr) {
        if (!iVar.e() ? iVar.e() : true) {
            iVar.l();
        }
        boolean zE = iVar.e();
        boolean zE2 = iVar.e();
        if (zE || zE2) {
            for (int i8 = 0; i8 < i7; i8++) {
                for (int i9 = 0; i9 < iArr[i8]; i9++) {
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
        int iF = zE5 ? iVar.f(4) + 1 : i6;
        j0.a aVarN = j0.n(iF);
        int[] iArr2 = new int[i6];
        for (int i10 = 0; i10 < iF; i10++) {
            aVarN.i(x(iVar));
        }
        if (zE5 && iF > 1) {
            for (int i11 = 0; i11 < i6; i11++) {
                iArr2[i11] = iVar.f(4);
            }
        }
        return new j(aVarN.m(), iArr2);
    }

    public static k z(byte[] bArr, int i6, int i7) {
        a6.i iVar = new a6.i(bArr, i6, i7);
        return A(iVar, q(iVar));
    }
}
