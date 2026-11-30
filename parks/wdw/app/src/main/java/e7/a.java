package e7;

import b7.d0;
import com.google.common.collect.k1;
import com.google.common.collect.p1;
import com.google.common.collect.v1;
import com.google.common.collect.y0;
import e6.e0;
import h6.q0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class a extends c {
    private final f7.d i;
    private final long j;
    private final long k;
    private final long l;
    private final int m;
    private final int n;
    private final float o;
    private final float p;
    private final y0<C0188a> q;
    private final h6.g r;
    private float s;
    private int t;
    private int u;
    private long v;
    private c7.n w;
    private long x;

    /* JADX INFO: renamed from: e7.a$a, reason: collision with other inner class name */
    public static final class C0188a {
        public final long a;
        public final long b;

        public C0188a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0188a)) {
                return false;
            }
            C0188a c0188a = (C0188a) obj;
            return this.a == c0188a.a && this.b == c0188a.b;
        }

        public int hashCode() {
            return (((int) this.a) * 31) + ((int) this.b);
        }
    }

    public static class b implements r.b {
        private final int a;
        private final int b;
        private final int c;
        private final int d;
        private final int e;
        private final float f;
        private final float g;
        private final h6.g h;

        public b() {
            this(10000, 25000, 25000, 0.7f);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0015  */
        @Override // e7.r.b
        public final r[] a(r.a[] aVarArr, f7.d dVar, d0.b bVar, e6.d0 d0Var) {
            b bVar2;
            f7.d dVar2;
            r rVarB;
            y0 y0VarK = a.k(aVarArr);
            r[] rVarArr = new r[aVarArr.length];
            int i = 0;
            while (i < aVarArr.length) {
                r.a aVar = aVarArr[i];
                if (aVar != null) {
                    int[] iArr = aVar.b;
                    if (iArr.length == 0) {
                        bVar2 = this;
                        dVar2 = dVar;
                    } else {
                        if (iArr.length == 1) {
                            bVar2 = this;
                            rVarB = new s(aVar.a, iArr[0], aVar.c);
                            dVar2 = dVar;
                        } else {
                            bVar2 = this;
                            dVar2 = dVar;
                            rVarB = bVar2.b(aVar.a, iArr, aVar.c, dVar2, (y0) y0VarK.get(i));
                        }
                        rVarArr[i] = rVarB;
                    }
                } else {
                    bVar2 = this;
                    dVar2 = dVar;
                }
                i++;
                this = bVar2;
                dVar = dVar2;
            }
            return rVarArr;
        }

        protected a b(e0 e0Var, int[] iArr, int i, f7.d dVar, y0<C0188a> y0Var) {
            return new a(e0Var, iArr, i, dVar, this.a, this.b, this.c, this.d, this.e, this.f, this.g, y0Var, this.h);
        }

        public b(int i, int i2, int i3, float f) {
            this(i, i2, i3, 1279, 719, f, 0.75f, h6.g.a);
        }

        public b(int i, int i2, int i3, int i4, int i5, float f, float f2, h6.g gVar) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = f;
            this.g = f2;
            this.h = gVar;
        }
    }

    protected a(e0 e0Var, int[] iArr, int i, f7.d dVar, long j, long j2, long j3, int i2, int i3, float f, float f2, List<C0188a> list, h6.g gVar) {
        long j4;
        super(e0Var, iArr, i);
        if (j3 < j) {
            h6.t.h("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j4 = j;
        } else {
            j4 = j3;
        }
        this.i = dVar;
        this.j = j * 1000;
        this.k = j2 * 1000;
        this.l = j4 * 1000;
        this.m = i2;
        this.n = i3;
        this.o = f;
        this.p = f2;
        this.q = y0.s(list);
        this.r = gVar;
        this.s = 1.0f;
        this.u = 0;
        this.v = -9223372036854775807L;
        this.x = -2147483647L;
    }

    private static void h(List<y0.a<C0188a>> list, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < list.size(); i++) {
            y0.a<C0188a> aVar = list.get(i);
            if (aVar != null) {
                aVar.i(new C0188a(j, jArr[i]));
            }
        }
    }

    private int j(long j, long j2) {
        long jL = l(j2);
        int i = 0;
        for (int i2 = 0; i2 < this.b; i2++) {
            if (j == Long.MIN_VALUE || !a(i2, j)) {
                androidx.media3.common.a format = getFormat(i2);
                if (i(format, format.j, jL)) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static y0<y0<C0188a>> k(r.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (r.a aVar : aVarArr) {
            if (aVar == null || aVar.b.length <= 1) {
                arrayList.add(null);
            } else {
                y0.a aVarO = y0.o();
                aVarO.i(new C0188a(0L, 0L));
                arrayList.add(aVarO);
            }
        }
        long[][] jArrP = p(aVarArr);
        int[] iArr = new int[jArrP.length];
        long[] jArr = new long[jArrP.length];
        for (int i = 0; i < jArrP.length; i++) {
            long[] jArr2 = jArrP[i];
            jArr[i] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        h(arrayList, jArr);
        y0<Integer> y0VarQ = q(jArrP);
        for (int i2 = 0; i2 < y0VarQ.size(); i2++) {
            int iIntValue = ((Integer) y0VarQ.get(i2)).intValue();
            int i3 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i3;
            jArr[iIntValue] = jArrP[iIntValue][i3];
            h(arrayList, jArr);
        }
        for (int i4 = 0; i4 < aVarArr.length; i4++) {
            if (arrayList.get(i4) != null) {
                jArr[i4] = jArr[i4] * 2;
            }
        }
        h(arrayList, jArr);
        y0.a aVarO2 = y0.o();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            y0.a aVar2 = (y0.a) arrayList.get(i5);
            aVarO2.i(aVar2 == null ? y0.x() : aVar2.m());
        }
        return aVarO2.m();
    }

    private long l(long j) {
        long jR = r(j);
        if (this.q.isEmpty()) {
            return jR;
        }
        int i = 1;
        while (i < this.q.size() - 1 && ((C0188a) this.q.get(i)).a < jR) {
            i++;
        }
        C0188a c0188a = (C0188a) this.q.get(i - 1);
        C0188a c0188a2 = (C0188a) this.q.get(i);
        long j2 = c0188a.a;
        float f = (jR - j2) / (c0188a2.a - j2);
        long j3 = c0188a.b;
        return j3 + ((long) (f * (c0188a2.b - j3)));
    }

    private long m(List<? extends c7.n> list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        c7.n nVar = (c7.n) k1.i(list);
        long j = nVar.g;
        if (j != -9223372036854775807L) {
            long j2 = nVar.h;
            if (j2 != -9223372036854775807L) {
                return j2 - j;
            }
        }
        return -9223372036854775807L;
    }

    private long o(c7.o[] oVarArr, List<? extends c7.n> list) {
        int i = this.t;
        if (i < oVarArr.length && oVarArr[i].next()) {
            c7.o oVar = oVarArr[this.t];
            return oVar.getChunkEndTimeUs() - oVar.getChunkStartTimeUs();
        }
        for (c7.o oVar2 : oVarArr) {
            if (oVar2.next()) {
                return oVar2.getChunkEndTimeUs() - oVar2.getChunkStartTimeUs();
            }
        }
        return m(list);
    }

    private static long[][] p(r.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i = 0; i < aVarArr.length; i++) {
            r.a aVar = aVarArr[i];
            if (aVar == null) {
                jArr[i] = new long[0];
            } else {
                jArr[i] = new long[aVar.b.length];
                int i2 = 0;
                while (true) {
                    int[] iArr = aVar.b;
                    if (i2 >= iArr.length) {
                        break;
                    }
                    long j = aVar.a.a(iArr[i2]).j;
                    long[] jArr2 = jArr[i];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i2] = j;
                    i2++;
                }
                Arrays.sort(jArr[i]);
            }
        }
        return jArr;
    }

    private static y0<Integer> q(long[][] jArr) {
        p1 p1VarE = v1.c().a().e();
        for (int i = 0; i < jArr.length; i++) {
            long[] jArr2 = jArr[i];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i2 = 0;
                while (true) {
                    long[] jArr3 = jArr[i];
                    double dLog = 0.0d;
                    if (i2 >= jArr3.length) {
                        break;
                    }
                    long j = jArr3[i2];
                    if (j != -1) {
                        dLog = Math.log(j);
                    }
                    dArr[i2] = dLog;
                    i2++;
                }
                int i3 = length - 1;
                double d = dArr[i3] - dArr[0];
                int i4 = 0;
                while (i4 < i3) {
                    double d2 = dArr[i4];
                    i4++;
                    p1VarE.put(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i4]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i));
                }
            }
        }
        return y0.s(p1VarE.values());
    }

    private long r(long j) {
        long bitrateEstimate = this.i.getBitrateEstimate();
        this.x = bitrateEstimate;
        long j2 = (long) (bitrateEstimate * this.o);
        long timeToFirstByteEstimateUs = this.i.getTimeToFirstByteEstimateUs();
        if (timeToFirstByteEstimateUs == -9223372036854775807L || j == -9223372036854775807L) {
            return (long) (j2 / this.s);
        }
        float f = j;
        return (long) ((j2 * Math.max((f / this.s) - timeToFirstByteEstimateUs, 0.0f)) / f);
    }

    private long s(long j, long j2) {
        if (j == -9223372036854775807L) {
            return this.j;
        }
        if (j2 != -9223372036854775807L) {
            j -= j2;
        }
        return Math.min((long) (j * this.p), this.j);
    }

    @Override // e7.r
    public void d(long j, long j2, long j3, List<? extends c7.n> list, c7.o[] oVarArr) {
        long jElapsedRealtime = this.r.elapsedRealtime();
        long jO = o(oVarArr, list);
        int i = this.u;
        if (i == 0) {
            this.u = 1;
            this.t = j(jElapsedRealtime, jO);
            return;
        }
        int i2 = this.t;
        int iE = list.isEmpty() ? -1 : e(((c7.n) k1.i(list)).d);
        if (iE != -1) {
            i = ((c7.n) k1.i(list)).e;
            i2 = iE;
        }
        int iJ = j(jElapsedRealtime, jO);
        if (iJ != i2 && !a(i2, jElapsedRealtime)) {
            androidx.media3.common.a format = getFormat(i2);
            androidx.media3.common.a format2 = getFormat(iJ);
            long jS = s(j3, jO);
            int i3 = format2.j;
            int i4 = format.j;
            if ((i3 > i4 && j2 < jS) || (i3 < i4 && j2 >= this.k)) {
                iJ = i2;
            }
        }
        if (iJ != i2) {
            i = 3;
        }
        this.u = i;
        this.t = iJ;
    }

    @Override // e7.c, e7.r
    public void disable() {
        this.w = null;
    }

    @Override // e7.c, e7.r
    public void enable() {
        this.v = -9223372036854775807L;
        this.w = null;
    }

    @Override // e7.c, e7.r
    public int evaluateQueueSize(long j, List<? extends c7.n> list) {
        int i;
        int i2;
        long jElapsedRealtime = this.r.elapsedRealtime();
        if (!t(jElapsedRealtime, list)) {
            return list.size();
        }
        this.v = jElapsedRealtime;
        this.w = list.isEmpty() ? null : (c7.n) k1.i(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jO0 = q0.o0(list.get(size - 1).g - j, this.s);
        long jN = n();
        if (jO0 >= jN) {
            androidx.media3.common.a format = getFormat(j(jElapsedRealtime, m(list)));
            for (int i3 = 0; i3 < size; i3++) {
                c7.n nVar = list.get(i3);
                androidx.media3.common.a aVar = nVar.d;
                if (q0.o0(nVar.g - j, this.s) >= jN && aVar.j < format.j && (i = aVar.w) != -1 && i <= this.n && (i2 = aVar.v) != -1 && i2 <= this.m && i < format.w) {
                    return i3;
                }
            }
        }
        return size;
    }

    @Override // e7.r
    public int getSelectedIndex() {
        return this.t;
    }

    @Override // e7.r
    public Object getSelectionData() {
        return null;
    }

    @Override // e7.r
    public int getSelectionReason() {
        return this.u;
    }

    protected boolean i(androidx.media3.common.a aVar, int i, long j) {
        return ((long) i) <= j;
    }

    protected long n() {
        return this.l;
    }

    @Override // e7.c, e7.r
    public void onPlaybackSpeed(float f) {
        this.s = f;
    }

    protected boolean t(long j, List<? extends c7.n> list) {
        long j2 = this.v;
        if (j2 == -9223372036854775807L || j - j2 >= 1000) {
            return true;
        }
        return (list.isEmpty() || ((c7.n) k1.i(list)).equals(this.w)) ? false : true;
    }
}
