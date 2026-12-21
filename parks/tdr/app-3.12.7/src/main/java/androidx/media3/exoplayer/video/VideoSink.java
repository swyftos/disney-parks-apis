package androidx.media3.exoplayer.video;

import J0.L;
import J0.n;
import J0.r;
import M0.x;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface VideoSink {

    public static final class VideoSinkException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f20727a;

        public VideoSinkException(Throwable th, r rVar) {
            super(th);
            this.f20727a = rVar;
        }
    }

    void N(float f10);

    void a();

    Surface b();

    void c(p016b1.h hVar);

    boolean d();

    boolean e();

    void f();

    long h(long j10, boolean z10);

    void i(long j10, long j11) throws VideoSinkException;

    boolean isInitialized();

    void j();

    void k(List<n> list);

    void l(Surface surface, x xVar);

    void m(long j10, long j11);

    boolean n();

    void o(int i10, r rVar);

    void p(boolean z10);

    void q();

    void r(r rVar) throws VideoSinkException;

    void t();

    void u();

    void w(boolean z10);

    void x(a aVar, Executor executor);

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20728a = new C0236a();

        void a(VideoSink videoSink);

        void b(VideoSink videoSink, L l10);

        void c(VideoSink videoSink);

        /* JADX INFO: renamed from: androidx.media3.exoplayer.video.VideoSink$a$a, reason: collision with other inner class name */
        class C0236a implements a {
            C0236a() {
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.a
            public void a(VideoSink videoSink) {
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.a
            public void c(VideoSink videoSink) {
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.a
            public void b(VideoSink videoSink, L l10) {
            }
        }
    }
}
