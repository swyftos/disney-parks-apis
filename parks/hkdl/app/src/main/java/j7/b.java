package j7;

import e7.e;
import e7.r;
import e7.w;
import e7.z;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class b extends e {

    /* JADX INFO: renamed from: j7.b$b, reason: collision with other inner class name */
    private static final class C0188b implements e.f {
        private final z a;
        private final int b;
        private final w.a c;

        private long c(r rVar) throws IOException {
            while (rVar.l() < rVar.getLength() - 6 && !w.i(rVar, this.a, this.b, this.c)) {
                rVar.n(1);
            }
            if (rVar.l() < rVar.getLength() - 6) {
                return this.c.a;
            }
            rVar.n((int) (rVar.getLength() - rVar.l()));
            return this.a.j;
        }

        @Override // e7.e.f
        public e.C0159e a(r rVar, long j) throws IOException {
            long position = rVar.getPosition();
            long jC = c(rVar);
            long jL = rVar.l();
            rVar.n(Math.max(6, this.a.c));
            long jC2 = c(rVar);
            long jL2 = rVar.l();
            if (jC > j || jC2 <= j) {
                return jC2 <= j ? e.C0159e.f(jC2, jL2) : e.C0159e.d(jC, position);
            }
            return e.C0159e.e(jL);
        }

        private C0188b(z zVar, int i) {
            this.a = zVar;
            this.b = i;
            this.c = new w.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(final z zVar, int i, long j, long j2) {
        super(new e.d() { // from class: j7.a
            @Override // e7.e.d
            public final long a(long j3) {
                return zVar.i(j3);
            }
        }, new C0188b(zVar, i), zVar.f(), 0L, zVar.j, j, j2, zVar.d(), Math.max(6, zVar.c));
        Objects.requireNonNull(zVar);
    }
}
