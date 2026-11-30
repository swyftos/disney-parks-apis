package c8;

import b8.k;
import b8.l;
import b8.p;
import b8.q;
import e6.g;
import java.util.ArrayDeque;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (l() != bVar.l()) {
                return l() ? 1 : -1;
            }
            long j = ((e6.f) this).f - ((e6.f) bVar).f;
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

        public final void r() {
            this.g.a(this);
        }
    }

    public e() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new b());
        }
        this.b = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.b.add(new c(new g.a() { // from class: c8.d
                public final void a(g gVar) {
                    this.a.p((e.c) gVar);
                }
            }));
        }
        this.c = new ArrayDeque<>();
        this.g = -9223372036854775807L;
    }

    private void o(b bVar) {
        bVar.g();
        this.a.add(bVar);
    }

    public final void c(long j) {
        this.g = j;
    }

    @Override // b8.l
    public void f(long j) {
        this.e = j;
    }

    public void flush() {
        this.f = 0L;
        this.e = 0L;
        while (!this.c.isEmpty()) {
            o((b) t0.i(this.c.poll()));
        }
        b bVar = this.d;
        if (bVar != null) {
            o(bVar);
            this.d = null;
        }
    }

    protected abstract k g();

    protected abstract void h(p pVar);

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [b8.m] */
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public p d() {
        com.google.common.base.p.y(this.d == null);
        if (this.a.isEmpty()) {
            return null;
        }
        b bVarPollFirst = this.a.pollFirst();
        this.d = bVarPollFirst;
        return bVarPollFirst;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [b8.m] */
    @Override // 
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public q a() {
        if (this.b.isEmpty()) {
            return null;
        }
        while (!this.c.isEmpty() && ((e6.f) ((b) t0.i(this.c.peek()))).f <= this.e) {
            b bVar = (b) t0.i(this.c.poll());
            if (bVar.l()) {
                q qVar = (q) t0.i(this.b.pollFirst());
                qVar.f(4);
                o(bVar);
                return qVar;
            }
            h(bVar);
            if (m()) {
                k kVarG = g();
                q qVar2 = (q) t0.i(this.b.pollFirst());
                qVar2.s(((e6.f) bVar).f, kVarG, Long.MAX_VALUE);
                o(bVar);
                return qVar2;
            }
            o(bVar);
        }
        return null;
    }

    protected final q k() {
        return this.b.pollFirst();
    }

    protected final long l() {
        return this.e;
    }

    protected abstract boolean m();

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [b8.m] */
    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void b(p pVar) {
        com.google.common.base.p.d(pVar == this.d);
        b bVar = (b) pVar;
        if (bVar.l()) {
            long j = this.f;
            this.f = 1 + j;
            bVar.k = j;
            this.c.add(bVar);
        } else {
            long j2 = ((e6.f) bVar).f;
            if (j2 != Long.MIN_VALUE) {
                long j3 = this.g;
                if (j3 == -9223372036854775807L || j2 >= j3) {
                    long j4 = this.f;
                    this.f = 1 + j4;
                    bVar.k = j4;
                    this.c.add(bVar);
                } else {
                    o(bVar);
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

    protected void p(q qVar) {
        qVar.g();
        this.b.add(qVar);
    }

    public void release() {
    }
}
