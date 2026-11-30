package l6;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface t {

    public static class a {
        public final int a;
        public final z6.d0.b b;
        private final CopyOnWriteArrayList<C0210a> c;

        /* JADX INFO: renamed from: l6.t$a$a, reason: collision with other inner class name */
        private static final class C0210a {
            public Handler a;
            public t b;

            public C0210a(Handler handler, t tVar) {
                this.a = handler;
                this.b = tVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public static /* synthetic */ void f(a aVar, t tVar, h0 h0Var) {
            tVar.q(aVar.a, aVar.b);
            tVar.a(aVar.a, aVar.b, h0Var);
        }

        public void g(Handler handler, t tVar) {
            com.google.common.base.p.s(handler);
            com.google.common.base.p.s(tVar);
            this.c.add(new C0210a(handler, tVar));
        }

        public void h(final h0 h0Var) {
            for (C0210a c0210a : this.c) {
                final t tVar = c0210a.b;
                t0.g1(c0210a.a, new Runnable() { // from class: l6.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a.f(this.a, tVar, h0Var);
                    }
                });
            }
        }

        public void i() {
            for (C0210a c0210a : this.c) {
                final t tVar = c0210a.b;
                t0.g1(c0210a.a, new Runnable() { // from class: l6.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.a;
                        tVar.n(aVar.a, aVar.b);
                    }
                });
            }
        }

        public void j() {
            for (C0210a c0210a : this.c) {
                final t tVar = c0210a.b;
                t0.g1(c0210a.a, new Runnable() { // from class: l6.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.a;
                        tVar.r(aVar.a, aVar.b);
                    }
                });
            }
        }

        public void k(final int i) {
            for (C0210a c0210a : this.c) {
                final t tVar = c0210a.b;
                t0.g1(c0210a.a, new Runnable() { // from class: l6.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.a;
                        tVar.x(aVar.a, aVar.b, i);
                    }
                });
            }
        }

        public void l(final Exception exc) {
            for (C0210a c0210a : this.c) {
                final t tVar = c0210a.b;
                t0.g1(c0210a.a, new Runnable() { // from class: l6.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.a;
                        tVar.o(aVar.a, aVar.b, exc);
                    }
                });
            }
        }

        public void m() {
            for (C0210a c0210a : this.c) {
                final t tVar = c0210a.b;
                t0.g1(c0210a.a, new Runnable() { // from class: l6.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.a;
                        tVar.z(aVar.a, aVar.b);
                    }
                });
            }
        }

        public void n(t tVar) {
            for (C0210a c0210a : this.c) {
                if (c0210a.b == tVar) {
                    this.c.remove(c0210a);
                }
            }
        }

        public a o(int i, z6.d0.b bVar) {
            return new a(this.c, i, bVar);
        }

        private a(CopyOnWriteArrayList<C0210a> copyOnWriteArrayList, int i, z6.d0.b bVar) {
            this.c = copyOnWriteArrayList;
            this.a = i;
            this.b = bVar;
        }
    }

    default void a(int i, z6.d0.b bVar, h0 h0Var) {
    }

    default void n(int i, z6.d0.b bVar) {
    }

    default void o(int i, z6.d0.b bVar, Exception exc) {
    }

    @Deprecated
    default void q(int i, z6.d0.b bVar) {
    }

    default void r(int i, z6.d0.b bVar) {
    }

    default void x(int i, z6.d0.b bVar, int i2) {
    }

    default void z(int i, z6.d0.b bVar) {
    }
}
