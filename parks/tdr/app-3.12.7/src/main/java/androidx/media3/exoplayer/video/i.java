package androidx.media3.exoplayer.video;

import J0.L;
import J0.r;
import M0.C1466a;
import M0.G;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.exoplayer.video.i;

/* JADX INFO: compiled from: VideoRendererEventListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface i {

    /* JADX INFO: compiled from: VideoRendererEventListener.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f20847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i f20848b;

        public a(Handler handler, i iVar) {
            this.f20847a = iVar != null ? (Handler) C1466a.e(handler) : null;
            this.f20848b = iVar;
        }

        public static /* synthetic */ void d(a aVar, Q0.b bVar) {
            aVar.getClass();
            bVar.c();
            ((i) G.h(aVar.f20848b)).r(bVar);
        }

        public void k(final String str, final long j10, final long j11) {
            Handler handler = this.f20847a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: b1.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f22562a.f20848b)).h(str, j10, j11);
                    }
                });
            }
        }

        public void l(final String str) {
            Handler handler = this.f20847a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: b1.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f22586a.f20848b)).g(str);
                    }
                });
            }
        }

        public void m(final Q0.b bVar) {
            bVar.c();
            Handler handler = this.f20847a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: b1.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        i.a.d(this.f22584a, bVar);
                    }
                });
            }
        }

        public void n(final int i10, final long j10) {
            Handler handler = this.f20847a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: b1.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f22568a.f20848b)).t(i10, j10);
                    }
                });
            }
        }

        public void o(final Q0.b bVar) {
            Handler handler = this.f20847a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: b1.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f22579a.f20848b)).s(bVar);
                    }
                });
            }
        }

        public void p(final r rVar, final Q0.c cVar) {
            Handler handler = this.f20847a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: b1.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f22581a.f20848b)).w(rVar, cVar);
                    }
                });
            }
        }

        public void q(final Object obj) {
            if (this.f20847a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f20847a.post(new Runnable() { // from class: b1.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f22571a.f20848b)).v(obj, jElapsedRealtime);
                    }
                });
            }
        }

        public void r(final long j10, final int i10) {
            Handler handler = this.f20847a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: b1.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f22574a.f20848b)).z(j10, i10);
                    }
                });
            }
        }

        public void s(final Exception exc) {
            Handler handler = this.f20847a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: b1.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f22577a.f20848b)).p(exc);
                    }
                });
            }
        }

        public void t(final L l10) {
            Handler handler = this.f20847a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: b1.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((i) G.h(this.f22566a.f20848b)).c(l10);
                    }
                });
            }
        }
    }

    default void c(L l10) {
    }

    default void g(String str) {
    }

    default void p(Exception exc) {
    }

    default void r(Q0.b bVar) {
    }

    default void s(Q0.b bVar) {
    }

    default void t(int i10, long j10) {
    }

    default void v(Object obj, long j10) {
    }

    default void w(r rVar, Q0.c cVar) {
    }

    default void z(long j10, int i10) {
    }

    default void h(String str, long j10, long j11) {
    }
}
