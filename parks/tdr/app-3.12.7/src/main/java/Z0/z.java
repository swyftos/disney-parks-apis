package Z0;

import J0.E;
import J0.F;
import M0.G;
import android.util.Pair;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.q0;
import java.util.Arrays;

/* JADX INFO: compiled from: MappingTrackSelector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class z extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f14079c;

    /* JADX INFO: compiled from: MappingTrackSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f14080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f14081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f14082c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final X0.v[] f14083d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f14084e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[][][] f14085f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final X0.v f14086g;

        a(String[] strArr, int[] iArr, X0.v[] vVarArr, int[] iArr2, int[][][] iArr3, X0.v vVar) {
            this.f14081b = strArr;
            this.f14082c = iArr;
            this.f14083d = vVarArr;
            this.f14085f = iArr3;
            this.f14084e = iArr2;
            this.f14086g = vVar;
            this.f14080a = iArr.length;
        }

        public int a(int i10, int i11, boolean z10) {
            int i12 = this.f14083d[i10].b(i11).f3166a;
            int[] iArr = new int[i12];
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                int iG = g(i10, i11, i14);
                if (iG == 4 || (z10 && iG == 3)) {
                    iArr[i13] = i14;
                    i13++;
                }
            }
            return b(i10, i11, Arrays.copyOf(iArr, i13));
        }

        public int b(int i10, int i11, int[] iArr) {
            int i12 = 0;
            int iMin = 16;
            String str = null;
            boolean z10 = false;
            int i13 = 0;
            while (i12 < iArr.length) {
                String str2 = this.f14083d[i10].b(i11).a(iArr[i12]).f3463n;
                int i14 = i13 + 1;
                if (i13 == 0) {
                    str = str2;
                } else {
                    z10 |= !G.c(str, str2);
                }
                iMin = Math.min(iMin, q0.w(this.f14085f[i10][i11][i12]));
                i12++;
                i13 = i14;
            }
            return z10 ? Math.min(iMin, this.f14084e[i10]) : iMin;
        }

        public int c(int i10, int i11, int i12) {
            return this.f14085f[i10][i11][i12];
        }

        public int d() {
            return this.f14080a;
        }

        public int e(int i10) {
            return this.f14082c[i10];
        }

        public X0.v f(int i10) {
            return this.f14083d[i10];
        }

        public int g(int i10, int i11, int i12) {
            return q0.T(c(i10, i11, i12));
        }

        public X0.v h() {
            return this.f14086g;
        }
    }

    private static int n(q0[] q0VarArr, F f10, int[] iArr, boolean z10) throws ExoPlaybackException {
        int length = q0VarArr.length;
        int i10 = 0;
        boolean z11 = true;
        for (int i11 = 0; i11 < q0VarArr.length; i11++) {
            q0 q0Var = q0VarArr[i11];
            int iMax = 0;
            for (int i12 = 0; i12 < f10.f3166a; i12++) {
                iMax = Math.max(iMax, q0.T(q0Var.c(f10.a(i12))));
            }
            boolean z12 = iArr[i11] == 0;
            if (iMax > i10 || (iMax == i10 && z10 && !z11 && z12)) {
                length = i11;
                z11 = z12;
                i10 = iMax;
            }
        }
        return length;
    }

    private static int[] o(q0 q0Var, F f10) throws ExoPlaybackException {
        int[] iArr = new int[f10.f3166a];
        for (int i10 = 0; i10 < f10.f3166a; i10++) {
            iArr[i10] = q0Var.c(f10.a(i10));
        }
        return iArr;
    }

    private static int[] p(q0[] q0VarArr) throws ExoPlaybackException {
        int length = q0VarArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = q0VarArr[i10].P();
        }
        return iArr;
    }

    @Override // Z0.C
    public final void i(Object obj) {
        this.f14079c = (a) obj;
    }

    @Override // Z0.C
    public final D k(q0[] q0VarArr, X0.v vVar, androidx.media3.exoplayer.source.r.b bVar, E e10) throws ExoPlaybackException {
        int[] iArr = new int[q0VarArr.length + 1];
        int length = q0VarArr.length + 1;
        F[][] fArr = new F[length][];
        int[][][] iArr2 = new int[q0VarArr.length + 1][][];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = vVar.f13083a;
            fArr[i10] = new F[i11];
            iArr2[i10] = new int[i11][];
        }
        int[] iArrP = p(q0VarArr);
        for (int i12 = 0; i12 < vVar.f13083a; i12++) {
            F fB = vVar.b(i12);
            int iN = n(q0VarArr, fB, iArr, fB.f3168c == 5);
            int[] iArrO = iN == q0VarArr.length ? new int[fB.f3166a] : o(q0VarArr[iN], fB);
            int i13 = iArr[iN];
            fArr[iN][i13] = fB;
            iArr2[iN][i13] = iArrO;
            iArr[iN] = i13 + 1;
        }
        X0.v[] vVarArr = new X0.v[q0VarArr.length];
        String[] strArr = new String[q0VarArr.length];
        int[] iArr3 = new int[q0VarArr.length];
        for (int i14 = 0; i14 < q0VarArr.length; i14++) {
            int i15 = iArr[i14];
            vVarArr[i14] = new X0.v((F[]) G.P0(fArr[i14], i15));
            iArr2[i14] = (int[][]) G.P0(iArr2[i14], i15);
            strArr[i14] = q0VarArr[i14].getName();
            iArr3[i14] = q0VarArr[i14].h();
        }
        a aVar = new a(strArr, iArr3, vVarArr, iArrP, iArr2, new X0.v((F[]) G.P0(fArr[q0VarArr.length], iArr[q0VarArr.length])));
        Pair<Q0.p[], x[]> pairQ = q(aVar, iArr2, iArrP, bVar, e10);
        return new D((Q0.p[]) pairQ.first, (x[]) pairQ.second, B.a(aVar, (A[]) pairQ.second), aVar);
    }

    protected abstract Pair<Q0.p[], x[]> q(a aVar, int[][][] iArr, int[] iArr2, androidx.media3.exoplayer.source.r.b bVar, E e10) throws ExoPlaybackException;
}
