package p002a1;

import K0.E;
import K0.F;
import N0.InterfaceC0576c;
import N0.m;
import androidx.media3.exoplayer.source.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p008b1.d;
import v5.t;
import v5.y;

/* JADX INFO: renamed from: a1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdaptiveTrackSelection.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0763a extends AbstractC0765c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f5445h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f5446i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f5447j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f5448k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f5449l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f5450m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final float f5451n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float f5452o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final t<C0066a> f5453p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC0576c f5454q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f5455r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f5456s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f5457t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f5458u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f5459v;

    /* JADX INFO: renamed from: a1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdaptiveTrackSelection.java */
    public static final class C0066a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f5460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f5461b;

        public C0066a(long j5, long j6) {
            this.f5460a = j5;
            this.f5461b = j6;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0066a)) {
                return false;
            }
            C0066a c0066a = (C0066a) obj;
            return this.f5460a == c0066a.f5460a && this.f5461b == c0066a.f5461b;
        }

        public int hashCode() {
            return (((int) this.f5460a) * 31) + ((int) this.f5461b);
        }
    }

    /* JADX INFO: renamed from: a1.a$b */
    /* JADX INFO: compiled from: AdaptiveTrackSelection.java */
    public static class b implements x.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f5464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f5465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f5466e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f5467f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f5468g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final InterfaceC0576c f5469h;

        public b() {
            this(10000, 25000, 25000, 0.7f);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0015  */
        @Override // a1.x.b
        public final x[] a(x.a[] aVarArr, d dVar, r.b bVar, E e5) {
            b bVar2;
            d dVar2;
            x xVarB;
            t tVarQ = C0763a.q(aVarArr);
            x[] xVarArr = new x[aVarArr.length];
            int i5 = 0;
            while (i5 < aVarArr.length) {
                x.a aVar = aVarArr[i5];
                if (aVar != null) {
                    int[] iArr = aVar.f5614b;
                    if (iArr.length == 0) {
                        bVar2 = this;
                        dVar2 = dVar;
                    } else {
                        if (iArr.length == 1) {
                            bVar2 = this;
                            xVarB = new y(aVar.f5613a, iArr[0], aVar.f5615c);
                            dVar2 = dVar;
                        } else {
                            bVar2 = this;
                            dVar2 = dVar;
                            xVarB = bVar2.b(aVar.f5613a, iArr, aVar.f5615c, dVar2, (t) tVarQ.get(i5));
                        }
                        xVarArr[i5] = xVarB;
                    }
                } else {
                    bVar2 = this;
                    dVar2 = dVar;
                }
                i5++;
                this = bVar2;
                dVar = dVar2;
            }
            return xVarArr;
        }

        protected C0763a b(F f5, int[] iArr, int i5, d dVar, t<C0066a> tVar) {
            return new C0763a(f5, iArr, i5, dVar, this.f5462a, this.f5463b, this.f5464c, this.f5465d, this.f5466e, this.f5467f, this.f5468g, tVar, this.f5469h);
        }

        public b(int i5, int i6, int i7, float f5) {
            this(i5, i6, i7, 1279, 719, f5, 0.75f, InterfaceC0576c.f3069a);
        }

        public b(int i5, int i6, int i7, int i8, int i9, float f5, float f6, InterfaceC0576c interfaceC0576c) {
            this.f5462a = i5;
            this.f5463b = i6;
            this.f5464c = i7;
            this.f5465d = i8;
            this.f5466e = i9;
            this.f5467f = f5;
            this.f5468g = f6;
            this.f5469h = interfaceC0576c;
        }
    }

    protected C0763a(F f5, int[] iArr, int i5, d dVar, long j5, long j6, long j7, int i6, int i7, float f6, float f7, List<C0066a> list, InterfaceC0576c interfaceC0576c) {
        long j8;
        super(f5, iArr, i5);
        if (j7 < j5) {
            m.h("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j8 = j5;
        } else {
            j8 = j7;
        }
        this.f5445h = dVar;
        this.f5446i = j5 * 1000;
        this.f5447j = j6 * 1000;
        this.f5448k = j8 * 1000;
        this.f5449l = i6;
        this.f5450m = i7;
        this.f5451n = f6;
        this.f5452o = f7;
        this.f5453p = t.v(list);
        this.f5454q = interfaceC0576c;
        this.f5455r = 1.0f;
        this.f5457t = 0;
        this.f5458u = -9223372036854775807L;
        this.f5459v = -2147483647L;
    }

    private static void p(List<t.a<C0066a>> list, long[] jArr) {
        long j5 = 0;
        for (long j6 : jArr) {
            j5 += j6;
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            t.a<C0066a> aVar = list.get(i5);
            if (aVar != null) {
                aVar.h(new C0066a(j5, jArr[i5]));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static t<t<C0066a>> q(x.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (x.a aVar : aVarArr) {
            if (aVar == null || aVar.f5614b.length <= 1) {
                arrayList.add(null);
            } else {
                t.a aVarS = t.s();
                aVarS.h(new C0066a(0L, 0L));
                arrayList.add(aVarS);
            }
        }
        long[][] jArrR = r(aVarArr);
        int[] iArr = new int[jArrR.length];
        long[] jArr = new long[jArrR.length];
        for (int i5 = 0; i5 < jArrR.length; i5++) {
            long[] jArr2 = jArrR[i5];
            jArr[i5] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        p(arrayList, jArr);
        t<Integer> tVarS = s(jArrR);
        for (int i6 = 0; i6 < tVarS.size(); i6++) {
            int iIntValue = ((Integer) tVarS.get(i6)).intValue();
            int i7 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i7;
            jArr[iIntValue] = jArrR[iIntValue][i7];
            p(arrayList, jArr);
        }
        for (int i8 = 0; i8 < aVarArr.length; i8++) {
            if (arrayList.get(i8) != null) {
                jArr[i8] = jArr[i8] * 2;
            }
        }
        p(arrayList, jArr);
        t.a aVarS2 = t.s();
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            t.a aVar2 = (t.a) arrayList.get(i9);
            aVarS2.h(aVar2 == null ? t.z() : aVar2.k());
        }
        return aVarS2.k();
    }

    private static long[][] r(x.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i5 = 0; i5 < aVarArr.length; i5++) {
            x.a aVar = aVarArr[i5];
            if (aVar == null) {
                jArr[i5] = new long[0];
            } else {
                jArr[i5] = new long[aVar.f5614b.length];
                int i6 = 0;
                while (true) {
                    int[] iArr = aVar.f5614b;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    long j5 = aVar.f5613a.a(iArr[i6]).f1903i;
                    long[] jArr2 = jArr[i5];
                    if (j5 == -1) {
                        j5 = 0;
                    }
                    jArr2[i6] = j5;
                    i6++;
                }
                Arrays.sort(jArr[i5]);
            }
        }
        return jArr;
    }

    private static t<Integer> s(long[][] jArr) {
        y yVarE = v5.F.c().a().e();
        for (int i5 = 0; i5 < jArr.length; i5++) {
            long[] jArr2 = jArr[i5];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i6 = 0;
                while (true) {
                    long[] jArr3 = jArr[i5];
                    double dLog = 0.0d;
                    if (i6 >= jArr3.length) {
                        break;
                    }
                    long j5 = jArr3[i6];
                    if (j5 != -1) {
                        dLog = Math.log(j5);
                    }
                    dArr[i6] = dLog;
                    i6++;
                }
                int i7 = length - 1;
                double d5 = dArr[i7] - dArr[0];
                int i8 = 0;
                while (i8 < i7) {
                    double d6 = dArr[i8];
                    i8++;
                    yVarE.put(Double.valueOf(d5 == 0.0d ? 1.0d : (((d6 + dArr[i8]) * 0.5d) - dArr[0]) / d5), Integer.valueOf(i5));
                }
            }
        }
        return t.v(yVarE.values());
    }

    @Override // p002a1.x
    public int h() {
        return this.f5456s;
    }

    @Override // p002a1.AbstractC0765c, p002a1.x
    public void i(float f5) {
        this.f5455r = f5;
    }

    @Override // p002a1.AbstractC0765c, p002a1.x
    public void l() {
        this.f5458u = -9223372036854775807L;
    }

    @Override // p002a1.AbstractC0765c, p002a1.x
    public void g() {
    }
}
