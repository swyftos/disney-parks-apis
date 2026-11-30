package q6;

import android.os.Handler;
import h6.q0;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface t {

    public static class a {
        public final int a;
        public final b7.d0.b b;
        private final CopyOnWriteArrayList<C0287a> c;

        /* JADX INFO: renamed from: q6.t$a$a, reason: collision with other inner class name */
        private static final class C0287a {
            public Handler a;
            public t b;

            public C0287a(Handler handler, t tVar) {
                this.a = handler;
                this.b = tVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public static /* synthetic */ void f(a aVar, t tVar, h0 h0Var) {
            tVar.q(aVar.a, aVar.b);
            tVar.m(aVar.a, aVar.b, h0Var);
        }

        public void g(Handler handler, t tVar) {
            com.google.common.base.s.s(handler);
            com.google.common.base.s.s(tVar);
            this.c.add(new C0287a(handler, tVar));
        }

        public void h(final h0 h0Var) {
            for (C0287a c0287a : this.c) {
                final t tVar = c0287a.b;
                q0.f1(c0287a.a, new Runnable() { // from class: q6.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a.f(this.a, tVar, h0Var);
                    }
                });
            }
        }

        public void i() {
            for (C0287a c0287a : this.c) {
                final t tVar = c0287a.b;
                q0.f1(c0287a.a, new Runnable() { // from class: q6.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.a;
                        tVar.o(aVar.a, aVar.b);
                    }
                });
            }
        }

        public void j() {
            for (C0287a c0287a : this.c) {
                final t tVar = c0287a.b;
                q0.f1(c0287a.a, new Runnable() { // from class: q6.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.a;
                        tVar.i(aVar.a, aVar.b);
                    }
                });
            }
        }

        public void k(final int i) {
            for (C0287a c0287a : this.c) {
                final t tVar = c0287a.b;
                q0.f1(c0287a.a, new Runnable() { // from class: q6.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.a;
                        tVar.u(aVar.a, aVar.b, i);
                    }
                });
            }
        }

        public void l(final Exception exc) {
            for (C0287a c0287a : this.c) {
                final t tVar = c0287a.b;
                q0.f1(c0287a.a, new Runnable() { // from class: q6.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.a;
                        tVar.k(aVar.a, aVar.b, exc);
                    }
                });
            }
        }

        public void m() {
            for (C0287a c0287a : this.c) {
                final t tVar = c0287a.b;
                q0.f1(c0287a.a, new Runnable() { // from class: q6.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.a;
                        tVar.r(aVar.a, aVar.b);
                    }
                });
            }
        }

        public void n(t tVar) {
            for (C0287a c0287a : this.c) {
                if (c0287a.b == tVar) {
                    this.c.remove(c0287a);
                }
            }
        }

        public a o(int i, b7.d0.b bVar) {
            return new a(this.c, i, bVar);
        }

        private a(CopyOnWriteArrayList<C0287a> copyOnWriteArrayList, int i, b7.d0.b bVar) {
            this.c = copyOnWriteArrayList;
            this.a = i;
            this.b = bVar;
        }
    }

    default void i(int i, b7.d0.b bVar) {
    }

    default void k(int i, b7.d0.b bVar, Exception exc) {
    }

    default void m(int i, b7.d0.b bVar, h0 h0Var) {
    }

    default void o(int i, b7.d0.b bVar) {
    }

    @Deprecated
    default void q(int i, b7.d0.b bVar) {
    }

    default void r(int i, b7.d0.b bVar) {
    }

    default void u(int i, b7.d0.b bVar, int i2) {
    }
}
