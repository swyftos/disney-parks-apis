package z6;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class i implements c1 {
    private final com.google.common.collect.j0<a> a;
    private long b;

    private static final class a implements c1 {
        private final c1 a;
        private final com.google.common.collect.j0<Integer> b;

        public a(c1 c1Var, List<Integer> list) {
            this.a = c1Var;
            this.b = com.google.common.collect.j0.q(list);
        }

        public com.google.common.collect.j0<Integer> a() {
            return this.b;
        }

        @Override // z6.c1
        public boolean b() {
            return this.a.b();
        }

        @Override // z6.c1
        public long e() {
            return this.a.e();
        }

        @Override // z6.c1
        public void f(long j) {
            this.a.f(j);
        }

        @Override // z6.c1
        public boolean g(androidx.media3.exoplayer.k1 k1Var) {
            return this.a.g(k1Var);
        }

        @Override // z6.c1
        public long h() {
            return this.a.h();
        }
    }

    public i(List<? extends c1> list, List<List<Integer>> list2) {
        com.google.common.collect.j0.a aVarM = com.google.common.collect.j0.m();
        com.google.common.base.p.d(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            aVarM.i(new a(list.get(i), list2.get(i)));
        }
        this.a = aVarM.m();
        this.b = -9223372036854775807L;
    }

    @Override // z6.c1
    public boolean b() {
        for (int i = 0; i < this.a.size(); i++) {
            if (((a) this.a.get(i)).b()) {
                return true;
            }
        }
        return false;
    }

    @Override // z6.c1
    public long e() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i = 0; i < this.a.size(); i++) {
            a aVar = (a) this.a.get(i);
            long jE = aVar.e();
            if ((aVar.a().contains(1) || aVar.a().contains(2) || aVar.a().contains(4)) && jE != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jE);
            }
            if (jE != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jE);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.b = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.b;
        return j != -9223372036854775807L ? j : jMin2;
    }

    @Override // z6.c1
    public void f(long j) {
        for (int i = 0; i < this.a.size(); i++) {
            ((a) this.a.get(i)).f(j);
        }
    }

    @Override // z6.c1
    public boolean g(androidx.media3.exoplayer.k1 k1Var) {
        boolean zG;
        boolean z = false;
        do {
            long jH = h();
            if (jH == Long.MIN_VALUE) {
                return z;
            }
            zG = false;
            for (int i = 0; i < this.a.size(); i++) {
                long jH2 = ((a) this.a.get(i)).h();
                boolean z2 = jH2 != Long.MIN_VALUE && jH2 <= k1Var.a;
                if (jH2 == jH || z2) {
                    zG |= ((a) this.a.get(i)).g(k1Var);
                }
            }
            z |= zG;
        } while (zG);
        return z;
    }

    @Override // z6.c1
    public long h() {
        long jMin = Long.MAX_VALUE;
        for (int i = 0; i < this.a.size(); i++) {
            long jH = ((a) this.a.get(i)).h();
            if (jH != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jH);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }
}
