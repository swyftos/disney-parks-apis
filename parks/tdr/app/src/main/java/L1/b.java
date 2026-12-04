package L1;

import N0.C0574a;
import N0.G;
import N0.m;
import N0.v;
import android.util.Pair;
import androidx.media3.common.ParserException;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.O;
import p023e1.T;
import p023e1.r;
import p023e1.u;

/* JADX INFO: compiled from: WavExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements InterfaceC1161p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f2686h = new u() { // from class: L1.a
        @Override // p023e1.u
        public final InterfaceC1161p[] e() {
            return b.d();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f2687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f2688b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InterfaceC0029b f2691e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2689c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f2690d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2692f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f2693g = -1;

    /* JADX INFO: compiled from: WavExtractor.java */
    private static final class a implements InterfaceC0029b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int[] f2694m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int[] f2695n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f2696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O f2697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final L1.c f2698c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f2699d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f2700e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final v f2701f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f2702g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final K0.r f2703h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f2704i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f2705j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f2706k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f2707l;

        public a(r rVar, O o5, L1.c cVar) throws ParserException {
            this.f2696a = rVar;
            this.f2697b = o5;
            this.f2698c = cVar;
            int iMax = Math.max(1, cVar.f2718c / 10);
            this.f2702g = iMax;
            v vVar = new v(cVar.f2722g);
            vVar.z();
            int iZ = vVar.z();
            this.f2699d = iZ;
            int i5 = cVar.f2717b;
            int i6 = (((cVar.f2720e - (i5 * 4)) * 8) / (cVar.f2721f * i5)) + 1;
            if (iZ == i6) {
                int iJ = G.j(iMax, iZ);
                this.f2700e = new byte[cVar.f2720e * iJ];
                this.f2701f = new v(iJ * h(iZ, i5));
                int i7 = ((cVar.f2718c * cVar.f2720e) * 8) / iZ;
                this.f2703h = new K0.r.b().o0("audio/raw").M(i7).j0(i7).f0(h(iMax, i5)).N(cVar.f2717b).p0(cVar.f2718c).i0(2).K();
                return;
            }
            throw ParserException.a("Expected frames per block: " + i6 + "; got: " + iZ, null);
        }

        private void d(byte[] bArr, int i5, v vVar) {
            for (int i6 = 0; i6 < i5; i6++) {
                for (int i7 = 0; i7 < this.f2698c.f2717b; i7++) {
                    e(bArr, i6, i7, vVar.e());
                }
            }
            int iG = g(this.f2699d * i5);
            vVar.U(0);
            vVar.T(iG);
        }

        private void e(byte[] bArr, int i5, int i6, byte[] bArr2) {
            L1.c cVar = this.f2698c;
            int i7 = cVar.f2720e;
            int i8 = cVar.f2717b;
            int i9 = (i5 * i7) + (i6 * 4);
            int i10 = (i8 * 4) + i9;
            int i11 = (i7 / i8) - 4;
            int iO = (short) (((bArr[i9 + 1] & 255) << 8) | (bArr[i9] & 255));
            int iMin = Math.min(bArr[i9 + 2] & 255, 88);
            int i12 = f2695n[iMin];
            int i13 = ((i5 * this.f2699d * i8) + i6) * 2;
            bArr2[i13] = (byte) (iO & 255);
            bArr2[i13 + 1] = (byte) (iO >> 8);
            for (int i14 = 0; i14 < i11 * 2; i14++) {
                byte b5 = bArr[((i14 / 8) * i8 * 4) + i10 + ((i14 / 2) % 4)];
                int i15 = i14 % 2 == 0 ? b5 & 15 : (b5 & 255) >> 4;
                int i16 = ((((i15 & 7) * 2) + 1) * i12) >> 3;
                if ((i15 & 8) != 0) {
                    i16 = -i16;
                }
                iO = G.o(iO + i16, -32768, 32767);
                i13 += i8 * 2;
                bArr2[i13] = (byte) (iO & 255);
                bArr2[i13 + 1] = (byte) (iO >> 8);
                int i17 = iMin + f2694m[i15];
                int[] iArr = f2695n;
                iMin = G.o(i17, 0, iArr.length - 1);
                i12 = iArr[iMin];
            }
        }

        private int f(int i5) {
            return i5 / (this.f2698c.f2717b * 2);
        }

        private int g(int i5) {
            return h(i5, this.f2698c.f2717b);
        }

        private static int h(int i5, int i6) {
            return i5 * 2 * i6;
        }

        private void i(int i5) {
            long jU0 = this.f2705j + G.U0(this.f2707l, 1000000L, this.f2698c.f2718c);
            int iG = g(i5);
            this.f2697b.b(jU0, 1, iG, this.f2706k - iG, null);
            this.f2707l += (long) i5;
            this.f2706k -= iG;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0038 A[LOOP:0: B:6:0x001e->B:12:0x0038, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:23:0x003e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:25:0x001b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        /* JADX WARN: Code duplicated, block: B:9:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // L1.b.InterfaceC0029b
        public boolean a(p023e1.InterfaceC1162q r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.f2702g
                int r1 = r6.f2706k
                int r1 = r6.f(r1)
                int r0 = r0 - r1
                int r1 = r6.f2699d
                int r0 = N0.G.j(r0, r1)
                L1.c r1 = r6.f2698c
                int r1 = r1.f2720e
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.f2704i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.f2700e
                int r5 = r6.f2704i
                int r3 = r7.c(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.f2704i
                int r4 = r4 + r3
                r6.f2704i = r4
                goto L1e
            L3e:
                int r7 = r6.f2704i
                L1.c r8 = r6.f2698c
                int r8 = r8.f2720e
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.f2700e
                N0.v r9 = r6.f2701f
                r6.d(r8, r7, r9)
                int r8 = r6.f2704i
                L1.c r9 = r6.f2698c
                int r9 = r9.f2720e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f2704i = r8
                N0.v r7 = r6.f2701f
                int r7 = r7.g()
                e1.O r8 = r6.f2697b
                N0.v r9 = r6.f2701f
                r8.e(r9, r7)
                int r8 = r6.f2706k
                int r8 = r8 + r7
                r6.f2706k = r8
                int r7 = r6.f(r8)
                int r8 = r6.f2702g
                if (r7 < r8) goto L75
                r6.i(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.f2706k
                int r7 = r6.f(r7)
                if (r7 <= 0) goto L82
                r6.i(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: L1.b.a.a(e1.q, long):boolean");
        }

        @Override // L1.b.InterfaceC0029b
        public void b(int i5, long j5) {
            this.f2696a.q(new e(this.f2698c, this.f2699d, i5, j5));
            this.f2697b.a(this.f2703h);
        }

        @Override // L1.b.InterfaceC0029b
        public void c(long j5) {
            this.f2704i = 0;
            this.f2705j = j5;
            this.f2706k = 0;
            this.f2707l = 0L;
        }
    }

    /* JADX INFO: renamed from: L1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WavExtractor.java */
    private interface InterfaceC0029b {
        boolean a(InterfaceC1162q interfaceC1162q, long j5) throws IOException;

        void b(int i5, long j5) throws ParserException;

        void c(long j5);
    }

    /* JADX INFO: compiled from: WavExtractor.java */
    private static final class c implements InterfaceC0029b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f2708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O f2709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final L1.c f2710c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final K0.r f2711d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f2712e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f2713f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f2714g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f2715h;

        public c(r rVar, O o5, L1.c cVar, String str, int i5) throws ParserException {
            this.f2708a = rVar;
            this.f2709b = o5;
            this.f2710c = cVar;
            int i6 = (cVar.f2717b * cVar.f2721f) / 8;
            if (cVar.f2720e == i6) {
                int i7 = cVar.f2718c;
                int i8 = i7 * i6 * 8;
                int iMax = Math.max(i6, (i7 * i6) / 10);
                this.f2712e = iMax;
                this.f2711d = new K0.r.b().o0(str).M(i8).j0(i8).f0(iMax).N(cVar.f2717b).p0(cVar.f2718c).i0(i5).K();
                return;
            }
            throw ParserException.a("Expected block size: " + i6 + "; got: " + cVar.f2720e, null);
        }

        @Override // L1.b.InterfaceC0029b
        public boolean a(InterfaceC1162q interfaceC1162q, long j5) throws IOException {
            int i5;
            int i6;
            long j6 = j5;
            while (j6 > 0 && (i5 = this.f2714g) < (i6 = this.f2712e)) {
                int iF = this.f2709b.f(interfaceC1162q, (int) Math.min(i6 - i5, j6), true);
                if (iF == -1) {
                    j6 = 0;
                } else {
                    this.f2714g += iF;
                    j6 -= (long) iF;
                }
            }
            L1.c cVar = this.f2710c;
            int i7 = cVar.f2720e;
            int i8 = this.f2714g / i7;
            if (i8 > 0) {
                long jU0 = this.f2713f + G.U0(this.f2715h, 1000000L, cVar.f2718c);
                int i9 = i8 * i7;
                int i10 = this.f2714g - i9;
                this.f2709b.b(jU0, 1, i9, i10, null);
                this.f2715h += (long) i8;
                this.f2714g = i10;
            }
            return j6 <= 0;
        }

        @Override // L1.b.InterfaceC0029b
        public void b(int i5, long j5) {
            this.f2708a.q(new e(this.f2710c, 1, i5, j5));
            this.f2709b.a(this.f2711d);
        }

        @Override // L1.b.InterfaceC0029b
        public void c(long j5) {
            this.f2713f = j5;
            this.f2714g = 0;
            this.f2715h = 0L;
        }
    }

    public static /* synthetic */ InterfaceC1161p[] d() {
        return new InterfaceC1161p[]{new b()};
    }

    @EnsuresNonNull({"extractorOutput", "trackOutput"})
    private void g() {
        C0574a.i(this.f2688b);
        G.h(this.f2687a);
    }

    private void i(InterfaceC1162q interfaceC1162q) throws IOException {
        C0574a.g(interfaceC1162q.getPosition() == 0);
        int i5 = this.f2692f;
        if (i5 != -1) {
            interfaceC1162q.m(i5);
            this.f2689c = 4;
        } else {
            if (!d.a(interfaceC1162q)) {
                throw ParserException.a("Unsupported or unrecognized wav file type.", null);
            }
            interfaceC1162q.m((int) (interfaceC1162q.j() - interfaceC1162q.getPosition()));
            this.f2689c = 1;
        }
    }

    @RequiresNonNull({"extractorOutput", "trackOutput"})
    private void j(InterfaceC1162q interfaceC1162q) throws IOException {
        L1.c cVarB = d.b(interfaceC1162q);
        int i5 = cVarB.f2716a;
        if (i5 == 17) {
            this.f2691e = new a(this.f2687a, this.f2688b, cVarB);
        } else if (i5 == 6) {
            this.f2691e = new c(this.f2687a, this.f2688b, cVarB, "audio/g711-alaw", -1);
        } else if (i5 == 7) {
            this.f2691e = new c(this.f2687a, this.f2688b, cVarB, "audio/g711-mlaw", -1);
        } else {
            int iA = T.a(i5, cVarB.f2721f);
            if (iA == 0) {
                throw ParserException.c("Unsupported WAV format type: " + cVarB.f2716a);
            }
            this.f2691e = new c(this.f2687a, this.f2688b, cVarB, "audio/raw", iA);
        }
        this.f2689c = 3;
    }

    private void l(InterfaceC1162q interfaceC1162q) throws IOException {
        this.f2690d = d.c(interfaceC1162q);
        this.f2689c = 2;
    }

    private int m(InterfaceC1162q interfaceC1162q) throws IOException {
        C0574a.g(this.f2693g != -1);
        return ((InterfaceC0029b) C0574a.e(this.f2691e)).a(interfaceC1162q, this.f2693g - interfaceC1162q.getPosition()) ? -1 : 0;
    }

    private void n(InterfaceC1162q interfaceC1162q) throws IOException {
        Pair<Long, Long> pairE = d.e(interfaceC1162q);
        this.f2692f = ((Long) pairE.first).intValue();
        long jLongValue = ((Long) pairE.second).longValue();
        long j5 = this.f2690d;
        if (j5 != -1 && jLongValue == 4294967295L) {
            jLongValue = j5;
        }
        this.f2693g = ((long) this.f2692f) + jLongValue;
        long jB = interfaceC1162q.b();
        if (jB != -1 && this.f2693g > jB) {
            m.h("WavExtractor", "Data exceeds input length: " + this.f2693g + ", " + jB);
            this.f2693g = jB;
        }
        ((InterfaceC0029b) C0574a.e(this.f2691e)).b(this.f2692f, this.f2693g);
        this.f2689c = 4;
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        this.f2689c = j5 == 0 ? 0 : 4;
        InterfaceC0029b interfaceC0029b = this.f2691e;
        if (interfaceC0029b != null) {
            interfaceC0029b.c(j6);
        }
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        return d.a(interfaceC1162q);
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        g();
        int i6 = this.f2689c;
        if (i6 == 0) {
            i(interfaceC1162q);
            return 0;
        }
        if (i6 == 1) {
            l(interfaceC1162q);
            return 0;
        }
        if (i6 == 2) {
            j(interfaceC1162q);
            return 0;
        }
        if (i6 == 3) {
            n(interfaceC1162q);
            return 0;
        }
        if (i6 == 4) {
            return m(interfaceC1162q);
        }
        throw new IllegalStateException();
    }

    @Override // p023e1.InterfaceC1161p
    public void h(r rVar) {
        this.f2687a = rVar;
        this.f2688b = rVar.s(0, 1);
        rVar.n();
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }
}
