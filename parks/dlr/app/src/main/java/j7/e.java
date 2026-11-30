package j7;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class e {
    protected final a a;
    protected final f b;
    protected c c;
    private final int d;

    public static class a implements n0 {
        private final d a;
        private final long b;
        private final long c;
        private final long d;
        private final long e;
        private final long f;
        private final long g;

        public a(d dVar, long j, long j2, long j3, long j4, long j5, long j10) {
            this.a = dVar;
            this.b = j;
            this.c = j2;
            this.d = j3;
            this.e = j4;
            this.f = j5;
            this.g = j10;
        }

        @Override // j7.n0
        public long getDurationUs() {
            return this.b;
        }

        @Override // j7.n0
        public n0.a getSeekPoints(long j) {
            return new n0.a(new o0(j, c.h(this.a.timeUsToTargetTime(j), this.c, this.d, this.e, this.f, this.g)));
        }

        public long i(long j) {
            return this.a.timeUsToTargetTime(j);
        }

        @Override // j7.n0
        public boolean isSeekable() {
            return true;
        }
    }

    public static final class b implements d {
        @Override // j7.e.d
        public long timeUsToTargetTime(long j) {
            return j;
        }
    }

    protected static class c {
        private final long a;
        private final long b;
        private final long c;
        private long d;
        private long e;
        private long f;
        private long g;
        private long h;

        protected c(long j, long j2, long j3, long j4, long j5, long j10, long j11) {
            this.a = j;
            this.b = j2;
            this.d = j3;
            this.e = j4;
            this.f = j5;
            this.g = j10;
            this.c = j11;
            this.h = h(j2, j3, j4, j5, j10, j11);
        }

        protected static long h(long j, long j2, long j3, long j4, long j5, long j10) {
            if (j4 + 1 >= j5 || j2 + 1 >= j3) {
                return j4;
            }
            long j11 = (long) ((j - j2) * ((j5 - j4) / (j3 - j2)));
            return h6.q0.p(((j11 + j4) - j10) - (j11 / 20), j4, j5 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long i() {
            return this.g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long j() {
            return this.f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long k() {
            return this.h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long l() {
            return this.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long m() {
            return this.b;
        }

        private void n() {
            this.h = h(this.b, this.d, this.e, this.f, this.g, this.c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(long j, long j2) {
            this.e = j;
            this.g = j2;
            n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(long j, long j2) {
            this.d = j;
            this.f = j2;
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public interface d {
        long timeUsToTargetTime(long j);
    }

    /* JADX INFO: renamed from: j7.e$e, reason: collision with other inner class name */
    public static final class C0239e {
        public static final C0239e d = new C0239e(-3, -9223372036854775807L, -1);
        private final int a;
        private final long b;
        private final long c;

        private C0239e(int i, long j, long j2) {
            this.a = i;
            this.b = j;
            this.c = j2;
        }

        public static C0239e d(long j, long j2) {
            return new C0239e(-1, j, j2);
        }

        public static C0239e e(long j) {
            return new C0239e(0, -9223372036854775807L, j);
        }

        public static C0239e f(long j, long j2) {
            return new C0239e(-2, j, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public interface f {
        C0239e a(r rVar, long j) throws IOException;

        default void onSeekFinished() {
        }
    }

    protected e(d dVar, f fVar, long j, long j2, long j3, long j4, long j5, long j10, int i) {
        this.b = fVar;
        this.d = i;
        this.a = new a(dVar, j, j2, j3, j4, j5, j10);
    }

    protected c a(long j) {
        return new c(j, this.a.i(j), this.a.c, this.a.d, this.a.e, this.a.f, this.a.g);
    }

    public final n0 b() {
        return this.a;
    }

    public int c(r rVar, m0 m0Var) throws IOException {
        while (true) {
            c cVar = (c) com.google.common.base.s.s(this.c);
            long j = cVar.j();
            long jI = cVar.i();
            long jK = cVar.k();
            if (jI - j <= this.d) {
                e(false, j);
                return g(rVar, j, m0Var);
            }
            if (!i(rVar, jK)) {
                return g(rVar, jK, m0Var);
            }
            rVar.resetPeekPosition();
            C0239e c0239eA = this.b.a(rVar, cVar.m());
            int i = c0239eA.a;
            if (i == -3) {
                e(false, jK);
                return g(rVar, jK, m0Var);
            }
            if (i == -2) {
                cVar.p(c0239eA.b, c0239eA.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    i(rVar, c0239eA.c);
                    e(true, c0239eA.c);
                    return g(rVar, c0239eA.c, m0Var);
                }
                cVar.o(c0239eA.b, c0239eA.c);
            }
        }
    }

    public final boolean d() {
        return this.c != null;
    }

    protected final void e(boolean z, long j) {
        this.c = null;
        this.b.onSeekFinished();
        f(z, j);
    }

    protected void f(boolean z, long j) {
    }

    protected final int g(r rVar, long j, m0 m0Var) {
        if (j == rVar.getPosition()) {
            return 0;
        }
        m0Var.a = j;
        return 1;
    }

    public final void h(long j) {
        c cVar = this.c;
        if (cVar == null || cVar.l() != j) {
            this.c = a(j);
        }
    }

    protected final boolean i(r rVar, long j) throws IOException {
        long position = j - rVar.getPosition();
        if (position < 0 || position > 262144) {
            return false;
        }
        rVar.skipFully((int) position);
        return true;
    }
}
