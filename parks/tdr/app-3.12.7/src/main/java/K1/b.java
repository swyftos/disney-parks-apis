package K1;

import M0.C1466a;
import M0.G;
import M0.m;
import M0.v;
import android.util.Pair;
import androidx.media3.common.ParserException;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.I;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;
import p042d1.O;
import p042d1.T;
import p042d1.r;
import p042d1.u;

/* JADX INFO: compiled from: WavExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements InterfaceC3281p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f4416h = new u() { // from class: K1.a
        @Override // p042d1.u
        public final InterfaceC3281p[] e() {
            return b.d();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f4417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f4418b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InterfaceC0055b f4421e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4419c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f4420d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4422f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f4423g = -1;

    /* JADX INFO: compiled from: WavExtractor.java */
    private static final class a implements InterfaceC0055b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int[] f4424m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int[] f4425n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f4426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O f4427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final K1.c f4428c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f4429d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f4430e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final v f4431f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f4432g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final J0.r f4433h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f4434i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f4435j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f4436k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f4437l;

        public a(r rVar, O o10, K1.c cVar) throws ParserException {
            this.f4426a = rVar;
            this.f4427b = o10;
            this.f4428c = cVar;
            int iMax = Math.max(1, cVar.f4448c / 10);
            this.f4432g = iMax;
            v vVar = new v(cVar.f4452g);
            vVar.z();
            int iZ = vVar.z();
            this.f4429d = iZ;
            int i10 = cVar.f4447b;
            int i11 = (((cVar.f4450e - (i10 * 4)) * 8) / (cVar.f4451f * i10)) + 1;
            if (iZ == i11) {
                int iJ = G.j(iMax, iZ);
                this.f4430e = new byte[cVar.f4450e * iJ];
                this.f4431f = new v(iJ * h(iZ, i10));
                int i12 = ((cVar.f4448c * cVar.f4450e) * 8) / iZ;
                this.f4433h = new J0.r.b().o0("audio/raw").M(i12).j0(i12).f0(h(iMax, i10)).N(cVar.f4447b).p0(cVar.f4448c).i0(2).K();
                return;
            }
            throw ParserException.a("Expected frames per block: " + i11 + "; got: " + iZ, null);
        }

        private void d(byte[] bArr, int i10, v vVar) {
            for (int i11 = 0; i11 < i10; i11++) {
                for (int i12 = 0; i12 < this.f4428c.f4447b; i12++) {
                    e(bArr, i11, i12, vVar.e());
                }
            }
            int iG = g(this.f4429d * i10);
            vVar.U(0);
            vVar.T(iG);
        }

        private void e(byte[] bArr, int i10, int i11, byte[] bArr2) {
            K1.c cVar = this.f4428c;
            int i12 = cVar.f4450e;
            int i13 = cVar.f4447b;
            int i14 = (i10 * i12) + (i11 * 4);
            int i15 = (i13 * 4) + i14;
            int i16 = (i12 / i13) - 4;
            int iO = (short) (((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255));
            int iMin = Math.min(bArr[i14 + 2] & 255, 88);
            int i17 = f4425n[iMin];
            int i18 = ((i10 * this.f4429d * i13) + i11) * 2;
            bArr2[i18] = (byte) (iO & 255);
            bArr2[i18 + 1] = (byte) (iO >> 8);
            for (int i19 = 0; i19 < i16 * 2; i19++) {
                byte b10 = bArr[((i19 / 8) * i13 * 4) + i15 + ((i19 / 2) % 4)];
                int i20 = i19 % 2 == 0 ? b10 & 15 : (b10 & 255) >> 4;
                int i21 = ((((i20 & 7) * 2) + 1) * i17) >> 3;
                if ((i20 & 8) != 0) {
                    i21 = -i21;
                }
                iO = G.o(iO + i21, -32768, 32767);
                i18 += i13 * 2;
                bArr2[i18] = (byte) (iO & 255);
                bArr2[i18 + 1] = (byte) (iO >> 8);
                int i22 = iMin + f4424m[i20];
                int[] iArr = f4425n;
                iMin = G.o(i22, 0, iArr.length - 1);
                i17 = iArr[iMin];
            }
        }

        private int f(int i10) {
            return i10 / (this.f4428c.f4447b * 2);
        }

        private int g(int i10) {
            return h(i10, this.f4428c.f4447b);
        }

        private static int h(int i10, int i11) {
            return i10 * 2 * i11;
        }

        private void i(int i10) {
            long jU0 = this.f4435j + G.U0(this.f4437l, 1000000L, this.f4428c.f4448c);
            int iG = g(i10);
            this.f4427b.c(jU0, 1, iG, this.f4436k - iG, null);
            this.f4437l += (long) i10;
            this.f4436k -= iG;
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
        @Override // K1.b.InterfaceC0055b
        public boolean a(p042d1.InterfaceC3282q r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.f4432g
                int r1 = r6.f4436k
                int r1 = r6.f(r1)
                int r0 = r0 - r1
                int r1 = r6.f4429d
                int r0 = M0.G.j(r0, r1)
                K1.c r1 = r6.f4428c
                int r1 = r1.f4450e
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
                int r3 = r6.f4434i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.f4430e
                int r5 = r6.f4434i
                int r3 = r7.c(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.f4434i
                int r4 = r4 + r3
                r6.f4434i = r4
                goto L1e
            L3e:
                int r7 = r6.f4434i
                K1.c r8 = r6.f4428c
                int r8 = r8.f4450e
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.f4430e
                M0.v r9 = r6.f4431f
                r6.d(r8, r7, r9)
                int r8 = r6.f4434i
                K1.c r9 = r6.f4428c
                int r9 = r9.f4450e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f4434i = r8
                M0.v r7 = r6.f4431f
                int r7 = r7.g()
                d1.O r8 = r6.f4427b
                M0.v r9 = r6.f4431f
                r8.d(r9, r7)
                int r8 = r6.f4436k
                int r8 = r8 + r7
                r6.f4436k = r8
                int r7 = r6.f(r8)
                int r8 = r6.f4432g
                if (r7 < r8) goto L75
                r6.i(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.f4436k
                int r7 = r6.f(r7)
                if (r7 <= 0) goto L82
                r6.i(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: K1.b.a.a(d1.q, long):boolean");
        }

        @Override // K1.b.InterfaceC0055b
        public void b(int i10, long j10) {
            this.f4426a.k(new e(this.f4428c, this.f4429d, i10, j10));
            this.f4427b.f(this.f4433h);
        }

        @Override // K1.b.InterfaceC0055b
        public void c(long j10) {
            this.f4434i = 0;
            this.f4435j = j10;
            this.f4436k = 0;
            this.f4437l = 0L;
        }
    }

    /* JADX INFO: renamed from: K1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WavExtractor.java */
    private interface InterfaceC0055b {
        boolean a(InterfaceC3282q interfaceC3282q, long j10) throws IOException;

        void b(int i10, long j10) throws ParserException;

        void c(long j10);
    }

    /* JADX INFO: compiled from: WavExtractor.java */
    private static final class c implements InterfaceC0055b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f4438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O f4439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final K1.c f4440c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final J0.r f4441d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f4442e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f4443f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f4444g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f4445h;

        public c(r rVar, O o10, K1.c cVar, String str, int i10) throws ParserException {
            this.f4438a = rVar;
            this.f4439b = o10;
            this.f4440c = cVar;
            int i11 = (cVar.f4447b * cVar.f4451f) / 8;
            if (cVar.f4450e == i11) {
                int i12 = cVar.f4448c;
                int i13 = i12 * i11 * 8;
                int iMax = Math.max(i11, (i12 * i11) / 10);
                this.f4442e = iMax;
                this.f4441d = new J0.r.b().o0(str).M(i13).j0(i13).f0(iMax).N(cVar.f4447b).p0(cVar.f4448c).i0(i10).K();
                return;
            }
            throw ParserException.a("Expected block size: " + i11 + "; got: " + cVar.f4450e, null);
        }

        @Override // K1.b.InterfaceC0055b
        public boolean a(InterfaceC3282q interfaceC3282q, long j10) throws IOException {
            int i10;
            int i11;
            long j11 = j10;
            while (j11 > 0 && (i10 = this.f4444g) < (i11 = this.f4442e)) {
                int iE = this.f4439b.e(interfaceC3282q, (int) Math.min(i11 - i10, j11), true);
                if (iE == -1) {
                    j11 = 0;
                } else {
                    this.f4444g += iE;
                    j11 -= (long) iE;
                }
            }
            K1.c cVar = this.f4440c;
            int i12 = cVar.f4450e;
            int i13 = this.f4444g / i12;
            if (i13 > 0) {
                long jU0 = this.f4443f + G.U0(this.f4445h, 1000000L, cVar.f4448c);
                int i14 = i13 * i12;
                int i15 = this.f4444g - i14;
                this.f4439b.c(jU0, 1, i14, i15, null);
                this.f4445h += (long) i13;
                this.f4444g = i15;
            }
            return j11 <= 0;
        }

        @Override // K1.b.InterfaceC0055b
        public void b(int i10, long j10) {
            this.f4438a.k(new e(this.f4440c, 1, i10, j10));
            this.f4439b.f(this.f4441d);
        }

        @Override // K1.b.InterfaceC0055b
        public void c(long j10) {
            this.f4443f = j10;
            this.f4444g = 0;
            this.f4445h = 0L;
        }
    }

    public static /* synthetic */ InterfaceC3281p[] d() {
        return new InterfaceC3281p[]{new b()};
    }

    @EnsuresNonNull({"extractorOutput", "trackOutput"})
    private void f() {
        C1466a.i(this.f4418b);
        G.h(this.f4417a);
    }

    private void g(InterfaceC3282q interfaceC3282q) throws IOException {
        C1466a.g(interfaceC3282q.getPosition() == 0);
        int i10 = this.f4422f;
        if (i10 != -1) {
            interfaceC3282q.m(i10);
            this.f4419c = 4;
        } else {
            if (!d.a(interfaceC3282q)) {
                throw ParserException.a("Unsupported or unrecognized wav file type.", null);
            }
            interfaceC3282q.m((int) (interfaceC3282q.j() - interfaceC3282q.getPosition()));
            this.f4419c = 1;
        }
    }

    @RequiresNonNull({"extractorOutput", "trackOutput"})
    private void h(InterfaceC3282q interfaceC3282q) throws IOException {
        K1.c cVarB = d.b(interfaceC3282q);
        int i10 = cVarB.f4446a;
        if (i10 == 17) {
            this.f4421e = new a(this.f4417a, this.f4418b, cVarB);
        } else if (i10 == 6) {
            this.f4421e = new c(this.f4417a, this.f4418b, cVarB, "audio/g711-alaw", -1);
        } else if (i10 == 7) {
            this.f4421e = new c(this.f4417a, this.f4418b, cVarB, "audio/g711-mlaw", -1);
        } else {
            int iA = T.a(i10, cVarB.f4451f);
            if (iA == 0) {
                throw ParserException.c("Unsupported WAV format type: " + cVarB.f4446a);
            }
            this.f4421e = new c(this.f4417a, this.f4418b, cVarB, "audio/raw", iA);
        }
        this.f4419c = 3;
    }

    private void l(InterfaceC3282q interfaceC3282q) throws IOException {
        this.f4420d = d.c(interfaceC3282q);
        this.f4419c = 2;
    }

    private int m(InterfaceC3282q interfaceC3282q) throws IOException {
        C1466a.g(this.f4423g != -1);
        return ((InterfaceC0055b) C1466a.e(this.f4421e)).a(interfaceC3282q, this.f4423g - interfaceC3282q.getPosition()) ? -1 : 0;
    }

    private void n(InterfaceC3282q interfaceC3282q) throws IOException {
        Pair<Long, Long> pairE = d.e(interfaceC3282q);
        this.f4422f = ((Long) pairE.first).intValue();
        long jLongValue = ((Long) pairE.second).longValue();
        long j10 = this.f4420d;
        if (j10 != -1 && jLongValue == 4294967295L) {
            jLongValue = j10;
        }
        this.f4423g = ((long) this.f4422f) + jLongValue;
        long jB = interfaceC3282q.b();
        if (jB != -1 && this.f4423g > jB) {
            m.h("WavExtractor", "Data exceeds input length: " + this.f4423g + ", " + jB);
            this.f4423g = jB;
        }
        ((InterfaceC0055b) C1466a.e(this.f4421e)).b(this.f4422f, this.f4423g);
        this.f4419c = 4;
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        this.f4419c = j10 == 0 ? 0 : 4;
        InterfaceC0055b interfaceC0055b = this.f4421e;
        if (interfaceC0055b != null) {
            interfaceC0055b.c(j11);
        }
    }

    @Override // p042d1.InterfaceC3281p
    public void c(r rVar) {
        this.f4417a = rVar;
        this.f4418b = rVar.s(0, 1);
        rVar.n();
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        f();
        int i11 = this.f4419c;
        if (i11 == 0) {
            g(interfaceC3282q);
            return 0;
        }
        if (i11 == 1) {
            l(interfaceC3282q);
            return 0;
        }
        if (i11 == 2) {
            h(interfaceC3282q);
            return 0;
        }
        if (i11 == 3) {
            n(interfaceC3282q);
            return 0;
        }
        if (i11 == 4) {
            return m(interfaceC3282q);
        }
        throw new IllegalStateException();
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        return d.a(interfaceC3282q);
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
    }
}
