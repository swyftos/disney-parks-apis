package Z0;

import J0.E;
import J0.F;
import M0.InterfaceC1468c;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p267u5.AbstractC5173t;

/* JADX INFO: renamed from: Z0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdaptiveTrackSelection.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C2113a extends AbstractC2115c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p002a1.d f13906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f13907i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f13908j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f13909k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f13910l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f13911m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final float f13912n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float f13913o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AbstractC5173t<C0162a> f13914p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC1468c f13915q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f13916r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f13917s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f13918t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f13919u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f13920v;

    /* JADX INFO: renamed from: Z0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdaptiveTrackSelection.java */
    public static final class C0162a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f13921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f13922b;

        public C0162a(long j10, long j11) {
            this.f13921a = j10;
            this.f13922b = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0162a)) {
                return false;
            }
            C0162a c0162a = (C0162a) obj;
            return this.f13921a == c0162a.f13921a && this.f13922b == c0162a.f13922b;
        }

        public int hashCode() {
            return (((int) this.f13921a) * 31) + ((int) this.f13922b);
        }
    }

    /* JADX INFO: renamed from: Z0.a$b */
    /* JADX INFO: compiled from: AdaptiveTrackSelection.java */
    public static class b implements x.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f13923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f13924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f13925c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f13926d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f13927e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f13928f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f13929g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final InterfaceC1468c f13930h;

        public b() {
            this(ModuleDescriptor.MODULE_VERSION, 25000, 25000, 0.7f);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0015  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // Z0.x.b
        public final x[] a(x.a[] aVarArr, p002a1.d dVar, androidx.media3.exoplayer.source.r.b bVar, E e10) {
            b bVar2;
            p002a1.d dVar2;
            x xVarB;
            AbstractC5173t abstractC5173tQ = C2113a.q(aVarArr);
            x[] xVarArr = new x[aVarArr.length];
            int i10 = 0;
            while (i10 < aVarArr.length) {
                x.a aVar = aVarArr[i10];
                if (aVar != null) {
                    int[] iArr = aVar.f14075b;
                    if (iArr.length == 0) {
                        bVar2 = this;
                        dVar2 = dVar;
                    } else {
                        if (iArr.length == 1) {
                            bVar2 = this;
                            xVarB = new y(aVar.f14074a, iArr[0], aVar.f14076c);
                            dVar2 = dVar;
                        } else {
                            bVar2 = this;
                            dVar2 = dVar;
                            xVarB = bVar2.b(aVar.f14074a, iArr, aVar.f14076c, dVar2, (AbstractC5173t) abstractC5173tQ.get(i10));
                        }
                        xVarArr[i10] = xVarB;
                    }
                } else {
                    bVar2 = this;
                    dVar2 = dVar;
                }
                i10++;
                this = bVar2;
                dVar = dVar2;
            }
            return xVarArr;
        }

        protected C2113a b(F f10, int[] iArr, int i10, p002a1.d dVar, AbstractC5173t<C0162a> abstractC5173t) {
            return new C2113a(f10, iArr, i10, dVar, this.f13923a, this.f13924b, this.f13925c, this.f13926d, this.f13927e, this.f13928f, this.f13929g, abstractC5173t, this.f13930h);
        }

        public b(int i10, int i11, int i12, float f10) {
            this(i10, i11, i12, 1279, 719, f10, 0.75f, InterfaceC1468c.f7416a);
        }

        public b(int i10, int i11, int i12, int i13, int i14, float f10, float f11, InterfaceC1468c interfaceC1468c) {
            this.f13923a = i10;
            this.f13924b = i11;
            this.f13925c = i12;
            this.f13926d = i13;
            this.f13927e = i14;
            this.f13928f = f10;
            this.f13929g = f11;
            this.f13930h = interfaceC1468c;
        }
    }

    protected C2113a(F f10, int[] iArr, int i10, p002a1.d dVar, long j10, long j11, long j12, int i11, int i12, float f11, float f12, List<C0162a> list, InterfaceC1468c interfaceC1468c) {
        long j13;
        super(f10, iArr, i10);
        if (j12 < j10) {
            M0.m.h("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j13 = j10;
        } else {
            j13 = j12;
        }
        this.f13906h = dVar;
        this.f13907i = j10 * 1000;
        this.f13908j = j11 * 1000;
        this.f13909k = j13 * 1000;
        this.f13910l = i11;
        this.f13911m = i12;
        this.f13912n = f11;
        this.f13913o = f12;
        this.f13914p = AbstractC5173t.v(list);
        this.f13915q = interfaceC1468c;
        this.f13916r = 1.0f;
        this.f13918t = 0;
        this.f13919u = -9223372036854775807L;
        this.f13920v = -2147483647L;
    }

    private static void p(List<AbstractC5173t.a<C0162a>> list, long[] jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            AbstractC5173t.a<C0162a> aVar = list.get(i10);
            if (aVar != null) {
                aVar.a(new C0162a(j10, jArr[i10]));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AbstractC5173t<AbstractC5173t<C0162a>> q(x.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (x.a aVar : aVarArr) {
            if (aVar == null || aVar.f14075b.length <= 1) {
                arrayList.add(null);
            } else {
                AbstractC5173t.a aVarS = AbstractC5173t.s();
                aVarS.a(new C0162a(0L, 0L));
                arrayList.add(aVarS);
            }
        }
        long[][] jArrR = r(aVarArr);
        int[] iArr = new int[jArrR.length];
        long[] jArr = new long[jArrR.length];
        for (int i10 = 0; i10 < jArrR.length; i10++) {
            long[] jArr2 = jArrR[i10];
            jArr[i10] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        p(arrayList, jArr);
        AbstractC5173t<Integer> abstractC5173tS = s(jArrR);
        for (int i11 = 0; i11 < abstractC5173tS.size(); i11++) {
            int iIntValue = abstractC5173tS.get(i11).intValue();
            int i12 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i12;
            jArr[iIntValue] = jArrR[iIntValue][i12];
            p(arrayList, jArr);
        }
        for (int i13 = 0; i13 < aVarArr.length; i13++) {
            if (arrayList.get(i13) != null) {
                jArr[i13] = jArr[i13] * 2;
            }
        }
        p(arrayList, jArr);
        AbstractC5173t.a aVarS2 = AbstractC5173t.s();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            AbstractC5173t.a aVar2 = (AbstractC5173t.a) arrayList.get(i14);
            aVarS2.a(aVar2 == null ? AbstractC5173t.B() : aVar2.k());
        }
        return aVarS2.k();
    }

    private static long[][] r(x.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            x.a aVar = aVarArr[i10];
            if (aVar == null) {
                jArr[i10] = new long[0];
            } else {
                jArr[i10] = new long[aVar.f14075b.length];
                int i11 = 0;
                while (true) {
                    int[] iArr = aVar.f14075b;
                    if (i11 >= iArr.length) {
                        break;
                    }
                    long j10 = aVar.f14074a.a(iArr[i11]).f3458i;
                    long[] jArr2 = jArr[i10];
                    if (j10 == -1) {
                        j10 = 0;
                    }
                    jArr2[i11] = j10;
                    i11++;
                }
                Arrays.sort(jArr[i10]);
            }
        }
        return jArr;
    }

    private static AbstractC5173t<Integer> s(long[][] jArr) {
        p267u5.E e10 = p267u5.F.c().a().e();
        for (int i10 = 0; i10 < jArr.length; i10++) {
            long[] jArr2 = jArr[i10];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i11 = 0;
                while (true) {
                    long[] jArr3 = jArr[i10];
                    double dLog = 0.0d;
                    if (i11 >= jArr3.length) {
                        break;
                    }
                    long j10 = jArr3[i11];
                    if (j10 != -1) {
                        dLog = Math.log(j10);
                    }
                    dArr[i11] = dLog;
                    i11++;
                }
                int i12 = length - 1;
                double d10 = dArr[i12] - dArr[0];
                int i13 = 0;
                while (i13 < i12) {
                    double d11 = dArr[i13];
                    i13++;
                    e10.put(Double.valueOf(d10 == 0.0d ? 1.0d : (((d11 + dArr[i13]) * 0.5d) - dArr[0]) / d10), Integer.valueOf(i10));
                }
            }
        }
        return AbstractC5173t.v(e10.values());
    }

    @Override // Z0.x
    public int h() {
        return this.f13917s;
    }

    @Override // Z0.AbstractC2115c, Z0.x
    public void i(float f10) {
        this.f13916r = f10;
    }

    @Override // Z0.AbstractC2115c, Z0.x
    public void l() {
        this.f13919u = -9223372036854775807L;
    }

    @Override // Z0.AbstractC2115c, Z0.x
    public void g() {
    }
}
