package h8;

import com.google.common.base.s;
import g8.k;
import g8.l;
import g8.m;
import g8.p;
import g8.q;
import h6.q0;
import java.util.ArrayDeque;
import k6.g;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
abstract class e implements l {
    private final ArrayDeque<b> a = new ArrayDeque<>();
    private final ArrayDeque<q> b;
    private final ArrayDeque<b> c;
    private b d;
    private long e;
    private long f;
    private long g;

    private static final class b extends p implements Comparable<b> {
        private long k;

        private b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (f() != bVar.f()) {
                return f() ? 1 : -1;
            }
            long j = this.f - bVar.f;
            if (j == 0) {
                j = this.k - bVar.k;
                if (j == 0) {
                    return 0;
                }
            }
            return j > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends q {
        private g.a<c> g;

        public c(g.a<c> aVar) {
            this.g = aVar;
        }

        @Override // k6.g
        public final void l() {
            this.g.a(this);
        }
    }

    public e() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new b());
        }
        this.b = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.b.add(new c(new g.a() { // from class: h8.d
                @Override // k6.g.a
                public final void a(g gVar) {
                    this.a.l((e.c) gVar);
                }
            }));
        }
        this.c = new ArrayDeque<>();
        this.g = -9223372036854775807L;
    }

    private void k(b bVar) {
        bVar.c();
        this.a.add(bVar);
    }

    @Override // k6.d
    public final void a(long j) {
        this.g = j;
    }

    protected abstract k c();

    protected abstract void d(p pVar);

    @Override // k6.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public p dequeueInputBuffer() throws m {
        s.y(this.d == null);
        if (this.a.isEmpty()) {
            return null;
        }
        b bVarPollFirst = this.a.pollFirst();
        this.d = bVarPollFirst;
        return bVarPollFirst;
    }

    @Override // k6.d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public q dequeueOutputBuffer() throws m {
        if (this.b.isEmpty()) {
            return null;
        }
        while (!this.c.isEmpty() && ((b) q0.i(this.c.peek())).f <= this.e) {
            b bVar = (b) q0.i(this.c.poll());
            if (bVar.f()) {
                q qVar = (q) q0.i(this.b.pollFirst());
                qVar.a(4);
                k(bVar);
                return qVar;
            }
            d(bVar);
            if (i()) {
                k kVarC = c();
                q qVar2 = (q) q0.i(this.b.pollFirst());
                qVar2.o(bVar.f, kVarC, Long.MAX_VALUE);
                k(bVar);
                return qVar2;
            }
            k(bVar);
        }
        return null;
    }

    @Override // k6.d
    public void flush() {
        this.f = 0L;
        this.e = 0L;
        while (!this.c.isEmpty()) {
            k((b) q0.i(this.c.poll()));
        }
        b bVar = this.d;
        if (bVar != null) {
            k(bVar);
            this.d = null;
        }
    }

    protected final q g() {
        return this.b.pollFirst();
    }

    protected final long h() {
        return this.e;
    }

    protected abstract boolean i();

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    @Override // k6.d
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void queueInputBuffer(p pVar) throws m {
        s.d(pVar == this.d);
        b bVar = (b) pVar;
        if (bVar.f()) {
            long j = this.f;
            this.f = 1 + j;
            bVar.k = j;
            this.c.add(bVar);
        } else {
            long j2 = bVar.f;
            if (j2 != Long.MIN_VALUE) {
                long j3 = this.g;
                if (j3 == -9223372036854775807L || j2 >= j3) {
                    long j4 = this.f;
                    this.f = 1 + j4;
                    bVar.k = j4;
                    this.c.add(bVar);
                } else {
                    k(bVar);
                }
            } else {
                long j5 = this.f;
                this.f = 1 + j5;
                bVar.k = j5;
                this.c.add(bVar);
            }
        }
        this.d = null;
    }

    protected void l(q qVar) {
        qVar.c();
        this.b.add(qVar);
    }

    @Override // k6.d
    public void release() {
    }

    @Override // g8.l
    public void setPositionUs(long j) {
        this.e = j;
    }
}
