package b7;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public final class f extends n1 {
    private final long m;
    private final long n;
    private final boolean o;
    private final boolean p;
    private final boolean q;
    private final boolean r;
    private final ArrayList<e> s;
    private final e6.d0.c t;
    private c u;
    private d v;
    private long w;
    private long x;

    public static final class b {
        private final d0 a;
        private long b;
        private boolean e;
        private boolean f;
        private boolean g;
        private boolean h;
        private boolean d = true;
        private long c = Long.MIN_VALUE;

        public b(d0 d0Var) {
            this.a = (d0) com.google.common.base.s.s(d0Var);
        }

        public f h() {
            this.h = true;
            return new f(this);
        }

        public b i(boolean z) {
            com.google.common.base.s.y(!this.h);
            this.e = z;
            return this;
        }

        public b j(boolean z) {
            com.google.common.base.s.y(!this.h);
            this.g = z;
            return this;
        }

        public b k(boolean z) {
            com.google.common.base.s.y(!this.h);
            this.d = z;
            return this;
        }

        public b l(long j) {
            com.google.common.base.s.y(!this.h);
            this.c = j;
            return this;
        }

        public b m(boolean z) {
            com.google.common.base.s.y(!this.h);
            this.f = z;
            return this;
        }

        public b n(long j) {
            com.google.common.base.s.d(j >= 0);
            com.google.common.base.s.y(!this.h);
            this.b = j;
            return this;
        }
    }

    private static final class c extends w {
        private final long f;
        private final long g;
        private final long h;
        private final boolean i;

        public c(e6.d0 d0Var, long j, long j2, boolean z) throws d {
            super(d0Var);
            if (j2 != Long.MIN_VALUE && j2 < j) {
                throw new d(2, j, j2);
            }
            boolean z2 = false;
            if (d0Var.i() != 1) {
                throw new d(0);
            }
            e6.d0.c cVarN = d0Var.n(0, new e6.d0.c());
            long jMax = Math.max(0L, j);
            if (!z && !cVarN.k && jMax != 0 && !cVarN.h) {
                throw new d(1);
            }
            long jMax2 = j2 == Long.MIN_VALUE ? cVarN.m : Math.max(0L, j2);
            long j3 = cVarN.m;
            if (j3 != -9223372036854775807L) {
                jMax2 = jMax2 > j3 ? j3 : jMax2;
                if (jMax > jMax2) {
                    jMax = jMax2;
                }
            }
            this.f = jMax;
            this.g = jMax2;
            this.h = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (cVarN.i && (jMax2 == -9223372036854775807L || (j3 != -9223372036854775807L && jMax2 == j3))) {
                z2 = true;
            }
            this.i = z2;
        }

        @Override // b7.w, e6.d0
        public e6.d0.b g(int i, e6.d0.b bVar, boolean z) {
            this.e.g(0, bVar, z);
            long jO = bVar.o() - this.f;
            long j = this.h;
            return bVar.t(bVar.a, bVar.b, 0, j != -9223372036854775807L ? j - jO : -9223372036854775807L, jO);
        }

        @Override // b7.w, e6.d0
        public e6.d0.c o(int i, e6.d0.c cVar, long j) {
            this.e.o(0, cVar, 0L);
            long j2 = cVar.p;
            long j3 = this.f;
            cVar.p = j2 + j3;
            cVar.m = this.h;
            cVar.i = this.i;
            long j4 = cVar.l;
            if (j4 != -9223372036854775807L) {
                long jMax = Math.max(j4, j3);
                cVar.l = jMax;
                long j5 = this.g;
                if (j5 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j5);
                }
                cVar.l = jMax - this.f;
            }
            long jA1 = h6.q0.A1(this.f);
            long j10 = cVar.e;
            if (j10 != -9223372036854775807L) {
                cVar.e = j10 + jA1;
            }
            long j11 = cVar.f;
            if (j11 != -9223372036854775807L) {
                cVar.f = j11 + jA1;
            }
            return cVar;
        }
    }

    public static final class d extends IOException {
        public final int a;

        public d(int i) {
            this(i, -9223372036854775807L, -9223372036854775807L);
        }

        private static String a(int i, long j, long j2) {
            if (i == 0) {
                return "invalid period count";
            }
            if (i == 1) {
                return "not seekable to start";
            }
            if (i != 2) {
                return "unknown";
            }
            com.google.common.base.s.y((j == -9223372036854775807L || j2 == -9223372036854775807L) ? false : true);
            return "start exceeds end. Start time: " + j + ", End time: " + j2;
        }

        public d(int i, long j, long j2) {
            super("Illegal clipping: " + a(i, j, j2));
            this.a = i;
        }
    }

    private void S(e6.d0 d0Var) {
        long j;
        d0Var.n(0, this.t);
        long jE = this.t.e();
        long j2 = Long.MIN_VALUE;
        if (this.u == null || this.s.isEmpty() || this.p) {
            j = this.m;
            long j3 = this.n;
            if (this.q) {
                long jC = this.t.c();
                j += jC;
                j3 += jC;
            }
            this.w = jE + j;
            this.x = this.n != Long.MIN_VALUE ? jE + j3 : Long.MIN_VALUE;
            int size = this.s.size();
            for (int i = 0; i < size; i++) {
                this.s.get(i).n(this.w, this.x);
            }
            j2 = j3;
        } else {
            j = this.w - jE;
            if (this.n != Long.MIN_VALUE) {
                j2 = this.x - jE;
            }
        }
        try {
            c cVar = new c(d0Var, j, j2, this.r);
            this.u = cVar;
            A(cVar);
        } catch (d e) {
            this.v = e;
            for (int i2 = 0; i2 < this.s.size(); i2++) {
                this.s.get(i2).l(this.v);
            }
        }
    }

    @Override // b7.h, b7.a
    protected void B() {
        super.B();
        this.v = null;
        this.u = null;
    }

    @Override // b7.n1
    protected void O(e6.d0 d0Var) {
        if (this.v != null) {
            return;
        }
        S(d0Var);
    }

    @Override // b7.d0
    public void h(c0 c0Var) {
        com.google.common.base.s.y(this.s.remove(c0Var));
        this.k.h(((e) c0Var).a);
        if (!this.s.isEmpty() || this.p) {
            return;
        }
        S(((c) com.google.common.base.s.s(this.u)).e);
    }

    @Override // b7.h, b7.d0
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        d dVar = this.v;
        if (dVar != null) {
            throw dVar;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // b7.d0
    public c0 o(d0.b bVar, f7.b bVar2, long j) {
        e eVar = new e(this.k.o(bVar, bVar2, j), this.o, this.w, this.x);
        this.s.add(eVar);
        return eVar;
    }

    private f(b bVar) {
        super(bVar.a);
        this.m = bVar.b;
        this.n = bVar.c;
        this.o = bVar.d;
        this.p = bVar.e;
        this.q = bVar.f;
        this.r = bVar.g;
        this.s = new ArrayList<>();
        this.t = new e6.d0.c();
    }
}
