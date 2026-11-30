package androidx.media3.exoplayer.offline;

import com.google.common.base.p;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import x5.a0;
import x5.r;
import z5.g0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class i implements h {
    private final Executor a;
    final c6.k b;
    private final d6.c c;
    private final d6.j d;
    private final a0 e;
    private h.a f;
    private volatile g0<Void, IOException> g;
    private volatile boolean h;

    class a extends g0<Void, IOException> {
        a() {
        }

        protected void c() {
            i.this.d.b();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Void d() throws IOException {
            i.this.d.a();
            return null;
        }
    }

    public i(r rVar, d6.c.c cVar, Executor executor, long j, long j2) {
        this.a = (Executor) p.s(executor);
        p.s(rVar.b);
        c6.k kVarA = new c6.k.b().i(rVar.b.a).f(rVar.b.e).b(4).h(j).g(j2).a();
        this.b = kVarA;
        d6.c cVarB = cVar.b();
        this.c = cVarB;
        this.d = new d6.j(cVarB, kVarA, (byte[]) null, new d6.j.a() { // from class: s6.o
            public final void a(long j3, long j4, long j5) {
                this.a.d(j3, j4, j5);
            }
        });
        this.e = cVar.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(long j, long j2, long j3) {
        if (this.f == null) {
            return;
        }
        ((h.a) p.s(this.f)).a(j, j2, (j == -1 || j == 0) ? -1.0f : t0.e1(j2, j));
    }

    @Override // androidx.media3.exoplayer.offline.h
    public void a(h.a aVar) throws InterruptedException, IOException {
        this.f = aVar;
        a0 a0Var = this.e;
        if (a0Var != null) {
            a0Var.a(-4000);
        }
        boolean z = false;
        while (!z) {
            try {
                if (this.h) {
                    break;
                }
                this.g = new a();
                a0 a0Var2 = this.e;
                if (a0Var2 != null) {
                    a0Var2.b(-4000);
                }
                this.a.execute(this.g);
                try {
                    this.g.get();
                    z = true;
                } catch (ExecutionException e) {
                    Throwable th2 = (Throwable) p.s(e.getCause());
                    if (!(th2 instanceof a0.a)) {
                        if (th2 instanceof IOException) {
                            throw ((IOException) th2);
                        }
                        t0.t1(th2);
                    }
                }
            } catch (Throwable th3) {
                ((g0) p.s(this.g)).a();
                a0 a0Var3 = this.e;
                if (a0Var3 != null) {
                    a0Var3.d(-4000);
                }
                throw th3;
            }
        }
        ((g0) p.s(this.g)).a();
        a0 a0Var4 = this.e;
        if (a0Var4 != null) {
            a0Var4.d(-4000);
        }
    }

    @Override // androidx.media3.exoplayer.offline.h
    public void cancel() {
        this.h = true;
        g0<Void, IOException> g0Var = this.g;
        if (g0Var != null) {
            g0Var.cancel(true);
        }
    }

    @Override // androidx.media3.exoplayer.offline.h
    public void remove() {
        this.c.q().c(this.c.r().b(this.b));
    }
}
