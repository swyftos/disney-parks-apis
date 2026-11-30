package j6;

import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class k {
    final i a;
    final long b;
    final long c;

    public static abstract class a extends k {
        final long d;
        final long e;
        final List<d> f;
        private final long g;
        private final long h;
        final long i;

        public a(i iVar, long j, long j2, long j3, long j4, List<d> list, long j5, long j10, long j11) {
            super(iVar, j, j2);
            this.d = j3;
            this.e = j4;
            this.f = list;
            this.i = j5;
            this.g = j10;
            this.h = j11;
        }

        public long c(long j, long j2) {
            long jG = g(j);
            return jG != -1 ? jG : (int) (i((j2 - this.h) + this.i, j) - d(j, j2));
        }

        public long d(long j, long j2) {
            if (g(j) == -1) {
                long j3 = this.g;
                if (j3 != -9223372036854775807L) {
                    return Math.max(e(), i((j2 - this.h) - j3, j));
                }
            }
            return e();
        }

        public long e() {
            return this.d;
        }

        public long f(long j, long j2) {
            if (this.f != null) {
                return -9223372036854775807L;
            }
            long jD = d(j, j2) + c(j, j2);
            return (j(jD) + h(jD, j)) - this.i;
        }

        public abstract long g(long j);

        public final long h(long j, long j2) {
            List<d> list = this.f;
            if (list != null) {
                return (list.get((int) (j - this.d)).b * 1000000) / this.b;
            }
            long jG = g(j2);
            return (jG == -1 || j != (e() + jG) - 1) ? (this.e * 1000000) / this.b : j2 - j(j);
        }

        public long i(long j, long j2) {
            long jE = e();
            long jG = g(j2);
            if (jG != 0) {
                if (this.f != null) {
                    long j3 = (jG + jE) - 1;
                    long j4 = jE;
                    while (j4 <= j3) {
                        long j5 = ((j3 - j4) / 2) + j4;
                        long j10 = j(j5);
                        if (j10 < j) {
                            j4 = j5 + 1;
                        } else {
                            if (j10 <= j) {
                                return j5;
                            }
                            j3 = j5 - 1;
                        }
                    }
                    return j4 == jE ? j4 : j3;
                }
                long j11 = this.d + (j / ((this.e * 1000000) / this.b));
                if (j11 >= jE) {
                    return jG == -1 ? j11 : Math.min(j11, (jE + jG) - 1);
                }
            }
            return jE;
        }

        public final long j(long j) {
            List<d> list = this.f;
            return t0.k1(list != null ? list.get((int) (j - this.d)).a - this.c : (j - this.d) * this.e, 1000000L, this.b);
        }

        public abstract i k(j jVar, long j);

        public boolean l() {
            return this.f != null;
        }
    }

    public static final class b extends a {
        final List<i> j;

        public b(i iVar, long j, long j2, long j3, long j4, List<d> list, long j5, List<i> list2, long j10, long j11) {
            super(iVar, j, j2, j3, j4, list, j5, j10, j11);
            this.j = list2;
        }

        @Override // j6.k.a
        public long g(long j) {
            return this.j.size();
        }

        @Override // j6.k.a
        public i k(j jVar, long j) {
            return this.j.get((int) (j - this.d));
        }

        @Override // j6.k.a
        public boolean l() {
            return true;
        }
    }

    public static final class c extends a {
        final n j;
        final n k;
        final long l;

        public c(i iVar, long j, long j2, long j3, long j4, long j5, List<d> list, long j10, n nVar, n nVar2, long j11, long j12) {
            super(iVar, j, j2, j3, j5, list, j10, j11, j12);
            this.j = nVar;
            this.k = nVar2;
            this.l = j4;
        }

        @Override // j6.k
        public i a(j jVar) {
            n nVar = this.j;
            if (nVar == null) {
                return super.a(jVar);
            }
            androidx.media3.common.a aVar = jVar.b;
            return new i(nVar.a(aVar.a, 0L, aVar.j, 0L), 0L, -1L);
        }

        @Override // j6.k.a
        public long g(long j) {
            List<d> list = this.f;
            if (list != null) {
                return list.size();
            }
            long j2 = this.l;
            if (j2 != -1) {
                return (j2 - this.d) + 1;
            }
            if (j != -9223372036854775807L) {
                return lb0.a.a(BigInteger.valueOf(j).multiply(BigInteger.valueOf(this.b)), BigInteger.valueOf(this.e).multiply(BigInteger.valueOf(1000000L)), RoundingMode.CEILING).longValue();
            }
            return -1L;
        }

        @Override // j6.k.a
        public i k(j jVar, long j) {
            List<d> list = this.f;
            long j2 = list != null ? list.get((int) (j - this.d)).a : (j - this.d) * this.e;
            n nVar = this.k;
            androidx.media3.common.a aVar = jVar.b;
            return new i(nVar.a(aVar.a, j, aVar.j, j2), 0L, -1L);
        }
    }

    public static final class d {
        final long a;
        final long b;

        public d(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.a == dVar.a && this.b == dVar.b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((int) this.a) * 31) + ((int) this.b);
        }
    }

    public k(i iVar, long j, long j2) {
        this.a = iVar;
        this.b = j;
        this.c = j2;
    }

    public i a(j jVar) {
        return this.a;
    }

    public long b() {
        return t0.k1(this.c, 1000000L, this.b);
    }

    public static class e extends k {
        final long d;
        final long e;

        public e(i iVar, long j, long j2, long j3, long j4) {
            super(iVar, j, j2);
            this.d = j3;
            this.e = j4;
        }

        public i c() {
            long j = this.e;
            if (j <= 0) {
                return null;
            }
            return new i(null, this.d, j);
        }

        public e() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }
}
