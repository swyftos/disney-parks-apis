package androidx.media3.exoplayer.video;

import K0.L;
import K0.r;
import N0.C0574a;
import N0.G;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.exoplayer.video.i;

/* JADX INFO: compiled from: VideoRendererEventListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface i {

    /* JADX INFO: compiled from: VideoRendererEventListener.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f11495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i f11496b;

        public a(Handler handler, i iVar) {
            this.f11495a = iVar != null ? (Handler) C0574a.e(handler) : null;
            this.f11496b = iVar;
        }

        public static /* synthetic */ void d(a aVar, R0.b bVar) {
            aVar.getClass();
            bVar.c();
            ((i) G.h(aVar.f11496b)).k(bVar);
        }

        public void k(final String str, final long j5, final long j6) {
            Handler handler = this.f11495a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c1.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f13679a.f11496b)).j(str, j5, j6);
                    }
                });
            }
        }

        public void l(final String str) {
            Handler handler = this.f11495a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c1.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f13703a.f11496b)).h(str);
                    }
                });
            }
        }

        public void m(final R0.b bVar) {
            bVar.c();
            Handler handler = this.f11495a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c1.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        i.a.d(this.f13701a, bVar);
                    }
                });
            }
        }

        public void n(final int i5, final long j5) {
            Handler handler = this.f11495a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c1.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f13685a.f11496b)).t(i5, j5);
                    }
                });
            }
        }

        public void o(final R0.b bVar) {
            Handler handler = this.f11495a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c1.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f13696a.f11496b)).x(bVar);
                    }
                });
            }
        }

        public void p(final r rVar, final R0.c cVar) {
            Handler handler = this.f11495a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c1.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f13698a.f11496b)).n(rVar, cVar);
                    }
                });
            }
        }

        public void q(final Object obj) {
            if (this.f11495a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f11495a.post(new Runnable() { // from class: c1.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f13688a.f11496b)).w(obj, jElapsedRealtime);
                    }
                });
            }
        }

        public void r(final long j5, final int i5) {
            Handler handler = this.f11495a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c1.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f13691a.f11496b)).A(j5, i5);
                    }
                });
            }
        }

        public void s(final Exception exc) {
            Handler handler = this.f11495a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c1.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f13694a.f11496b)).r(exc);
                    }
                });
            }
        }

        public void t(final L l5) {
            Handler handler = this.f11495a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c1.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f13683a.f11496b)).f(l5);
                    }
                });
            }
        }
    }

    default void f(L l5) {
    }

    default void h(String str) {
    }

    default void k(R0.b bVar) {
    }

    default void r(Exception exc) {
    }

    default void x(R0.b bVar) {
    }

    default void A(long j5, int i5) {
    }

    default void n(r rVar, R0.c cVar) {
    }

    default void t(int i5, long j5) {
    }

    default void w(Object obj, long j5) {
    }

    default void j(String str, long j5, long j6) {
    }
}
