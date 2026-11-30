package q8;

import h6.q0;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class a0 {
    private boolean c;
    private boolean d;
    private boolean e;
    private final h6.l0 a = new h6.l0(0);
    private long f = -9223372036854775807L;
    private long g = -9223372036854775807L;
    private long h = -9223372036854775807L;
    private final h6.c0 b = new h6.c0();

    a0() {
    }

    private static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private int b(j7.r rVar) {
        this.b.c0(q0.f);
        this.c = true;
        rVar.resetPeekPosition();
        return 0;
    }

    private int f(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    private int h(j7.r rVar, j7.m0 m0Var) throws IOException {
        int iMin = (int) Math.min(20000L, rVar.getLength());
        long j = 0;
        if (rVar.getPosition() != j) {
            m0Var.a = j;
            return 1;
        }
        this.b.b0(iMin);
        rVar.resetPeekPosition();
        rVar.peekFully(this.b.f(), 0, iMin);
        this.f = i(this.b);
        this.d = true;
        return 0;
    }

    private long i(h6.c0 c0Var) {
        int iJ = c0Var.j();
        for (int iG = c0Var.g(); iG < iJ - 3; iG++) {
            if (f(c0Var.f(), iG) == 442) {
                c0Var.f0(iG + 4);
                long jL = l(c0Var);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int j(j7.r rVar, j7.m0 m0Var) throws IOException {
        long length = rVar.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j = length - ((long) iMin);
        if (rVar.getPosition() != j) {
            m0Var.a = j;
            return 1;
        }
        this.b.b0(iMin);
        rVar.resetPeekPosition();
        rVar.peekFully(this.b.f(), 0, iMin);
        this.g = k(this.b);
        this.e = true;
        return 0;
    }

    private long k(h6.c0 c0Var) {
        int iG = c0Var.g();
        for (int iJ = c0Var.j() - 4; iJ >= iG; iJ--) {
            if (f(c0Var.f(), iJ) == 442) {
                c0Var.f0(iJ + 4);
                long jL = l(c0Var);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    public static long l(h6.c0 c0Var) {
        int iG = c0Var.g();
        if (c0Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        c0Var.u(bArr, 0, 9);
        c0Var.f0(iG);
        if (a(bArr)) {
            return m(bArr);
        }
        return -9223372036854775807L;
    }

    private static long m(byte[] bArr) {
        byte b = bArr[0];
        long j = (((((long) b) & 56) >> 3) << 30) | ((((long) b) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b2 = bArr[2];
        return j | (((((long) b2) & 248) >> 3) << 15) | ((((long) b2) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public long c() {
        return this.h;
    }

    public h6.l0 d() {
        return this.a;
    }

    public boolean e() {
        return this.c;
    }

    public int g(j7.r rVar, j7.m0 m0Var) throws IOException {
        if (!this.e) {
            return j(rVar, m0Var);
        }
        if (this.g == -9223372036854775807L) {
            return b(rVar);
        }
        if (!this.d) {
            return h(rVar, m0Var);
        }
        long j = this.f;
        if (j == -9223372036854775807L) {
            return b(rVar);
        }
        this.h = this.a.c(this.g) - this.a.b(j);
        return b(rVar);
    }
}
