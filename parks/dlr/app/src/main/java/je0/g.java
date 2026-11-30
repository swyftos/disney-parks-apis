package je0;

import a0.d1;
import java.io.Closeable;
import java.io.IOException;
import java.net.URI;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class g implements Closeable {
    private final le0.c a;
    private final c.a c;
    final int d;
    final e e;
    final p f;
    final long g;
    final boolean h;
    final Set<String> i;
    private f j;
    e k;
    p l;
    private long m;
    private long n;
    private final AtomicReference<m> q;
    private volatile boolean r;
    private volatile boolean s;
    volatile long t;
    private volatile String u;
    private volatile URI v;
    private volatile long w;
    private final Object b = new Object();
    private final AtomicReference<Closeable> o = new AtomicReference<>();
    private final AtomicReference<Thread> p = new AtomicReference<>();

    public static final class a {
        private final c a;
        private e b;
        private p c;
        private String f;
        private boolean i;
        private long d = 1000;
        private long e = 60000;
        private int g = com.google.protobuf.p.c.EDITION_2023_VALUE;
        private le0.c h = null;
        private Set<String> j = null;

        public a(c cVar) {
            if (cVar == null) {
                throw new IllegalArgumentException("connectStrategy must not be null");
            }
            this.a = cVar;
        }

        public g k() {
            return new g(this);
        }

        public a l(long j, TimeUnit timeUnit) {
            this.d = i.a(j, timeUnit);
            return this;
        }

        public a m(p pVar) {
            this.c = pVar;
            return this;
        }
    }

    g(a aVar) {
        le0.c cVarM = aVar.h == null ? le0.c.m() : aVar.h;
        this.a = cVarM;
        c.a aVarA = aVar.a.a(cVarM);
        this.c = aVarA;
        this.v = aVarA.n();
        this.u = aVar.f;
        e eVarA = aVar.b == null ? e.a() : aVar.b;
        this.k = eVarA;
        this.e = eVarA;
        p pVarB = aVar.c == null ? p.b() : aVar.c;
        this.l = pVarB;
        this.f = pVarB;
        this.t = aVar.d;
        this.g = aVar.e;
        this.h = aVar.i;
        this.i = aVar.j;
        this.d = aVar.g;
        this.q = new AtomicReference<>(m.RAW);
    }

    private void D() {
        this.a.a("Resetting retry delay strategy to initial state");
        this.l = this.f;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    private h H(boolean z) throws w {
        w e;
        c.a.C0083a c0083aB;
        if (this.j != null) {
            return null;
        }
        this.p.set(Thread.currentThread());
        do {
            if (this.w <= 0) {
                e = null;
            } else {
                long jCurrentTimeMillis = this.n == 0 ? this.w : this.w - (System.currentTimeMillis() - this.n);
                if (jCurrentTimeMillis > 0) {
                    this.a.j("Waiting {} milliseconds before reconnecting", Long.valueOf(jCurrentTimeMillis));
                    try {
                        synchronized (this.b) {
                            try {
                                if (!this.r) {
                                    this.b.wait(jCurrentTimeMillis);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (InterruptedException unused) {
                        this.a.a("EventSource thread was interrupted during start()");
                        this.r = true;
                        Thread.interrupted();
                    }
                    if (this.r) {
                        e = new s();
                    } else {
                        e = null;
                    }
                } else {
                    e = null;
                }
            }
            if (e == null) {
                this.q.set(m.CONNECTING);
                this.m = 0L;
                this.s = false;
                this.r = false;
                try {
                    c0083aB = this.c.b(this.u);
                } catch (w e2) {
                    e = e2;
                    c0083aB = null;
                }
            } else {
                c0083aB = null;
            }
            if (e == null) {
                this.o.set(c0083aB.a());
                this.v = c0083aB.d() == null ? this.c.n() : c0083aB.d();
                this.m = System.currentTimeMillis();
                this.a.a("Connected to SSE stream");
                this.j = new f(c0083aB.c(), c0083aB.d(), this.d, this.h, this.i, this.a, c0083aB.b());
                this.q.set(m.OPEN);
                this.k = this.e;
                return null;
            }
            this.n = System.currentTimeMillis();
            n();
            if (a(e) != e.b.CONTINUE) {
                throw e;
            }
        } while (!z);
        return new h(e, e instanceof x ? ((x) e).b() : null);
    }

    private e.b a(w wVar) {
        e.c cVarB = this.k.b(wVar);
        if (cVarB.b() != null) {
            this.k = cVarB.b();
        }
        return cVarB.a();
    }

    private boolean b(boolean z, boolean z2) {
        Closeable andSet = this.o.getAndSet(null);
        Thread andSet2 = this.p.getAndSet(null);
        if (andSet == null && andSet2 == null) {
            return false;
        }
        synchronized (this.b) {
            if (z) {
                try {
                    this.r = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z2) {
                this.s = true;
            }
            if (andSet != null) {
                try {
                    andSet.close();
                    this.a.a("Closed request");
                } catch (IOException e) {
                    this.a.o("Unexpected error when closing connection: {}", le0.e.b(e));
                }
            }
            if (andSet2 == Thread.currentThread()) {
                this.j = null;
                AtomicReference<m> atomicReference = this.q;
                m mVar = m.OPEN;
                m mVar2 = m.CLOSED;
                d1.a(atomicReference, mVar, mVar2);
                d1.a(this.q, m.CONNECTING, mVar2);
            }
            this.b.notify();
        }
        return true;
    }

    private void n() {
        if (this.g > 0 && this.m != 0 && System.currentTimeMillis() - this.m >= this.g) {
            D();
        }
        p.a aVarA = this.l.a(this.t);
        this.w = aVarA.a();
        if (aVarA.b() != null) {
            this.l = aVarA.b();
        }
    }

    private v w() throws w {
        this.p.set(Thread.currentThread());
        while (true) {
            try {
                f fVar = this.j;
                if (fVar == null) {
                    h hVarH = H(true);
                    return hVarH == null ? new r() : hVarH;
                }
                v vVarO = fVar.o();
                if (!(vVarO instanceof q)) {
                    if (vVarO instanceof k) {
                        k kVar = (k) vVarO;
                        if (kVar.d() != null) {
                            this.u = kVar.d();
                        }
                    }
                    return vVarO;
                }
                this.t = ((q) vVarO).a();
                D();
            } catch (w e) {
                e = e;
                this.q.set(m.CLOSED);
                if (this.r) {
                    e = new s();
                    this.r = false;
                }
                this.n = System.currentTimeMillis();
                b(false, false);
                this.j = null;
                n();
                if (a(e) == e.b.CONTINUE) {
                    return new h(e, null);
                }
                throw e;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AtomicReference<m> atomicReference = this.q;
        m mVar = m.SHUTDOWN;
        if (atomicReference.getAndSet(mVar) == mVar) {
            return;
        }
        b(true, true);
        try {
            this.c.close();
        } catch (IOException unused) {
        }
    }

    public le0.c q() {
        return this.a;
    }

    public v u() throws w {
        return w();
    }
}
