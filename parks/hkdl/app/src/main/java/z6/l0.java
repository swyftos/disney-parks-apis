package z6;

import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface l0 {

    public static class a {
        public final int a;
        public final d0.b b;
        private final CopyOnWriteArrayList<C0327a> c;

        /* JADX INFO: renamed from: z6.l0$a$a, reason: collision with other inner class name */
        private static final class C0327a {
            public Handler a;
            public l0 b;

            public C0327a(Handler handler, l0 l0Var) {
                this.a = handler;
                this.b = l0Var;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public a A(int i, d0.b bVar) {
            return new a(this.c, i, bVar);
        }

        public void h(Handler handler, l0 l0Var) {
            com.google.common.base.p.s(handler);
            com.google.common.base.p.s(l0Var);
            this.c.add(new C0327a(handler, l0Var));
        }

        public void i(final z5.m<l0> mVar) {
            for (C0327a c0327a : this.c) {
                final l0 l0Var = c0327a.b;
                z5.t0.g1(c0327a.a, new Runnable() { // from class: z6.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        mVar.accept(l0Var);
                    }
                });
            }
        }

        public void j(int i, androidx.media3.common.a aVar, int i2, Object obj, long j) {
            k(new b0(1, i, aVar, i2, obj, z5.t0.F1(j), -9223372036854775807L));
        }

        public void k(final b0 b0Var) {
            i(new z5.m() { // from class: z6.j0
                public final void accept(Object obj) {
                    l0.a aVar = this.a;
                    ((l0) obj).onDownstreamFormatChanged(aVar.a, aVar.b, b0Var);
                }
            });
        }

        public void l(y yVar, int i) {
            m(yVar, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void m(y yVar, int i, int i2, androidx.media3.common.a aVar, int i3, Object obj, long j, long j2) {
            n(yVar, new b0(i, i2, aVar, i3, obj, z5.t0.F1(j), z5.t0.F1(j2)));
        }

        public void n(final y yVar, final b0 b0Var) {
            i(new z5.m() { // from class: z6.h0
                public final void accept(Object obj) {
                    l0.a aVar = this.a;
                    ((l0) obj).onLoadCanceled(aVar.a, aVar.b, yVar, b0Var);
                }
            });
        }

        public void o(y yVar, int i) {
            p(yVar, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void p(y yVar, int i, int i2, androidx.media3.common.a aVar, int i3, Object obj, long j, long j2) {
            q(yVar, new b0(i, i2, aVar, i3, obj, z5.t0.F1(j), z5.t0.F1(j2)));
        }

        public void q(final y yVar, final b0 b0Var) {
            i(new z5.m() { // from class: z6.f0
                public final void accept(Object obj) {
                    l0.a aVar = this.a;
                    ((l0) obj).onLoadCompleted(aVar.a, aVar.b, yVar, b0Var);
                }
            });
        }

        public void r(y yVar, int i, int i2, androidx.media3.common.a aVar, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
            t(yVar, new b0(i, i2, aVar, i3, obj, z5.t0.F1(j), z5.t0.F1(j2)), iOException, z);
        }

        public void s(y yVar, int i, IOException iOException, boolean z) {
            r(yVar, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
        }

        public void t(final y yVar, final b0 b0Var, final IOException iOException, final boolean z) {
            i(new z5.m() { // from class: z6.g0
                public final void accept(Object obj) {
                    l0.a aVar = this.a;
                    ((l0) obj).onLoadError(aVar.a, aVar.b, yVar, b0Var, iOException, z);
                }
            });
        }

        public void u(y yVar, int i, int i2) {
            v(yVar, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i2);
        }

        public void v(y yVar, int i, int i2, androidx.media3.common.a aVar, int i3, Object obj, long j, long j2, int i4) {
            w(yVar, new b0(i, i2, aVar, i3, obj, z5.t0.F1(j), z5.t0.F1(j2)), i4);
        }

        public void w(final y yVar, final b0 b0Var, final int i) {
            i(new z5.m() { // from class: z6.e0
                public final void accept(Object obj) {
                    l0.a aVar = this.a;
                    ((l0) obj).onLoadStarted(aVar.a, aVar.b, yVar, b0Var, i);
                }
            });
        }

        public void x(l0 l0Var) {
            for (C0327a c0327a : this.c) {
                if (c0327a.b == l0Var) {
                    this.c.remove(c0327a);
                }
            }
        }

        public void y(int i, long j, long j2) {
            z(new b0(1, i, null, 3, null, z5.t0.F1(j), z5.t0.F1(j2)));
        }

        public void z(final b0 b0Var) {
            final d0.b bVar = (d0.b) com.google.common.base.p.s(this.b);
            i(new z5.m() { // from class: z6.i0
                public final void accept(Object obj) {
                    l0 l0Var = (l0) obj;
                    l0Var.onUpstreamDiscarded(this.a.a, bVar, b0Var);
                }
            });
        }

        private a(CopyOnWriteArrayList<C0327a> copyOnWriteArrayList, int i, d0.b bVar) {
            this.c = copyOnWriteArrayList;
            this.a = i;
            this.b = bVar;
        }
    }

    default void onDownstreamFormatChanged(int i, d0.b bVar, b0 b0Var) {
    }

    default void onLoadCanceled(int i, d0.b bVar, y yVar, b0 b0Var) {
    }

    default void onLoadCompleted(int i, d0.b bVar, y yVar, b0 b0Var) {
    }

    default void onLoadError(int i, d0.b bVar, y yVar, b0 b0Var, IOException iOException, boolean z) {
    }

    default void onLoadStarted(int i, d0.b bVar, y yVar, b0 b0Var, int i2) {
    }

    default void onUpstreamDiscarded(int i, d0.b bVar, b0 b0Var) {
    }
}
