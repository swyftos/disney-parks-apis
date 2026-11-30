package b7;

import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes13.dex */
public interface l0 {

    public static class a {
        public final int a;
        public final d0.b b;
        private final CopyOnWriteArrayList<C0067a> c;

        /* JADX INFO: renamed from: b7.l0$a$a, reason: collision with other inner class name */
        private static final class C0067a {
            public Handler a;
            public l0 b;

            public C0067a(Handler handler, l0 l0Var) {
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
            com.google.common.base.s.s(handler);
            com.google.common.base.s.s(l0Var);
            this.c.add(new C0067a(handler, l0Var));
        }

        public void i(final h6.k<l0> kVar) {
            for (C0067a c0067a : this.c) {
                final l0 l0Var = c0067a.b;
                h6.q0.f1(c0067a.a, new Runnable() { // from class: b7.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        kVar.accept(l0Var);
                    }
                });
            }
        }

        public void j(int i, androidx.media3.common.a aVar, int i2, Object obj, long j) {
            k(new b0(1, i, aVar, i2, obj, h6.q0.A1(j), -9223372036854775807L));
        }

        public void k(final b0 b0Var) {
            i(new h6.k() { // from class: b7.e0
                @Override // h6.k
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
            n(yVar, new b0(i, i2, aVar, i3, obj, h6.q0.A1(j), h6.q0.A1(j2)));
        }

        public void n(final y yVar, final b0 b0Var) {
            i(new h6.k() { // from class: b7.i0
                @Override // h6.k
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
            q(yVar, new b0(i, i2, aVar, i3, obj, h6.q0.A1(j), h6.q0.A1(j2)));
        }

        public void q(final y yVar, final b0 b0Var) {
            i(new h6.k() { // from class: b7.g0
                @Override // h6.k
                public final void accept(Object obj) {
                    l0.a aVar = this.a;
                    ((l0) obj).onLoadCompleted(aVar.a, aVar.b, yVar, b0Var);
                }
            });
        }

        public void r(y yVar, int i, int i2, androidx.media3.common.a aVar, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
            t(yVar, new b0(i, i2, aVar, i3, obj, h6.q0.A1(j), h6.q0.A1(j2)), iOException, z);
        }

        public void s(y yVar, int i, IOException iOException, boolean z) {
            r(yVar, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
        }

        public void t(final y yVar, final b0 b0Var, final IOException iOException, final boolean z) {
            i(new h6.k() { // from class: b7.h0
                @Override // h6.k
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
            w(yVar, new b0(i, i2, aVar, i3, obj, h6.q0.A1(j), h6.q0.A1(j2)), i4);
        }

        public void w(final y yVar, final b0 b0Var, final int i) {
            i(new h6.k() { // from class: b7.f0
                @Override // h6.k
                public final void accept(Object obj) {
                    l0.a aVar = this.a;
                    ((l0) obj).onLoadStarted(aVar.a, aVar.b, yVar, b0Var, i);
                }
            });
        }

        public void x(l0 l0Var) {
            for (C0067a c0067a : this.c) {
                if (c0067a.b == l0Var) {
                    this.c.remove(c0067a);
                }
            }
        }

        public void y(int i, long j, long j2) {
            z(new b0(1, i, null, 3, null, h6.q0.A1(j), h6.q0.A1(j2)));
        }

        public void z(final b0 b0Var) {
            final d0.b bVar = (d0.b) com.google.common.base.s.s(this.b);
            i(new h6.k() { // from class: b7.j0
                @Override // h6.k
                public final void accept(Object obj) {
                    l0 l0Var = (l0) obj;
                    l0Var.onUpstreamDiscarded(this.a.a, bVar, b0Var);
                }
            });
        }

        private a(CopyOnWriteArrayList<C0067a> copyOnWriteArrayList, int i, d0.b bVar) {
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
