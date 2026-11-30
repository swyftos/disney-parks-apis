package l8;

import java.io.IOException;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class z extends e7.e {

    private static final class b implements e7.e.f {
        private final z5.o0 a;
        private final z5.e0 b;

        private e7.e.C0159e c(z5.e0 e0Var, long j, long j2) {
            int iG = -1;
            int iG2 = -1;
            long j3 = -9223372036854775807L;
            while (e0Var.a() >= 4) {
                if (z.k(e0Var.f(), e0Var.g()) != 442) {
                    e0Var.g0(1);
                } else {
                    e0Var.g0(4);
                    long jL = a0.l(e0Var);
                    if (jL != -9223372036854775807L) {
                        long jB = this.a.b(jL);
                        if (jB > j) {
                            return j3 == -9223372036854775807L ? e7.e.C0159e.d(jB, j2) : e7.e.C0159e.e(j2 + ((long) iG2));
                        }
                        if (100000 + jB > j) {
                            return e7.e.C0159e.e(j2 + ((long) e0Var.g()));
                        }
                        iG2 = e0Var.g();
                        j3 = jB;
                    }
                    d(e0Var);
                    iG = e0Var.g();
                }
            }
            return j3 != -9223372036854775807L ? e7.e.C0159e.f(j3, j2 + ((long) iG)) : e7.e.C0159e.d;
        }

        private static void d(z5.e0 e0Var) {
            int iK;
            int iJ = e0Var.j();
            if (e0Var.a() < 10) {
                e0Var.f0(iJ);
                return;
            }
            e0Var.g0(9);
            int iQ = e0Var.Q() & 7;
            if (e0Var.a() < iQ) {
                e0Var.f0(iJ);
                return;
            }
            e0Var.g0(iQ);
            if (e0Var.a() < 4) {
                e0Var.f0(iJ);
                return;
            }
            if (z.k(e0Var.f(), e0Var.g()) == 443) {
                e0Var.g0(4);
                int iY = e0Var.Y();
                if (e0Var.a() < iY) {
                    e0Var.f0(iJ);
                    return;
                }
                e0Var.g0(iY);
            }
            while (e0Var.a() >= 4 && (iK = z.k(e0Var.f(), e0Var.g())) != 442 && iK != 441 && (iK >>> 8) == 1) {
                e0Var.g0(4);
                if (e0Var.a() < 2) {
                    e0Var.f0(iJ);
                    return;
                }
                e0Var.f0(Math.min(e0Var.j(), e0Var.g() + e0Var.Y()));
            }
        }

        @Override // e7.e.f
        public e7.e.C0159e a(e7.r rVar, long j) throws IOException {
            long position = rVar.getPosition();
            int iMin = (int) Math.min(20000L, rVar.getLength() - position);
            this.b.b0(iMin);
            rVar.f(this.b.f(), 0, iMin);
            return c(this.b, j, position);
        }

        @Override // e7.e.f
        public void b() {
            this.b.c0(t0.f);
        }

        private b(z5.o0 o0Var) {
            this.a = o0Var;
            this.b = new z5.e0();
        }
    }

    public z(z5.o0 o0Var, long j, long j2) {
        super(new e7.e.b(), new b(o0Var), j, 0L, j + 1, 0L, j2, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
