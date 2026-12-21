package androidx.media3.exoplayer.audio;

import J0.r;
import M0.C1466a;
import M0.G;
import android.os.Handler;

/* JADX INFO: compiled from: AudioRendererEventListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface e {

    /* JADX INFO: compiled from: AudioRendererEventListener.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f19784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f19785b;

        public a(Handler handler, e eVar) {
            this.f19784a = eVar != null ? (Handler) C1466a.e(handler) : null;
            this.f19785b = eVar;
        }

        public static /* synthetic */ void d(a aVar, Q0.b bVar) {
            aVar.getClass();
            bVar.c();
            ((e) G.h(aVar.f19785b)).u(bVar);
        }

        public void m(final Exception exc) {
            Handler handler = this.f19784a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: S0.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f11014a.f19785b)).x(exc);
                    }
                });
            }
        }

        public void n(final Exception exc) {
            Handler handler = this.f19784a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: S0.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f11016a.f19785b)).f(exc);
                    }
                });
            }
        }

        public void o(final AudioSink.a aVar) {
            Handler handler = this.f19784a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: S0.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f11012a.f19785b)).b(aVar);
                    }
                });
            }
        }

        public void p(final AudioSink.a aVar) {
            Handler handler = this.f19784a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: S0.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f11006a.f19785b)).d(aVar);
                    }
                });
            }
        }

        public void q(final String str, final long j10, final long j11) {
            Handler handler = this.f19784a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: S0.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f11023a.f19785b)).k(str, j10, j11);
                    }
                });
            }
        }

        public void r(final String str) {
            Handler handler = this.f19784a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: S0.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f11027a.f19785b)).j(str);
                    }
                });
            }
        }

        public void s(final Q0.b bVar) {
            bVar.c();
            Handler handler = this.f19784a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: S0.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.audio.e.a.d(this.f11029a, bVar);
                    }
                });
            }
        }

        public void t(final Q0.b bVar) {
            Handler handler = this.f19784a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: S0.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f11002a.f19785b)).m(bVar);
                    }
                });
            }
        }

        public void u(final r rVar, final Q0.c cVar) {
            Handler handler = this.f19784a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: S0.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f11018a.f19785b)).i(rVar, cVar);
                    }
                });
            }
        }

        public void v(final long j10) {
            Handler handler = this.f19784a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: S0.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f11004a.f19785b)).o(j10);
                    }
                });
            }
        }

        public void w(final boolean z10) {
            Handler handler = this.f19784a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: S0.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f11021a.f19785b)).e(z10);
                    }
                });
            }
        }

        public void x(final int i10, final long j10, final long j11) {
            Handler handler = this.f19784a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: S0.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f11008a.f19785b)).y(i10, j10, j11);
                    }
                });
            }
        }
    }

    default void b(AudioSink.a aVar) {
    }

    default void d(AudioSink.a aVar) {
    }

    default void e(boolean z10) {
    }

    default void f(Exception exc) {
    }

    default void j(String str) {
    }

    default void m(Q0.b bVar) {
    }

    default void o(long j10) {
    }

    default void u(Q0.b bVar) {
    }

    default void x(Exception exc) {
    }

    default void i(r rVar, Q0.c cVar) {
    }

    default void k(String str, long j10, long j11) {
    }

    default void y(int i10, long j10, long j11) {
    }
}
