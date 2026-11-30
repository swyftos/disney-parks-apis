package h6;

import android.os.Handler;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface u {

    public static final class a {
        private final Handler a;
        private final u b;

        public a(Handler handler, u uVar) {
            this.a = uVar != null ? (Handler) com.google.common.base.p.s(handler) : null;
            this.b = uVar;
        }

        public static /* synthetic */ void d(a aVar, f6.c cVar) {
            aVar.getClass();
            cVar.c();
            ((u) z5.t0.i(aVar.b)).g(cVar);
        }

        public void A(final boolean z) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h6.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) z5.t0.i(this.a.b)).onSkipSilenceEnabledChanged(z);
                    }
                });
            }
        }

        public void B(final int i, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h6.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) z5.t0.i(this.a.b)).l(i, j, j2);
                    }
                });
            }
        }

        public void o(final Exception exc) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h6.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) z5.t0.i(this.a.b)).h(exc);
                    }
                });
            }
        }

        public void p(final androidx.media3.exoplayer.b bVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h6.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) z5.t0.i(this.a.b)).n(bVar);
                    }
                });
            }
        }

        public void q(final int i) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h6.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) z5.t0.i(this.a.b)).onAudioSessionIdChanged(i);
                    }
                });
            }
        }

        public void r(final Exception exc) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h6.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) z5.t0.i(this.a.b)).c(exc);
                    }
                });
            }
        }

        public void s(final v.a aVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h6.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) z5.t0.i(this.a.b)).b(aVar);
                    }
                });
            }
        }

        public void t(final v.a aVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h6.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) z5.t0.i(this.a.b)).d(aVar);
                    }
                });
            }
        }

        public void u(final String str, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h6.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) z5.t0.i(this.a.b)).f(str, j, j2);
                    }
                });
            }
        }

        public void v(final String str) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h6.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) z5.t0.i(this.a.b)).e(str);
                    }
                });
            }
        }

        public void w(final f6.c cVar) {
            cVar.c();
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h6.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        u.a.d(this.a, cVar);
                    }
                });
            }
        }

        public void x(final f6.c cVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h6.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) z5.t0.i(this.a.b)).i(cVar);
                    }
                });
            }
        }

        public void y(final androidx.media3.common.a aVar, final f6.d dVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h6.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) z5.t0.i(this.a.b)).j(aVar, dVar);
                    }
                });
            }
        }

        public void z(final long j) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h6.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) z5.t0.i(this.a.b)).k(j);
                    }
                });
            }
        }
    }

    default void b(v.a aVar) {
    }

    default void c(Exception exc) {
    }

    default void d(v.a aVar) {
    }

    default void e(String str) {
    }

    default void f(String str, long j, long j2) {
    }

    default void g(f6.c cVar) {
    }

    default void h(Exception exc) {
    }

    default void i(f6.c cVar) {
    }

    default void j(androidx.media3.common.a aVar, f6.d dVar) {
    }

    default void k(long j) {
    }

    default void l(int i, long j, long j2) {
    }

    default void n(androidx.media3.exoplayer.b bVar) {
    }

    default void onAudioSessionIdChanged(int i) {
    }

    default void onSkipSilenceEnabledChanged(boolean z) {
    }
}
