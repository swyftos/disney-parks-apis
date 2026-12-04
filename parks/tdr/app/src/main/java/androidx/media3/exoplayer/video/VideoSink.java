package androidx.media3.exoplayer.video;

import K0.L;
import K0.n;
import K0.r;
import N0.x;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface VideoSink {

    public static final class VideoSinkException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f11375a;

        public VideoSinkException(Throwable th, r rVar) {
            super(th);
            this.f11375a = rVar;
        }
    }

    void N(float f5);

    void a();

    Surface b();

    void c(Surface surface, x xVar);

    boolean d();

    boolean e();

    void f();

    long g(long j5, boolean z4);

    void h();

    void i(long j5, long j6) throws VideoSinkException;

    boolean isInitialized();

    void j(List<n> list);

    void k(long j5, long j6);

    boolean l();

    void m(int i5, r rVar);

    void n(p013c1.h hVar);

    void o(boolean z4);

    void p(r rVar) throws VideoSinkException;

    void q();

    void t();

    void u();

    void w(boolean z4);

    void x(a aVar, Executor executor);

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11376a = new C0120a();

        void a(VideoSink videoSink);

        void b(VideoSink videoSink, L l5);

        void c(VideoSink videoSink);

        /* JADX INFO: renamed from: androidx.media3.exoplayer.video.VideoSink$a$a, reason: collision with other inner class name */
        class C0120a implements a {
            C0120a() {
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.a
            public void a(VideoSink videoSink) {
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.a
            public void c(VideoSink videoSink) {
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.a
            public void b(VideoSink videoSink, L l5) {
            }
        }
    }
}
