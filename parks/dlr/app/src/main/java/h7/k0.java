package h7;

import android.os.Handler;
import android.os.SystemClock;
import e6.m0;
import h6.q0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface k0 {

    public static final class a {
        private final Handler a;
        private final k0 b;

        public a(Handler handler, k0 k0Var) {
            this.a = k0Var != null ? (Handler) com.google.common.base.s.s(handler) : null;
            this.b = k0Var;
        }

        public static /* synthetic */ void d(a aVar, l6.c cVar) {
            aVar.getClass();
            cVar.c();
            ((k0) q0.i(aVar.b)).h(cVar);
        }

        public void l(final String str, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h7.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) q0.i(this.a.b)).onVideoDecoderInitialized(str, j, j2);
                    }
                });
            }
        }

        public void m(final String str) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h7.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) q0.i(this.a.b)).onVideoDecoderReleased(str);
                    }
                });
            }
        }

        public void n(final l6.c cVar) {
            cVar.c();
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h7.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        k0.a.d(this.a, cVar);
                    }
                });
            }
        }

        public void o(final int i, final long j) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h7.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) q0.i(this.a.b)).onDroppedFrames(i, j);
                    }
                });
            }
        }

        public void p(final l6.c cVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h7.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) q0.i(this.a.b)).f(cVar);
                    }
                });
            }
        }

        public void q(final androidx.media3.common.a aVar, final l6.d dVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h7.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) q0.i(this.a.b)).g(aVar, dVar);
                    }
                });
            }
        }

        public void r(final Object obj) {
            if (this.a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.a.post(new Runnable() { // from class: h7.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) q0.i(this.a.b)).onRenderedFirstFrame(obj, jElapsedRealtime);
                    }
                });
            }
        }

        public void s(final long j, final int i) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h7.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) q0.i(this.a.b)).onVideoFrameProcessingOffset(j, i);
                    }
                });
            }
        }

        public void t(final Exception exc) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h7.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) q0.i(this.a.b)).onVideoCodecError(exc);
                    }
                });
            }
        }

        public void u(final androidx.media3.exoplayer.b bVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h7.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) q0.i(this.a.b)).i(bVar);
                    }
                });
            }
        }

        public void v(final m0 m0Var) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: h7.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) q0.i(this.a.b)).onVideoSizeChanged(m0Var);
                    }
                });
            }
        }
    }

    default void f(l6.c cVar) {
    }

    default void g(androidx.media3.common.a aVar, l6.d dVar) {
    }

    default void h(l6.c cVar) {
    }

    default void i(androidx.media3.exoplayer.b bVar) {
    }

    default void onDroppedFrames(int i, long j) {
    }

    default void onRenderedFirstFrame(Object obj, long j) {
    }

    default void onVideoCodecError(Exception exc) {
    }

    default void onVideoDecoderInitialized(String str, long j, long j2) {
    }

    default void onVideoDecoderReleased(String str) {
    }

    default void onVideoFrameProcessingOffset(long j, int i) {
    }

    default void onVideoSizeChanged(m0 m0Var) {
    }
}
