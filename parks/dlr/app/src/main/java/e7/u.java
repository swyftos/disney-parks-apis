package e7;

import android.util.Pair;
import androidx.media3.exoplayer.i2;
import b7.d0;
import b7.l1;
import e6.e0;
import h6.q0;
import java.util.Arrays;
import java.util.Objects;
import l6.a0;

/* JADX INFO: loaded from: classes13.dex */
public abstract class u extends x {
    private a c;

    public static final class a {
        private final int a;
        private final String[] b;
        private final int[] c;
        private final l1[] d;
        private final int[] e;
        private final int[][][] f;
        private final l1 g;

        a(String[] strArr, int[] iArr, l1[] l1VarArr, int[] iArr2, int[][][] iArr3, l1 l1Var) {
            this.b = strArr;
            this.c = iArr;
            this.d = l1VarArr;
            this.f = iArr3;
            this.e = iArr2;
            this.g = l1Var;
            this.a = iArr.length;
        }

        public int a(int i, int i2, boolean z) {
            int i3 = this.d[i].b(i2).a;
            int[] iArr = new int[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                int iG = g(i, i2, i5);
                if (iG == 4 || (z && iG == 3)) {
                    iArr[i4] = i5;
                    i4++;
                }
            }
            return b(i, i2, Arrays.copyOf(iArr, i4));
        }

        public int b(int i, int i2, int[] iArr) {
            int i3 = 0;
            int iMin = 16;
            String str = null;
            boolean z = false;
            int i4 = 0;
            while (i3 < iArr.length) {
                String str2 = this.d[i].b(i2).a(iArr[i3]).o;
                int i5 = i4 + 1;
                if (i4 == 0) {
                    str = str2;
                } else {
                    z |= !Objects.equals(str, str2);
                }
                iMin = Math.min(iMin, i2.getAdaptiveSupport(this.f[i][i2][i3]));
                i3++;
                i4 = i5;
            }
            return z ? Math.min(iMin, this.e[i]) : iMin;
        }

        public int c(int i, int i2, int i3) {
            return this.f[i][i2][i3];
        }

        public int d() {
            return this.a;
        }

        public int e(int i) {
            return this.c[i];
        }

        public l1 f(int i) {
            return this.d[i];
        }

        public int g(int i, int i2, int i3) {
            return i2.getFormatSupport(c(i, i2, i3));
        }

        public l1 h() {
            return this.g;
        }
    }

    private static int n(i2[] i2VarArr, e0 e0Var, int[] iArr, boolean z) throws androidx.media3.exoplayer.m {
        int length = i2VarArr.length;
        int i = 0;
        boolean z2 = true;
        for (int i2 = 0; i2 < i2VarArr.length; i2++) {
            i2 i2Var = i2VarArr[i2];
            int iMax = 0;
            for (int i3 = 0; i3 < e0Var.a; i3++) {
                iMax = Math.max(iMax, i2.getFormatSupport(i2Var.a(e0Var.a(i3))));
            }
            boolean z3 = iArr[i2] == 0;
            if (iMax > i || (iMax == i && z && !z2 && z3)) {
                length = i2;
                z2 = z3;
                i = iMax;
            }
        }
        return length;
    }

    private static int[] p(i2 i2Var, e0 e0Var) throws androidx.media3.exoplayer.m {
        int[] iArr = new int[e0Var.a];
        for (int i = 0; i < e0Var.a; i++) {
            iArr[i] = i2Var.a(e0Var.a(i));
        }
        return iArr;
    }

    private static int[] q(i2[] i2VarArr) throws androidx.media3.exoplayer.m {
        int length = i2VarArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = i2VarArr[i].supportsMixedMimeTypeAdaptation();
        }
        return iArr;
    }

    @Override // e7.x
    public final void i(Object obj) {
        this.c = (a) obj;
    }

    @Override // e7.x
    public final y k(i2[] i2VarArr, l1 l1Var, d0.b bVar, e6.d0 d0Var) throws androidx.media3.exoplayer.m {
        int[] iArr = new int[i2VarArr.length + 1];
        int length = i2VarArr.length + 1;
        e0[][] e0VarArr = new e0[length][];
        int[][][] iArr2 = new int[i2VarArr.length + 1][][];
        for (int i = 0; i < length; i++) {
            int i2 = l1Var.a;
            e0VarArr[i] = new e0[i2];
            iArr2[i] = new int[i2][];
        }
        int[] iArrQ = q(i2VarArr);
        for (int i3 = 0; i3 < l1Var.a; i3++) {
            e0 e0VarB = l1Var.b(i3);
            int iN = n(i2VarArr, e0VarB, iArr, e0VarB.c == 5);
            int[] iArrP = iN == i2VarArr.length ? new int[e0VarB.a] : p(i2VarArr[iN], e0VarB);
            int i4 = iArr[iN];
            e0VarArr[iN][i4] = e0VarB;
            iArr2[iN][i4] = iArrP;
            iArr[iN] = i4 + 1;
        }
        l1[] l1VarArr = new l1[i2VarArr.length];
        String[] strArr = new String[i2VarArr.length];
        int[] iArr3 = new int[i2VarArr.length];
        for (int i5 = 0; i5 < i2VarArr.length; i5++) {
            int i10 = iArr[i5];
            l1VarArr[i5] = new l1((e0[]) q0.a1(e0VarArr[i5], i10));
            iArr2[i5] = (int[][]) q0.a1(iArr2[i5], i10);
            strArr[i5] = i2VarArr[i5].getName();
            iArr3[i5] = i2VarArr[i5].getTrackType();
        }
        a aVar = new a(strArr, iArr3, l1VarArr, iArrQ, iArr2, new l1((e0[]) q0.a1(e0VarArr[i2VarArr.length], iArr[i2VarArr.length])));
        Pair<a0[], r[]> pairR = r(aVar, iArr2, iArrQ, bVar, d0Var);
        return new y((a0[]) pairR.first, (r[]) pairR.second, w.a(aVar, (v[]) pairR.second), aVar);
    }

    public final a o() {
        return this.c;
    }

    protected abstract Pair<a0[], r[]> r(a aVar, int[][][] iArr, int[] iArr2, d0.b bVar, e6.d0 d0Var) throws androidx.media3.exoplayer.m;
}
