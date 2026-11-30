package n6;

import android.os.Handler;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface u {

    public static final class a {
        private final Handler a;
        private final u b;

        public a(Handler handler, u uVar) {
            this.a = uVar != null ? (Handler) com.google.common.base.s.s(handler) : null;
            this.b = uVar;
        }

        public static /* synthetic */ void d(a aVar, l6.c cVar) {
            aVar.getClass();
            cVar.c();
            ((u) h6.q0.i(aVar.b)).e(cVar);
        }

        public void A(final boolean z) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: n6.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) h6.q0.i(this.a.b)).onSkipSilenceEnabledChanged(z);
                    }
                });
            }
        }

        public void B(final int i, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: n6.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) h6.q0.i(this.a.b)).onAudioUnderrun(i, j, j2);
                    }
                });
            }
        }

        public void o(final Exception exc) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: n6.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) h6.q0.i(this.a.b)).onAudioCodecError(exc);
                    }
                });
            }
        }

        public void p(final androidx.media3.exoplayer.b bVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: n6.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) h6.q0.i(this.a.b)).j(bVar);
                    }
                });
            }
        }

        public void q(final int i) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: n6.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) h6.q0.i(this.a.b)).onAudioSessionIdChanged(i);
                    }
                });
            }
        }

        public void r(final Exception exc) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: n6.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) h6.q0.i(this.a.b)).onAudioSinkError(exc);
                    }
                });
            }
        }

        public void s(final v.a aVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: n6.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) h6.q0.i(this.a.b)).b(aVar);
                    }
                });
            }
        }

        public void t(final v.a aVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: n6.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) h6.q0.i(this.a.b)).a(aVar);
                    }
                });
            }
        }

        public void u(final String str, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: n6.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) h6.q0.i(this.a.b)).onAudioDecoderInitialized(str, j, j2);
                    }
                });
            }
        }

        public void v(final String str) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: n6.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) h6.q0.i(this.a.b)).onAudioDecoderReleased(str);
                    }
                });
            }
        }

        public void w(final l6.c cVar) {
            cVar.c();
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: n6.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        u.a.d(this.a, cVar);
                    }
                });
            }
        }

        public void x(final l6.c cVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: n6.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) h6.q0.i(this.a.b)).d(cVar);
                    }
                });
            }
        }

        public void y(final androidx.media3.common.a aVar, final l6.d dVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: n6.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) h6.q0.i(this.a.b)).c(aVar, dVar);
                    }
                });
            }
        }

        public void z(final long j) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: n6.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((u) h6.q0.i(this.a.b)).onAudioPositionAdvancing(j);
                    }
                });
            }
        }
    }

    default void a(v.a aVar) {
    }

    default void b(v.a aVar) {
    }

    default void c(androidx.media3.common.a aVar, l6.d dVar) {
    }

    default void d(l6.c cVar) {
    }

    default void e(l6.c cVar) {
    }

    default void j(androidx.media3.exoplayer.b bVar) {
    }

    default void onAudioCodecError(Exception exc) {
    }

    default void onAudioDecoderInitialized(String str, long j, long j2) {
    }

    default void onAudioDecoderReleased(String str) {
    }

    default void onAudioPositionAdvancing(long j) {
    }

    default void onAudioSessionIdChanged(int i) {
    }

    default void onAudioSinkError(Exception exc) {
    }

    default void onAudioUnderrun(int i, long j, long j2) {
    }

    default void onSkipSilenceEnabledChanged(boolean z) {
    }
}
