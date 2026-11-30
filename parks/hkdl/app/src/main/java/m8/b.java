package m8;

import android.util.Pair;
import com.google.common.base.p;
import e7.m0;
import e7.q;
import e7.r;
import e7.s;
import e7.u0;
import e7.v;
import e7.y0;
import java.io.IOException;
import x5.w;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b implements q {
    public static final v h = new v() { // from class: m8.a
        @Override // e7.v
        public final q[] e() {
            return b.g();
        }
    };
    private s a;
    private u0 b;
    private InterfaceC0214b e;
    private int c = 0;
    private long d = -1;
    private int f = -1;
    private long g = -1;

    private static final class a implements InterfaceC0214b {
        private static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
        private static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
        private final s a;
        private final u0 b;
        private final m8.c c;
        private final int d;
        private final byte[] e;
        private final e0 f;
        private final int g;
        private final androidx.media3.common.a h;
        private int i;
        private long j;
        private int k;
        private long l;

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        public a(s sVar, u0 u0Var, m8.c cVar) throws w {
            this.a = sVar;
            this.b = u0Var;
            this.c = cVar;
            int iMax = Math.max(1, cVar.c / 10);
            this.g = iMax;
            e0 e0Var = new e0(cVar.g);
            e0Var.I();
            int I = e0Var.I();
            this.d = I;
            int i = cVar.b;
            int i2 = (((cVar.e - (i * 4)) * 8) / (cVar.f * i)) + 1;
            if (I == i2) {
                int iK = t0.k(iMax, I);
                this.e = new byte[cVar.e * iK];
                this.f = new e0(iK * h(I, i));
                int i3 = ((cVar.c * cVar.e) * 8) / I;
                this.h = new androidx.media3.common.a.b().y0("audio/raw").S(i3).t0(i3).o0(h(iMax, i)).T(cVar.b).z0(cVar.c).s0(2).P();
                return;
            }
            throw w.a("Expected frames per block: " + i2 + "; got: " + I, (Throwable) null);
        }

        private void d(byte[] bArr, int i, e0 e0Var) {
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < this.c.b; i3++) {
                    e(bArr, i2, i3, e0Var.f());
                }
            }
            int iG = g(this.d * i);
            e0Var.f0(0);
            e0Var.e0(iG);
        }

        private void e(byte[] bArr, int i, int i2, byte[] bArr2) {
            m8.c cVar = this.c;
            int i3 = cVar.e;
            int i4 = cVar.b;
            int i5 = (i * i3) + (i2 * 4);
            int i10 = (i4 * 4) + i5;
            int i11 = (i3 / i4) - 4;
            int iO = (short) (((bArr[i5 + 1] & 255) << 8) | (bArr[i5] & 255));
            int iMin = Math.min(bArr[i5 + 2] & 255, 88);
            int i12 = n[iMin];
            int i13 = ((i * this.d * i4) + i2) * 2;
            bArr2[i13] = (byte) (iO & 255);
            bArr2[i13 + 1] = (byte) (iO >> 8);
            for (int i14 = 0; i14 < i11 * 2; i14++) {
                byte b = bArr[((i14 / 8) * i4 * 4) + i10 + ((i14 / 2) % 4)];
                int i15 = i14 % 2 == 0 ? b & 15 : (b & 255) >> 4;
                int i16 = ((((i15 & 7) * 2) + 1) * i12) >> 3;
                if ((i15 & 8) != 0) {
                    i16 = -i16;
                }
                iO = t0.o(iO + i16, -32768, 32767);
                i13 += i4 * 2;
                bArr2[i13] = (byte) (iO & 255);
                bArr2[i13 + 1] = (byte) (iO >> 8);
                int i17 = iMin + m[i15];
                int[] iArr = n;
                iMin = t0.o(i17, 0, iArr.length - 1);
                i12 = iArr[iMin];
            }
        }

        private int f(int i) {
            return i / (this.c.b * 2);
        }

        private int g(int i) {
            return h(i, this.c.b);
        }

        private static int h(int i, int i2) {
            return i * 2 * i2;
        }

        private void i(int i) {
            long jK1 = this.j + t0.k1(this.l, 1000000L, this.c.c);
            int iG = g(i);
            this.b.b(jK1, 1, iG, this.k - iG, null);
            this.l += (long) i;
            this.k -= iG;
        }

        @Override // m8.b.InterfaceC0214b
        public void a(int i, long j) {
            e eVar = new e(this.c, this.d, i, j);
            this.a.k(eVar);
            this.b.g(this.h);
            this.b.e(eVar.i());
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
        @Override // m8.b.InterfaceC0214b
        public boolean b(e7.r r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.g
                int r1 = r6.k
                int r1 = r6.f(r1)
                int r0 = r0 - r1
                int r1 = r6.d
                int r0 = z5.t0.k(r0, r1)
                m8.c r1 = r6.c
                int r1 = r1.e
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
                int r3 = r6.i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.e
                int r5 = r6.i
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.i
                int r4 = r4 + r3
                r6.i = r4
                goto L1e
            L3e:
                int r7 = r6.i
                m8.c r8 = r6.c
                int r8 = r8.e
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.e
                z5.e0 r9 = r6.f
                r6.d(r8, r7, r9)
                int r8 = r6.i
                m8.c r9 = r6.c
                int r9 = r9.e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.i = r8
                z5.e0 r7 = r6.f
                int r7 = r7.j()
                e7.u0 r8 = r6.b
                z5.e0 r9 = r6.f
                r8.a(r9, r7)
                int r8 = r6.k
                int r8 = r8 + r7
                r6.k = r8
                int r7 = r6.f(r8)
                int r8 = r6.g
                if (r7 < r8) goto L75
                r6.i(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.k
                int r7 = r6.f(r7)
                if (r7 <= 0) goto L82
                r6.i(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: m8.b.a.b(e7.r, long):boolean");
        }

        @Override // m8.b.InterfaceC0214b
        public void c(long j) {
            this.i = 0;
            this.j = j;
            this.k = 0;
            this.l = 0L;
        }
    }

    /* JADX INFO: renamed from: m8.b$b, reason: collision with other inner class name */
    private interface InterfaceC0214b {
        void a(int i, long j) throws w;

        boolean b(r rVar, long j) throws IOException;

        void c(long j);
    }

    private static final class c implements InterfaceC0214b {
        private final s a;
        private final u0 b;
        private final m8.c c;
        private final androidx.media3.common.a d;
        private final int e;
        private long f;
        private int g;
        private long h;

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        public c(s sVar, u0 u0Var, m8.c cVar, String str, int i) throws w {
            this.a = sVar;
            this.b = u0Var;
            this.c = cVar;
            int i2 = (cVar.b * cVar.f) / 8;
            if (cVar.e == i2) {
                int i3 = cVar.c;
                int i4 = i3 * i2 * 8;
                int iMax = Math.max(i2, (i3 * i2) / 10);
                this.e = iMax;
                this.d = new androidx.media3.common.a.b().W("audio/wav").y0(str).S(i4).t0(i4).o0(iMax).T(cVar.b).z0(cVar.c).s0(i).P();
                return;
            }
            throw w.a("Expected block size: " + i2 + "; got: " + cVar.e, (Throwable) null);
        }

        @Override // m8.b.InterfaceC0214b
        public void a(int i, long j) {
            e eVar = new e(this.c, 1, i, j);
            this.a.k(eVar);
            this.b.g(this.d);
            this.b.e(eVar.i());
        }

        @Override // m8.b.InterfaceC0214b
        public boolean b(r rVar, long j) throws IOException {
            int i;
            int i2;
            long j2 = j;
            while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
                int iD = this.b.d(rVar, (int) Math.min(i2 - i, j2), true);
                if (iD == -1) {
                    j2 = 0;
                } else {
                    this.g += iD;
                    j2 -= (long) iD;
                }
            }
            m8.c cVar = this.c;
            int i3 = cVar.e;
            int i4 = this.g / i3;
            if (i4 > 0) {
                long jK1 = this.f + t0.k1(this.h, 1000000L, cVar.c);
                int i5 = i4 * i3;
                int i10 = this.g - i5;
                this.b.b(jK1, 1, i5, i10, null);
                this.h += (long) i4;
                this.g = i10;
            }
            return j2 <= 0;
        }

        @Override // m8.b.InterfaceC0214b
        public void c(long j) {
            this.f = j;
            this.g = 0;
            this.h = 0L;
        }
    }

    public static /* synthetic */ q[] g() {
        return new q[]{new b()};
    }

    private void h() {
        p.s(this.b);
        t0.i(this.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void i(r rVar) throws w, IOException {
        p.y(rVar.getPosition() == 0);
        int i = this.f;
        if (i != -1) {
            rVar.o(i);
            this.c = 4;
        } else {
            if (!d.a(rVar)) {
                throw w.a("Unsupported or unrecognized wav file type.", (Throwable) null);
            }
            rVar.o((int) (rVar.l() - rVar.getPosition()));
            this.c = 1;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void j(r rVar) throws w, IOException {
        m8.c cVarB = d.b(rVar);
        int i = cVarB.a;
        if (i == 17) {
            this.e = new a(this.a, this.b, cVarB);
        } else if (i == 6) {
            this.e = new c(this.a, this.b, cVarB, "audio/g711-alaw", -1);
        } else if (i == 7) {
            this.e = new c(this.a, this.b, cVarB, "audio/g711-mlaw", -1);
        } else {
            int iA = y0.a(i, cVarB.f);
            if (iA == 0) {
                throw w.e("Unsupported WAV format type: " + cVarB.a);
            }
            this.e = new c(this.a, this.b, cVarB, "audio/raw", iA);
        }
        this.c = 3;
    }

    private void k(r rVar) throws IOException {
        this.d = d.c(rVar);
        this.c = 2;
    }

    private int l(r rVar) throws IOException {
        p.y(this.g != -1);
        return ((InterfaceC0214b) p.s(this.e)).b(rVar, this.g - rVar.getPosition()) ? -1 : 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void m(r rVar) throws w, IOException {
        Pair<Long, Long> pairE = d.e(rVar);
        this.f = ((Long) pairE.first).intValue();
        long jLongValue = ((Long) pairE.second).longValue();
        long j = this.d;
        if (j != -1 && jLongValue == 4294967295L) {
            jLongValue = j;
        }
        this.g = ((long) this.f) + jLongValue;
        long length = rVar.getLength();
        if (length != -1 && this.g > length) {
            z5.v.h("WavExtractor", "Data exceeds input length: " + this.g + ", " + length);
            this.g = length;
        }
        ((InterfaceC0214b) p.s(this.e)).a(this.f, this.g);
        this.c = 4;
    }

    @Override // e7.q
    public void a(long j, long j2) {
        this.c = j == 0 ? 0 : 4;
        InterfaceC0214b interfaceC0214b = this.e;
        if (interfaceC0214b != null) {
            interfaceC0214b.c(j2);
        }
    }

    @Override // e7.q
    public void b(s sVar) {
        this.a = sVar;
        this.b = sVar.d(0, 1);
        sVar.p();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // e7.q
    public int c(r rVar, m0 m0Var) throws w, IOException {
        h();
        int i = this.c;
        if (i == 0) {
            i(rVar);
            return 0;
        }
        if (i == 1) {
            k(rVar);
            return 0;
        }
        if (i == 2) {
            j(rVar);
            return 0;
        }
        if (i == 3) {
            m(rVar);
            return 0;
        }
        if (i == 4) {
            return l(rVar);
        }
        throw new IllegalStateException();
    }

    @Override // e7.q
    public boolean f(r rVar) throws IOException {
        return d.a(rVar);
    }

    @Override // e7.q
    public void release() {
    }
}
