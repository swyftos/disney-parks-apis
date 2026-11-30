package c7;

import android.os.Handler;
import android.os.SystemClock;
import x5.m0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface k0 {

    public static final class a {
        private final Handler a;
        private final k0 b;

        public a(Handler handler, k0 k0Var) {
            this.a = k0Var != null ? (Handler) com.google.common.base.p.s(handler) : null;
            this.b = k0Var;
        }

        public static /* synthetic */ void d(a aVar, f6.c cVar) {
            aVar.getClass();
            cVar.c();
            ((k0) t0.i(aVar.b)).onVideoDisabled(cVar);
        }

        public void l(final String str, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c7.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) t0.i(this.a.b)).onVideoDecoderInitialized(str, j, j2);
                    }
                });
            }
        }

        public void m(final String str) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c7.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) t0.i(this.a.b)).onVideoDecoderReleased(str);
                    }
                });
            }
        }

        public void n(final f6.c cVar) {
            cVar.c();
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c7.j0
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
                handler.post(new Runnable() { // from class: c7.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) t0.i(this.a.b)).onDroppedFrames(i, j);
                    }
                });
            }
        }

        public void p(final f6.c cVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c7.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) t0.i(this.a.b)).onVideoEnabled(cVar);
                    }
                });
            }
        }

        public void q(final androidx.media3.common.a aVar, final f6.d dVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c7.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) t0.i(this.a.b)).onVideoInputFormatChanged(aVar, dVar);
                    }
                });
            }
        }

        public void r(final Object obj) {
            if (this.a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.a.post(new Runnable() { // from class: c7.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) t0.i(this.a.b)).onRenderedFirstFrame(obj, jElapsedRealtime);
                    }
                });
            }
        }

        public void s(final long j, final int i) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c7.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) t0.i(this.a.b)).onVideoFrameProcessingOffset(j, i);
                    }
                });
            }
        }

        public void t(final Exception exc) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c7.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) t0.i(this.a.b)).onVideoCodecError(exc);
                    }
                });
            }
        }

        public void u(final androidx.media3.exoplayer.b bVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c7.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) t0.i(this.a.b)).onVideoCodecParametersChanged(bVar);
                    }
                });
            }
        }

        public void v(final m0 m0Var) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c7.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((k0) t0.i(this.a.b)).onVideoSizeChanged(m0Var);
                    }
                });
            }
        }
    }

    default void onDroppedFrames(int i, long j) {
    }

    default void onRenderedFirstFrame(Object obj, long j) {
    }

    default void onVideoCodecError(Exception exc) {
    }

    default void onVideoCodecParametersChanged(androidx.media3.exoplayer.b bVar) {
    }

    default void onVideoDecoderInitialized(String str, long j, long j2) {
    }

    default void onVideoDecoderReleased(String str) {
    }

    default void onVideoDisabled(f6.c cVar) {
    }

    default void onVideoEnabled(f6.c cVar) {
    }

    default void onVideoFrameProcessingOffset(long j, int i) {
    }

    default void onVideoInputFormatChanged(androidx.media3.common.a aVar, f6.d dVar) {
    }

    default void onVideoSizeChanged(m0 m0Var) {
    }
}
