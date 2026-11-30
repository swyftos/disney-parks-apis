package x5;

import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import java.util.List;
import java.util.Objects;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public interface z {

    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f23423b = new a().e();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f23424c = t0.F0(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n f23425a;

        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final int[] f23426b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final n.b f23427a = new n.b();

            public a a(int i6) {
                this.f23427a.a(i6);
                return this;
            }

            public a b(b bVar) {
                this.f23427a.b(bVar.f23425a);
                return this;
            }

            public a c(int... iArr) {
                this.f23427a.c(iArr);
                return this;
            }

            public a d(int i6, boolean z6) {
                this.f23427a.d(i6, z6);
                return this;
            }

            public b e() {
                return new b(this.f23427a.e());
            }
        }

        public boolean b(int i6) {
            return this.f23425a.a(i6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f23425a.equals(((b) obj).f23425a);
            }
            return false;
        }

        public int hashCode() {
            return this.f23425a.hashCode();
        }

        private b(n nVar) {
            this.f23425a = nVar;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n f23428a;

        public c(n nVar) {
            this.f23428a = nVar;
        }

        public boolean a(int... iArr) {
            return this.f23428a.b(iArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f23428a.equals(((c) obj).f23428a);
            }
            return false;
        }

        public int hashCode() {
            return this.f23428a.hashCode();
        }
    }

    public interface d {
        default void onAudioAttributesChanged(x5.c cVar) {
        }

        default void onAudioSessionIdChanged(int i6) {
        }

        default void onAvailableCommandsChanged(b bVar) {
        }

        @Deprecated
        default void onCues(List<y5.a> list) {
        }

        default void onDeviceInfoChanged(k kVar) {
        }

        default void onDeviceVolumeChanged(int i6, boolean z6) {
        }

        default void onEvents(z zVar, c cVar) {
        }

        default void onIsLoadingChanged(boolean z6) {
        }

        default void onIsPlayingChanged(boolean z6) {
        }

        @Deprecated
        default void onLoadingChanged(boolean z6) {
        }

        default void onMaxSeekToPreviousPositionChanged(long j6) {
        }

        default void onMediaItemTransition(r rVar, int i6) {
        }

        default void onMediaMetadataChanged(t tVar) {
        }

        default void onMetadata(u uVar) {
        }

        default void onPlayWhenReadyChanged(boolean z6, int i6) {
        }

        default void onPlaybackParametersChanged(y yVar) {
        }

        default void onPlaybackStateChanged(int i6) {
        }

        default void onPlaybackSuppressionReasonChanged(int i6) {
        }

        default void onPlayerError(x xVar) {
        }

        default void onPlayerErrorChanged(x xVar) {
        }

        @Deprecated
        default void onPlayerStateChanged(boolean z6, int i6) {
        }

        default void onPlaylistMetadataChanged(t tVar) {
        }

        @Deprecated
        default void onPositionDiscontinuity(int i6) {
        }

        default void onRenderedFirstFrame() {
        }

        default void onRepeatModeChanged(int i6) {
        }

        default void onSeekBackIncrementChanged(long j6) {
        }

        default void onSeekForwardIncrementChanged(long j6) {
        }

        default void onShuffleModeEnabledChanged(boolean z6) {
        }

        default void onSkipSilenceEnabledChanged(boolean z6) {
        }

        default void onSurfaceSizeChanged(int i6, int i7) {
        }

        default void onTimelineChanged(d0 d0Var, int i6) {
        }

        default void onTrackSelectionParametersChanged(g0 g0Var) {
        }

        default void onTracksChanged(h0 h0Var) {
        }

        default void onVideoSizeChanged(m0 m0Var) {
        }

        default void onVolumeChanged(float f6) {
        }

        default void onCues(y5.c cVar) {
        }

        default void onPositionDiscontinuity(e eVar, e eVar2, int i6) {
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final String f23429k = t0.F0(0);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f23430l = t0.F0(1);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final String f23431m = t0.F0(2);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String f23432n = t0.F0(3);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String f23433o = t0.F0(4);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f23434p = t0.F0(5);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f23435q = t0.F0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f23436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public final int f23437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f23438c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final r f23439d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f23440e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f23441f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f23442g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f23443h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f23444i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f23445j;

        public e(Object obj, int i6, r rVar, Object obj2, int i7, long j6, long j7, int i8, int i9) {
            com.google.common.base.p.d(i6 >= 0);
            com.google.common.base.p.d(i7 >= 0);
            this.f23436a = obj;
            this.f23437b = i6;
            this.f23438c = i6;
            this.f23439d = rVar;
            this.f23440e = obj2;
            this.f23441f = i7;
            this.f23442g = j6;
            this.f23443h = j7;
            this.f23444i = i8;
            this.f23445j = i9;
        }

        public boolean a(e eVar) {
            return this.f23438c == eVar.f23438c && this.f23441f == eVar.f23441f && this.f23442g == eVar.f23442g && this.f23443h == eVar.f23443h && this.f23444i == eVar.f23444i && this.f23445j == eVar.f23445j && Objects.equals(this.f23439d, eVar.f23439d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (a(eVar) && Objects.equals(this.f23436a, eVar.f23436a) && Objects.equals(this.f23440e, eVar.f23440e)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.f23436a, Integer.valueOf(this.f23438c), this.f23439d, this.f23440e, Integer.valueOf(this.f23441f), Long.valueOf(this.f23442g), Long.valueOf(this.f23443h), Integer.valueOf(this.f23444i), Integer.valueOf(this.f23445j));
        }

        public String toString() {
            String str = "mediaItem=" + this.f23438c + ", period=" + this.f23441f + ", pos=" + this.f23442g;
            if (this.f23444i == -1) {
                return str;
            }
            return str + ", contentPos=" + this.f23443h + ", adGroup=" + this.f23444i + ", ad=" + this.f23445j;
        }
    }

    long A();

    boolean B();

    int D();

    long E();

    void F();

    boolean G();

    int H();

    void I();

    void J(d dVar);

    @Deprecated
    int K();

    void L();

    void M(boolean z6);

    y5.c P();

    void Q(r rVar);

    boolean R();

    int S();

    d0 T();

    Looper U();

    void V();

    void W(TextureView textureView);

    void Y(int i6, long j6);

    b Z();

    x a();

    m0 a0();

    void b(y yVar);

    float b0();

    y c();

    boolean c0();

    void d(float f6);

    void d0(g0 g0Var);

    void e0(d dVar);

    void f();

    void f0();

    void g(Surface surface);

    long g0();

    long getBufferedPosition();

    long getCurrentPosition();

    long getDuration();

    boolean h();

    long i();

    int i0();

    boolean isPlaying();

    int j0();

    void k(List<r> list, boolean z6);

    void k0(int i6);

    void l(SurfaceView surfaceView);

    void l0(SurfaceView surfaceView);

    h0 m();

    boolean n();

    boolean n0();

    int o();

    void o0();

    boolean p(int i6);

    t p0();

    void pause();

    void play();

    g0 q();

    long q0();

    boolean r();

    void s(boolean z6);

    void seekTo(long j6);

    void stop();

    long u();

    long v();

    int w();

    void x(TextureView textureView);

    void y(x5.c cVar, boolean z6);

    int z();
}
