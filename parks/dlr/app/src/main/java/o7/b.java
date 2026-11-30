package o7;

import j7.e;
import j7.r;
import j7.w;
import j7.z;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class b extends e {

    /* JADX INFO: renamed from: o7.b$b, reason: collision with other inner class name */
    private static final class C0273b implements e.f {
        private final z a;
        private final int b;
        private final w.a c;

        private long b(r rVar) throws IOException {
            while (rVar.getPeekPosition() < rVar.getLength() - 6 && !w.i(rVar, this.a, this.b, this.c)) {
                rVar.advancePeekPosition(1);
            }
            if (rVar.getPeekPosition() < rVar.getLength() - 6) {
                return this.c.a;
            }
            rVar.advancePeekPosition((int) (rVar.getLength() - rVar.getPeekPosition()));
            return this.a.j;
        }

        @Override // j7.e.f
        public e.C0239e a(r rVar, long j) throws IOException {
            long position = rVar.getPosition();
            long jB = b(rVar);
            long peekPosition = rVar.getPeekPosition();
            rVar.advancePeekPosition(Math.max(6, this.a.c));
            long jB2 = b(rVar);
            long peekPosition2 = rVar.getPeekPosition();
            if (jB > j || jB2 <= j) {
                return jB2 <= j ? e.C0239e.f(jB2, peekPosition2) : e.C0239e.d(jB, position);
            }
            return e.C0239e.e(peekPosition);
        }

        private C0273b(z zVar, int i) {
            this.a = zVar;
            this.b = i;
            this.c = new w.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(final z zVar, int i, long j, long j2) {
        super(new e.d() { // from class: o7.a
            @Override // j7.e.d
            public final long timeUsToTargetTime(long j3) {
                return zVar.i(j3);
            }
        }, new C0273b(zVar, i), zVar.f(), 0L, zVar.j, j, j2, zVar.d(), Math.max(6, zVar.c));
        Objects.requireNonNull(zVar);
    }
}
