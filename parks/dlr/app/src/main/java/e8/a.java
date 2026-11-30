package e8;

import com.google.common.base.s;
import h6.q0;
import j7.n0;
import j7.o0;
import j7.r;
import j7.t;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes13.dex */
final class a implements g {
    private final f a;
    private final long b;
    private final long c;
    private final i d;
    private int e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;

    private final class b implements n0 {
        private b() {
        }

        @Override // j7.n0
        public long getDurationUs() {
            return a.this.d.b(a.this.f);
        }

        @Override // j7.n0
        public n0.a getSeekPoints(long j) {
            return new n0.a(new o0(j, q0.p((a.this.b + BigInteger.valueOf(a.this.d.c(j)).multiply(BigInteger.valueOf(a.this.c - a.this.b)).divide(BigInteger.valueOf(a.this.f)).longValue()) - 30000, a.this.b, a.this.c - 1)));
        }

        @Override // j7.n0
        public boolean isSeekable() {
            return true;
        }
    }

    public a(i iVar, long j, long j2, long j3, long j4, boolean z) {
        s.d(j >= 0 && j2 > j);
        this.d = iVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = 4;
        } else {
            this.e = 0;
        }
        this.a = new f();
    }

    private long g(r rVar) throws IOException {
        if (this.i == this.j) {
            return -1L;
        }
        long position = rVar.getPosition();
        if (!this.a.d(rVar, this.j)) {
            long j = this.i;
            if (j != position) {
                return j;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.a.a(rVar, false);
        rVar.resetPeekPosition();
        long j2 = this.h;
        f fVar = this.a;
        long j3 = fVar.c;
        long j4 = j2 - j3;
        int i = fVar.h + fVar.i;
        if (0 <= j4 && j4 < 72000) {
            return -1L;
        }
        if (j4 < 0) {
            this.j = position;
            this.l = j3;
        } else {
            this.i = rVar.getPosition() + ((long) i);
            this.k = this.a.c;
        }
        long j5 = this.j;
        long j10 = this.i;
        if (j5 - j10 < 100000) {
            this.j = j10;
            return j10;
        }
        long position2 = rVar.getPosition() - (((long) i) * (j4 <= 0 ? 2L : 1L));
        long j11 = this.j;
        long j12 = this.i;
        return q0.p(position2 + ((j4 * (j11 - j12)) / (this.l - this.k)), j12, j11 - 1);
    }

    private void i(r rVar) throws IOException {
        while (true) {
            this.a.c(rVar);
            this.a.a(rVar, false);
            f fVar = this.a;
            if (fVar.c > this.h) {
                rVar.resetPeekPosition();
                return;
            } else {
                rVar.skipFully(fVar.h + fVar.i);
                this.i = rVar.getPosition();
                this.k = this.a.c;
            }
        }
    }

    @Override // e8.g
    public long a(r rVar) throws IOException {
        int i = this.e;
        if (i == 0) {
            long position = rVar.getPosition();
            this.g = position;
            this.e = 1;
            long j = this.c - 65307;
            if (j > position) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long jG = g(rVar);
                if (jG != -1) {
                    return jG;
                }
                this.e = 3;
            } else if (i != 3) {
                if (i == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            i(rVar);
            this.e = 4;
            return -(this.k + 2);
        }
        this.f = h(rVar);
        this.e = 4;
        return this.g;
    }

    @Override // e8.g
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b createSeekMap() {
        if (this.f != 0) {
            return new b();
        }
        return null;
    }

    long h(r rVar) throws IOException {
        this.a.b();
        if (!this.a.c(rVar)) {
            throw new EOFException();
        }
        this.a.a(rVar, false);
        f fVar = this.a;
        rVar.skipFully(fVar.h + fVar.i);
        long j = this.a.c;
        while (true) {
            f fVar2 = this.a;
            if ((fVar2.b & 4) == 4 || !fVar2.c(rVar) || rVar.getPosition() >= this.c || !this.a.a(rVar, true)) {
                break;
            }
            f fVar3 = this.a;
            if (!t.f(rVar, fVar3.h + fVar3.i)) {
                break;
            }
            j = this.a.c;
        }
        return j;
    }

    @Override // e8.g
    public void startSeek(long j) {
        this.h = q0.p(j, 0L, this.f - 1);
        this.e = 2;
        this.i = this.b;
        this.j = this.c;
        this.k = 0L;
        this.l = this.f;
    }
}
