package q8;

import h6.q0;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class h0 extends j7.e {

    private static final class a implements j7.e.f {
        private final h6.l0 a;
        private final h6.c0 b = new h6.c0();
        private final int c;
        private final int d;

        public a(int i, h6.l0 l0Var, int i2) {
            this.c = i;
            this.a = l0Var;
            this.d = i2;
        }

        private j7.e.C0239e b(h6.c0 c0Var, long j, long j2) {
            int iA;
            int iA2;
            int iJ = c0Var.j();
            long j3 = -1;
            long j4 = -1;
            long j5 = -9223372036854775807L;
            while (c0Var.a() >= 188 && (iA2 = (iA = m0.a(c0Var.f(), c0Var.g(), iJ)) + 188) <= iJ) {
                long jC = m0.c(c0Var, iA, this.c);
                if (jC != -9223372036854775807L) {
                    long jB = this.a.b(jC);
                    if (jB > j) {
                        return j5 == -9223372036854775807L ? j7.e.C0239e.d(jB, j2) : j7.e.C0239e.e(j2 + j4);
                    }
                    if (100000 + jB > j) {
                        return j7.e.C0239e.e(((long) iA) + j2);
                    }
                    j4 = iA;
                    j5 = jB;
                }
                c0Var.f0(iA2);
                j3 = iA2;
            }
            return j5 != -9223372036854775807L ? j7.e.C0239e.f(j5, j2 + j3) : j7.e.C0239e.d;
        }

        @Override // j7.e.f
        public j7.e.C0239e a(j7.r rVar, long j) throws IOException {
            long position = rVar.getPosition();
            int iMin = (int) Math.min(this.d, rVar.getLength() - position);
            this.b.b0(iMin);
            rVar.peekFully(this.b.f(), 0, iMin);
            return b(this.b, j, position);
        }

        @Override // j7.e.f
        public void onSeekFinished() {
            this.b.c0(q0.f);
        }
    }

    public h0(h6.l0 l0Var, long j, long j2, int i, int i2) {
        super(new j7.e.b(), new a(i, l0Var, i2), j, 0L, j + 1, 0L, j2, 188L, 940);
    }
}
