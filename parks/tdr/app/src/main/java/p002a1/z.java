package p002a1;

import K0.E;
import K0.F;
import N0.G;
import R0.p;
import Y0.v;
import android.util.Pair;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.q0;
import androidx.media3.exoplayer.source.r;
import java.util.Arrays;

/* JADX INFO: compiled from: MappingTrackSelector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class z extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f5618c;

    /* JADX INFO: compiled from: MappingTrackSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f5620b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f5621c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final v[] f5622d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f5623e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[][][] f5624f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final v f5625g;

        a(String[] strArr, int[] iArr, v[] vVarArr, int[] iArr2, int[][][] iArr3, v vVar) {
            this.f5620b = strArr;
            this.f5621c = iArr;
            this.f5622d = vVarArr;
            this.f5624f = iArr3;
            this.f5623e = iArr2;
            this.f5625g = vVar;
            this.f5619a = iArr.length;
        }

        public int a(int i5, int i6, boolean z4) {
            int i7 = this.f5622d[i5].b(i6).f1611a;
            int[] iArr = new int[i7];
            int i8 = 0;
            for (int i9 = 0; i9 < i7; i9++) {
                int iG = g(i5, i6, i9);
                if (iG == 4 || (z4 && iG == 3)) {
                    iArr[i8] = i9;
                    i8++;
                }
            }
            return b(i5, i6, Arrays.copyOf(iArr, i8));
        }

        public int b(int i5, int i6, int[] iArr) {
            int i7 = 0;
            int iMin = 16;
            String str = null;
            boolean z4 = false;
            int i8 = 0;
            while (i7 < iArr.length) {
                String str2 = this.f5622d[i5].b(i6).a(iArr[i7]).f1908n;
                int i9 = i8 + 1;
                if (i8 == 0) {
                    str = str2;
                } else {
                    z4 |= !G.c(str, str2);
                }
                iMin = Math.min(iMin, q0.v(this.f5624f[i5][i6][i7]));
                i7++;
                i8 = i9;
            }
            return z4 ? Math.min(iMin, this.f5623e[i5]) : iMin;
        }

        public int c(int i5, int i6, int i7) {
            return this.f5624f[i5][i6][i7];
        }

        public int d() {
            return this.f5619a;
        }

        public int e(int i5) {
            return this.f5621c[i5];
        }

        public v f(int i5) {
            return this.f5622d[i5];
        }

        public int g(int i5, int i6, int i7) {
            return q0.T(c(i5, i6, i7));
        }

        public v h() {
            return this.f5625g;
        }
    }

    private static int n(q0[] q0VarArr, F f5, int[] iArr, boolean z4) throws ExoPlaybackException {
        int length = q0VarArr.length;
        int i5 = 0;
        boolean z5 = true;
        for (int i6 = 0; i6 < q0VarArr.length; i6++) {
            q0 q0Var = q0VarArr[i6];
            int iMax = 0;
            for (int i7 = 0; i7 < f5.f1611a; i7++) {
                iMax = Math.max(iMax, q0.T(q0Var.b(f5.a(i7))));
            }
            boolean z6 = iArr[i6] == 0;
            if (iMax > i5 || (iMax == i5 && z4 && !z5 && z6)) {
                length = i6;
                z5 = z6;
                i5 = iMax;
            }
        }
        return length;
    }

    private static int[] o(q0 q0Var, F f5) throws ExoPlaybackException {
        int[] iArr = new int[f5.f1611a];
        for (int i5 = 0; i5 < f5.f1611a; i5++) {
            iArr[i5] = q0Var.b(f5.a(i5));
        }
        return iArr;
    }

    private static int[] p(q0[] q0VarArr) throws ExoPlaybackException {
        int length = q0VarArr.length;
        int[] iArr = new int[length];
        for (int i5 = 0; i5 < length; i5++) {
            iArr[i5] = q0VarArr[i5].O();
        }
        return iArr;
    }

    @Override // p002a1.C
    public final void i(Object obj) {
        this.f5618c = (a) obj;
    }

    @Override // p002a1.C
    public final D k(q0[] q0VarArr, v vVar, r.b bVar, E e5) throws ExoPlaybackException {
        int[] iArr = new int[q0VarArr.length + 1];
        int length = q0VarArr.length + 1;
        F[][] fArr = new F[length][];
        int[][][] iArr2 = new int[q0VarArr.length + 1][][];
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = vVar.f5326a;
            fArr[i5] = new F[i6];
            iArr2[i5] = new int[i6][];
        }
        int[] iArrP = p(q0VarArr);
        for (int i7 = 0; i7 < vVar.f5326a; i7++) {
            F fB = vVar.b(i7);
            int iN = n(q0VarArr, fB, iArr, fB.f1613c == 5);
            int[] iArrO = iN == q0VarArr.length ? new int[fB.f1611a] : o(q0VarArr[iN], fB);
            int i8 = iArr[iN];
            fArr[iN][i8] = fB;
            iArr2[iN][i8] = iArrO;
            iArr[iN] = i8 + 1;
        }
        v[] vVarArr = new v[q0VarArr.length];
        String[] strArr = new String[q0VarArr.length];
        int[] iArr3 = new int[q0VarArr.length];
        for (int i9 = 0; i9 < q0VarArr.length; i9++) {
            int i10 = iArr[i9];
            vVarArr[i9] = new v((F[]) G.P0(fArr[i9], i10));
            iArr2[i9] = (int[][]) G.P0(iArr2[i9], i10);
            strArr[i9] = q0VarArr[i9].getName();
            iArr3[i9] = q0VarArr[i9].h();
        }
        a aVar = new a(strArr, iArr3, vVarArr, iArrP, iArr2, new v((F[]) G.P0(fArr[q0VarArr.length], iArr[q0VarArr.length])));
        Pair<p[], x[]> pairQ = q(aVar, iArr2, iArrP, bVar, e5);
        return new D((p[]) pairQ.first, (x[]) pairQ.second, B.a(aVar, (A[]) pairQ.second), aVar);
    }

    protected abstract Pair<p[], x[]> q(a aVar, int[][][] iArr, int[] iArr2, r.b bVar, E e5) throws ExoPlaybackException;
}
