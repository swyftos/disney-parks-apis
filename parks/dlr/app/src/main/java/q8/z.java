package q8;

import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import h6.q0;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class z extends j7.e {

    private static final class b implements j7.e.f {
        private final h6.l0 a;
        private final h6.c0 b;

        private j7.e.C0239e b(h6.c0 c0Var, long j, long j2) {
            int iG = -1;
            int iG2 = -1;
            long j3 = -9223372036854775807L;
            while (c0Var.a() >= 4) {
                if (z.k(c0Var.f(), c0Var.g()) != 442) {
                    c0Var.g0(1);
                } else {
                    c0Var.g0(4);
                    long jL = a0.l(c0Var);
                    if (jL != -9223372036854775807L) {
                        long jB = this.a.b(jL);
                        if (jB > j) {
                            return j3 == -9223372036854775807L ? j7.e.C0239e.d(jB, j2) : j7.e.C0239e.e(j2 + ((long) iG2));
                        }
                        if (100000 + jB > j) {
                            return j7.e.C0239e.e(j2 + ((long) c0Var.g()));
                        }
                        iG2 = c0Var.g();
                        j3 = jB;
                    }
                    c(c0Var);
                    iG = c0Var.g();
                }
            }
            return j3 != -9223372036854775807L ? j7.e.C0239e.f(j3, j2 + ((long) iG)) : j7.e.C0239e.d;
        }

        private static void c(h6.c0 c0Var) {
            int iK;
            int iJ = c0Var.j();
            if (c0Var.a() < 10) {
                c0Var.f0(iJ);
                return;
            }
            c0Var.g0(9);
            int iQ = c0Var.Q() & 7;
            if (c0Var.a() < iQ) {
                c0Var.f0(iJ);
                return;
            }
            c0Var.g0(iQ);
            if (c0Var.a() < 4) {
                c0Var.f0(iJ);
                return;
            }
            if (z.k(c0Var.f(), c0Var.g()) == 443) {
                c0Var.g0(4);
                int iY = c0Var.Y();
                if (c0Var.a() < iY) {
                    c0Var.f0(iJ);
                    return;
                }
                c0Var.g0(iY);
            }
            while (c0Var.a() >= 4 && (iK = z.k(c0Var.f(), c0Var.g())) != 442 && iK != 441 && (iK >>> 8) == 1) {
                c0Var.g0(4);
                if (c0Var.a() < 2) {
                    c0Var.f0(iJ);
                    return;
                }
                c0Var.f0(Math.min(c0Var.j(), c0Var.g() + c0Var.Y()));
            }
        }

        @Override // j7.e.f
        public j7.e.C0239e a(j7.r rVar, long j) throws IOException {
            long position = rVar.getPosition();
            int iMin = (int) Math.min(20000L, rVar.getLength() - position);
            this.b.b0(iMin);
            rVar.peekFully(this.b.f(), 0, iMin);
            return b(this.b, j, position);
        }

        @Override // j7.e.f
        public void onSeekFinished() {
            this.b.c0(q0.f);
        }

        private b(h6.l0 l0Var) {
            this.a = l0Var;
            this.b = new h6.c0();
        }
    }

    public z(h6.l0 l0Var, long j, long j2) {
        super(new j7.e.b(), new b(l0Var), j, 0L, j + 1, 0L, j2, 188L, ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
