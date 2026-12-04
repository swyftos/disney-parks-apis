package androidx.media3.exoplayer.audio;

import K0.r;
import N0.C0574a;
import N0.G;
import android.os.Handler;

/* JADX INFO: compiled from: AudioRendererEventListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface e {

    /* JADX INFO: compiled from: AudioRendererEventListener.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f10432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f10433b;

        public a(Handler handler, e eVar) {
            this.f10432a = eVar != null ? (Handler) C0574a.e(handler) : null;
            this.f10433b = eVar;
        }

        public static /* synthetic */ void d(a aVar, R0.b bVar) {
            aVar.getClass();
            bVar.c();
            ((e) G.h(aVar.f10433b)).g(bVar);
        }

        public void m(final Exception exc) {
            Handler handler = this.f10432a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: T0.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f4259a.f10433b)).y(exc);
                    }
                });
            }
        }

        public void n(final Exception exc) {
            Handler handler = this.f10432a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: T0.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f4261a.f10433b)).e(exc);
                    }
                });
            }
        }

        public void o(final AudioSink.a aVar) {
            Handler handler = this.f10432a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: T0.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f4257a.f10433b)).b(aVar);
                    }
                });
            }
        }

        public void p(final AudioSink.a aVar) {
            Handler handler = this.f10432a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: T0.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f4251a.f10433b)).c(aVar);
                    }
                });
            }
        }

        public void q(final String str, final long j5, final long j6) {
            Handler handler = this.f10432a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: T0.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f4268a.f10433b)).m(str, j5, j6);
                    }
                });
            }
        }

        public void r(final String str) {
            Handler handler = this.f10432a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: T0.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f4272a.f10433b)).l(str);
                    }
                });
            }
        }

        public void s(final R0.b bVar) {
            bVar.c();
            Handler handler = this.f10432a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: T0.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.media3.exoplayer.audio.e.a.d(this.f4274a, bVar);
                    }
                });
            }
        }

        public void t(final R0.b bVar) {
            Handler handler = this.f10432a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: T0.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f4247a.f10433b)).u(bVar);
                    }
                });
            }
        }

        public void u(final r rVar, final R0.c cVar) {
            Handler handler = this.f10432a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: T0.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f4263a.f10433b)).i(rVar, cVar);
                    }
                });
            }
        }

        public void v(final long j5) {
            Handler handler = this.f10432a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: T0.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f4249a.f10433b)).q(j5);
                    }
                });
            }
        }

        public void w(final boolean z4) {
            Handler handler = this.f10432a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: T0.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f4266a.f10433b)).d(z4);
                    }
                });
            }
        }

        public void x(final int i5, final long j5, final long j6) {
            Handler handler = this.f10432a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: T0.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((androidx.media3.exoplayer.audio.e) G.h(this.f4253a.f10433b)).z(i5, j5, j6);
                    }
                });
            }
        }
    }

    default void b(AudioSink.a aVar) {
    }

    default void c(AudioSink.a aVar) {
    }

    default void d(boolean z4) {
    }

    default void e(Exception exc) {
    }

    default void g(R0.b bVar) {
    }

    default void l(String str) {
    }

    default void q(long j5) {
    }

    default void u(R0.b bVar) {
    }

    default void y(Exception exc) {
    }

    default void i(r rVar, R0.c cVar) {
    }

    default void m(String str, long j5, long j6) {
    }

    default void z(int i5, long j5, long j6) {
    }
}
