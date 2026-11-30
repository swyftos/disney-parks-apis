package l8;

import java.io.IOException;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class h0 extends e7.e {

    private static final class a implements e7.e.f {
        private final z5.o0 a;
        private final z5.e0 b = new z5.e0();
        private final int c;
        private final int d;

        public a(int i, z5.o0 o0Var, int i2) {
            this.c = i;
            this.a = o0Var;
            this.d = i2;
        }

        private e7.e.C0159e c(z5.e0 e0Var, long j, long j2) {
            int iA;
            int iA2;
            int iJ = e0Var.j();
            long j3 = -1;
            long j4 = -1;
            long j5 = -9223372036854775807L;
            while (e0Var.a() >= 188 && (iA2 = (iA = m0.a(e0Var.f(), e0Var.g(), iJ)) + 188) <= iJ) {
                long jC = m0.c(e0Var, iA, this.c);
                if (jC != -9223372036854775807L) {
                    long jB = this.a.b(jC);
                    if (jB > j) {
                        return j5 == -9223372036854775807L ? e7.e.C0159e.d(jB, j2) : e7.e.C0159e.e(j2 + j4);
                    }
                    if (100000 + jB > j) {
                        return e7.e.C0159e.e(((long) iA) + j2);
                    }
                    j4 = iA;
                    j5 = jB;
                }
                e0Var.f0(iA2);
                j3 = iA2;
            }
            return j5 != -9223372036854775807L ? e7.e.C0159e.f(j5, j2 + j3) : e7.e.C0159e.d;
        }

        @Override // e7.e.f
        public e7.e.C0159e a(e7.r rVar, long j) throws IOException {
            long position = rVar.getPosition();
            int iMin = (int) Math.min(this.d, rVar.getLength() - position);
            this.b.b0(iMin);
            rVar.f(this.b.f(), 0, iMin);
            return c(this.b, j, position);
        }

        @Override // e7.e.f
        public void b() {
            this.b.c0(t0.f);
        }
    }

    public h0(z5.o0 o0Var, long j, long j2, int i, int i2) {
        super(new e7.e.b(), new a(i, o0Var, i2), j, 0L, j + 1, 0L, j2, 188L, 940);
    }
}
