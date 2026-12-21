package androidx.media3.exoplayer.audio;

import J0.C0884c;
import J0.C0886e;
import J0.r;
import J0.y;
import J0.z;
import M0.C1466a;
import M0.C1471f;
import M0.G;
import M0.InterfaceC1468c;
import R0.u1;
import S0.B;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.C3267b;
import p042d1.C3268c;
import p042d1.C3280o;
import p042d1.F;
import p042d1.H;
import p267u5.AbstractC5173t;
import p267u5.Y;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class DefaultAudioSink implements AudioSink {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static boolean f19643n0 = false;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final Object f19644o0 = new Object();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static ExecutorService f19645p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static int f19646q0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private j f19647A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private C0884c f19648B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private i f19649C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private i f19650D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private z f19651E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f19652F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private ByteBuffer f19653G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f19654H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f19655I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f19656J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f19657K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private long f19658L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f19659M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f19660N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f19661O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private long f19662P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f19663Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private ByteBuffer f19664R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f19665S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private ByteBuffer f19666T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private byte[] f19667U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f19668V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f19669W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f19670X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f19671Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f19672Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19673a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f19674a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K0.a f19675b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f19676b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f19677c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private C0886e f19678c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.audio.h f19679d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private androidx.media3.exoplayer.audio.c f19680d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f19681e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f19682e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC5173t<AudioProcessor> f19683f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private long f19684f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AbstractC5173t<AudioProcessor> f19685g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private long f19686g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C1471f f19687h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f19688h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final androidx.media3.exoplayer.audio.g f19689i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f19690i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ArrayDeque<i> f19691j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Looper f19692j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f19693k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private long f19694k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f19695l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private long f19696l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private m f19697m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private Handler f19698m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final k<AudioSink.InitializationException> f19699n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final k<AudioSink.WriteException> f19700o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final e f19701p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f19702q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ExoPlayer.a f19703r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private u1 f19704s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private AudioSink.b f19705t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private g f19706u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private g f19707v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private androidx.media3.common.audio.a f19708w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private AudioTrack f19709x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private androidx.media3.exoplayer.audio.a f19710y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private androidx.media3.exoplayer.audio.b f19711z;

    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        private InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    private static final class b {
        public static void a(AudioTrack audioTrack, androidx.media3.exoplayer.audio.c cVar) {
            audioTrack.setPreferredDevice(cVar == null ? null : cVar.f19776a);
        }
    }

    private static final class c {
        public static void a(AudioTrack audioTrack, u1 u1Var) {
            LogSessionId logSessionIdA = u1Var.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionIdA);
        }
    }

    public interface d {
        androidx.media3.exoplayer.audio.d a(r rVar, C0884c c0884c);
    }

    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f19712a = new androidx.media3.exoplayer.audio.k.a().h();

        int a(int i10, int i11, int i12, int i13, int i14, int i15, double d10);
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f19713a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private K0.a f19715c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f19716d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f19717e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f19718f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private d f19720h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ExoPlayer.a f19721i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.media3.exoplayer.audio.a f19714b = androidx.media3.exoplayer.audio.a.f19752c;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private e f19719g = e.f19712a;

        public f(Context context) {
            this.f19713a = context;
        }

        public DefaultAudioSink i() {
            C1466a.g(!this.f19718f);
            this.f19718f = true;
            if (this.f19715c == null) {
                this.f19715c = new h(new AudioProcessor[0]);
            }
            if (this.f19720h == null) {
                this.f19720h = new androidx.media3.exoplayer.audio.i(this.f19713a);
            }
            return new DefaultAudioSink(this);
        }

        public f j(boolean z10) {
            this.f19717e = z10;
            return this;
        }

        public f k(boolean z10) {
            this.f19716d = z10;
            return this;
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f19722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f19723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19724c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f19725d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f19726e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f19727f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f19728g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f19729h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final androidx.media3.common.audio.a f19730i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f19731j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f19732k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f19733l;

        public g(r rVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, androidx.media3.common.audio.a aVar, boolean z10, boolean z11, boolean z12) {
            this.f19722a = rVar;
            this.f19723b = i10;
            this.f19724c = i11;
            this.f19725d = i12;
            this.f19726e = i13;
            this.f19727f = i14;
            this.f19728g = i15;
            this.f19729h = i16;
            this.f19730i = aVar;
            this.f19731j = z10;
            this.f19732k = z11;
            this.f19733l = z12;
        }

        private AudioTrack e(C0884c c0884c, int i10) {
            int i11 = G.f7399a;
            if (i11 >= 29) {
                return g(c0884c, i10);
            }
            return i11 >= 21 ? f(c0884c, i10) : h(c0884c, i10);
        }

        private AudioTrack f(C0884c c0884c, int i10) {
            return new AudioTrack(j(c0884c, this.f19733l), G.K(this.f19726e, this.f19727f, this.f19728g), this.f19729h, 1, i10);
        }

        private AudioTrack g(C0884c c0884c, int i10) {
            return new AudioTrack.Builder().setAudioAttributes(j(c0884c, this.f19733l)).setAudioFormat(G.K(this.f19726e, this.f19727f, this.f19728g)).setTransferMode(1).setBufferSizeInBytes(this.f19729h).setSessionId(i10).setOffloadedPlayback(this.f19724c == 1).build();
        }

        private AudioTrack h(C0884c c0884c, int i10) {
            int iJ0 = G.j0(c0884c.f3339c);
            return i10 == 0 ? new AudioTrack(iJ0, this.f19726e, this.f19727f, this.f19728g, this.f19729h, 1) : new AudioTrack(iJ0, this.f19726e, this.f19727f, this.f19728g, this.f19729h, 1, i10);
        }

        private static AudioAttributes j(C0884c c0884c, boolean z10) {
            return z10 ? k() : c0884c.a().f3343a;
        }

        private static AudioAttributes k() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        public AudioTrack a(C0884c c0884c, int i10) throws AudioSink.InitializationException {
            try {
                AudioTrack audioTrackE = e(c0884c, i10);
                int state = audioTrackE.getState();
                if (state == 1) {
                    return audioTrackE;
                }
                try {
                    audioTrackE.release();
                } catch (Exception unused) {
                }
                throw new AudioSink.InitializationException(state, this.f19726e, this.f19727f, this.f19729h, this.f19722a, m(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e10) {
                throw new AudioSink.InitializationException(0, this.f19726e, this.f19727f, this.f19729h, this.f19722a, m(), e10);
            }
        }

        public AudioSink.a b() {
            return new AudioSink.a(this.f19728g, this.f19726e, this.f19727f, this.f19733l, this.f19724c == 1, this.f19729h);
        }

        public boolean c(g gVar) {
            return gVar.f19724c == this.f19724c && gVar.f19728g == this.f19728g && gVar.f19726e == this.f19726e && gVar.f19727f == this.f19727f && gVar.f19725d == this.f19725d && gVar.f19731j == this.f19731j && gVar.f19732k == this.f19732k;
        }

        public g d(int i10) {
            return new g(this.f19722a, this.f19723b, this.f19724c, this.f19725d, this.f19726e, this.f19727f, this.f19728g, i10, this.f19730i, this.f19731j, this.f19732k, this.f19733l);
        }

        public long i(long j10) {
            return G.T0(j10, this.f19726e);
        }

        public long l(long j10) {
            return G.T0(j10, this.f19722a.f3440C);
        }

        public boolean m() {
            return this.f19724c == 1;
        }
    }

    public static class h implements K0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioProcessor[] f19734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final B f19735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.media3.common.audio.d f19736c;

        public h(AudioProcessor... audioProcessorArr) {
            this(audioProcessorArr, new B(), new androidx.media3.common.audio.d());
        }

        @Override // K0.a
        public long a(long j10) {
            return this.f19736c.a() ? this.f19736c.c(j10) : j10;
        }

        @Override // K0.a
        public AudioProcessor[] b() {
            return this.f19734a;
        }

        @Override // K0.a
        public z c(z zVar) {
            this.f19736c.j(zVar.f3780a);
            this.f19736c.i(zVar.f3781b);
            return zVar;
        }

        @Override // K0.a
        public long d() {
            return this.f19735b.v();
        }

        @Override // K0.a
        public boolean e(boolean z10) {
            this.f19735b.E(z10);
            return z10;
        }

        public h(AudioProcessor[] audioProcessorArr, B b10, androidx.media3.common.audio.d dVar) {
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.f19734a = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.f19735b = b10;
            this.f19736c = dVar;
            audioProcessorArr2[audioProcessorArr.length] = b10;
            audioProcessorArr2[audioProcessorArr.length + 1] = dVar;
        }
    }

    private static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z f19737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f19738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f19739c;

        private i(z zVar, long j10, long j11) {
            this.f19737a = zVar;
            this.f19738b = j10;
            this.f19739c = j11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f19740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.media3.exoplayer.audio.b f19741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AudioRouting.OnRoutingChangedListener f19742c = new AudioRouting.OnRoutingChangedListener() { // from class: androidx.media3.exoplayer.audio.j
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                this.f19839a.b(audioRouting);
            }
        };

        public j(AudioTrack audioTrack, androidx.media3.exoplayer.audio.b bVar) {
            this.f19740a = audioTrack;
            this.f19741b = bVar;
            audioTrack.addOnRoutingChangedListener(this.f19742c, new Handler(Looper.myLooper()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(AudioRouting audioRouting) {
            if (this.f19742c == null || audioRouting.getRoutedDevice() == null) {
                return;
            }
            this.f19741b.i(audioRouting.getRoutedDevice());
        }

        public void c() {
            this.f19740a.removeOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) C1466a.e(this.f19742c));
            this.f19742c = null;
        }
    }

    private static final class k<T extends Exception> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f19743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private T f19744b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f19745c;

        public k(long j10) {
            this.f19743a = j10;
        }

        public void a() {
            this.f19744b = null;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        public void b(T t10) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f19744b == null) {
                this.f19744b = t10;
                this.f19745c = this.f19743a + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f19745c) {
                T t11 = this.f19744b;
                if (t11 != t10) {
                    t11.addSuppressed(t10);
                }
                T t12 = this.f19744b;
                a();
                throw t12;
            }
        }
    }

    private final class l implements androidx.media3.exoplayer.audio.g.a {
        private l() {
        }

        @Override // androidx.media3.exoplayer.audio.g.a
        public void a(long j10) {
            if (DefaultAudioSink.this.f19705t != null) {
                DefaultAudioSink.this.f19705t.a(j10);
            }
        }

        @Override // androidx.media3.exoplayer.audio.g.a
        public void b(int i10, long j10) {
            if (DefaultAudioSink.this.f19705t != null) {
                DefaultAudioSink.this.f19705t.h(i10, j10, SystemClock.elapsedRealtime() - DefaultAudioSink.this.f19686g0);
            }
        }

        @Override // androidx.media3.exoplayer.audio.g.a
        public void c(long j10) {
            M0.m.h("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j10);
        }

        @Override // androidx.media3.exoplayer.audio.g.a
        public void d(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + DefaultAudioSink.this.W() + ", " + DefaultAudioSink.this.X();
            if (DefaultAudioSink.f19643n0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            M0.m.h("DefaultAudioSink", str);
        }

        @Override // androidx.media3.exoplayer.audio.g.a
        public void e(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + DefaultAudioSink.this.W() + ", " + DefaultAudioSink.this.X();
            if (DefaultAudioSink.f19643n0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            M0.m.h("DefaultAudioSink", str);
        }
    }

    private final class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f19747a = new Handler(Looper.myLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTrack.StreamEventCallback f19748b;

        class a extends AudioTrack.StreamEventCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ DefaultAudioSink f19750a;

            a(DefaultAudioSink defaultAudioSink) {
                this.f19750a = defaultAudioSink;
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onDataRequest(AudioTrack audioTrack, int i10) {
                if (audioTrack.equals(DefaultAudioSink.this.f19709x) && DefaultAudioSink.this.f19705t != null && DefaultAudioSink.this.f19672Z) {
                    DefaultAudioSink.this.f19705t.k();
                }
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onPresentationEnded(AudioTrack audioTrack) {
                if (audioTrack.equals(DefaultAudioSink.this.f19709x)) {
                    DefaultAudioSink.this.f19671Y = true;
                }
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onTearDown(AudioTrack audioTrack) {
                if (audioTrack.equals(DefaultAudioSink.this.f19709x) && DefaultAudioSink.this.f19705t != null && DefaultAudioSink.this.f19672Z) {
                    DefaultAudioSink.this.f19705t.k();
                }
            }
        }

        public m() {
            this.f19748b = new a(DefaultAudioSink.this);
        }

        public void a(AudioTrack audioTrack) {
            Handler handler = this.f19747a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new S0.z(handler), this.f19748b);
        }

        public void b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f19748b);
            this.f19747a.removeCallbacksAndMessages(null);
        }
    }

    public static /* synthetic */ void E(AudioTrack audioTrack, final AudioSink.b bVar, Handler handler, final AudioSink.a aVar, C1471f c1471f) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (bVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: S0.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.d(aVar);
                    }
                });
            }
            c1471f.e();
            synchronized (f19644o0) {
                try {
                    int i10 = f19646q0 - 1;
                    f19646q0 = i10;
                    if (i10 == 0) {
                        f19645p0.shutdown();
                        f19645p0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (bVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: S0.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.d(aVar);
                    }
                });
            }
            c1471f.e();
            synchronized (f19644o0) {
                try {
                    int i11 = f19646q0 - 1;
                    f19646q0 = i11;
                    if (i11 == 0) {
                        f19645p0.shutdown();
                        f19645p0 = null;
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    private void O(long j10) {
        z zVarC;
        if (u0()) {
            zVarC = z.f3777d;
        } else {
            zVarC = s0() ? this.f19675b.c(this.f19651E) : z.f3777d;
            this.f19651E = zVarC;
        }
        z zVar = zVarC;
        this.f19652F = s0() ? this.f19675b.e(this.f19652F) : false;
        this.f19691j.add(new i(zVar, Math.max(0L, j10), this.f19707v.i(X())));
        r0();
        AudioSink.b bVar = this.f19705t;
        if (bVar != null) {
            bVar.e(this.f19652F);
        }
    }

    private long P(long j10) {
        while (!this.f19691j.isEmpty() && j10 >= this.f19691j.getFirst().f19739c) {
            this.f19650D = this.f19691j.remove();
        }
        long j11 = j10 - this.f19650D.f19739c;
        if (this.f19691j.isEmpty()) {
            return this.f19650D.f19738b + this.f19675b.a(j11);
        }
        i first = this.f19691j.getFirst();
        return first.f19738b - G.b0(first.f19739c - j10, this.f19650D.f19737a.f3780a);
    }

    private long Q(long j10) {
        long jD = this.f19675b.d();
        long jI = j10 + this.f19707v.i(jD);
        long j11 = this.f19694k0;
        if (jD > j11) {
            long jI2 = this.f19707v.i(jD - j11);
            this.f19694k0 = jD;
            Y(jI2);
        }
        return jI;
    }

    private AudioTrack R(g gVar) throws AudioSink.InitializationException {
        try {
            AudioTrack audioTrackA = gVar.a(this.f19648B, this.f19676b0);
            ExoPlayer.a aVar = this.f19703r;
            if (aVar == null) {
                return audioTrackA;
            }
            aVar.C(c0(audioTrackA));
            return audioTrackA;
        } catch (AudioSink.InitializationException e10) {
            AudioSink.b bVar = this.f19705t;
            if (bVar != null) {
                bVar.f(e10);
            }
            throw e10;
        }
    }

    private AudioTrack S() throws AudioSink.InitializationException {
        try {
            return R((g) C1466a.e(this.f19707v));
        } catch (AudioSink.InitializationException e10) {
            g gVar = this.f19707v;
            if (gVar.f19729h > 1000000) {
                g gVarD = gVar.d(1000000);
                try {
                    AudioTrack audioTrackR = R(gVarD);
                    this.f19707v = gVarD;
                    return audioTrackR;
                } catch (AudioSink.InitializationException e11) {
                    e10.addSuppressed(e11);
                    d0();
                    throw e10;
                }
            }
            d0();
            throw e10;
        }
    }

    private boolean T() throws Exception {
        ByteBuffer byteBuffer;
        if (this.f19708w.f()) {
            this.f19708w.h();
            i0(Long.MIN_VALUE);
            return this.f19708w.e() && ((byteBuffer = this.f19666T) == null || !byteBuffer.hasRemaining());
        }
        ByteBuffer byteBuffer2 = this.f19666T;
        if (byteBuffer2 == null) {
            return true;
        }
        v0(byteBuffer2, Long.MIN_VALUE);
        return this.f19666T == null;
    }

    private static int U(int i10, int i11, int i12) {
        int minBufferSize = AudioTrack.getMinBufferSize(i10, i11, i12);
        C1466a.g(minBufferSize != -2);
        return minBufferSize;
    }

    private static int V(int i10, ByteBuffer byteBuffer) {
        if (i10 == 20) {
            return H.h(byteBuffer);
        }
        if (i10 != 30) {
            switch (i10) {
                case 5:
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    break;
                case 9:
                    int iM = F.m(G.N(byteBuffer, byteBuffer.position()));
                    if (iM != -1) {
                        return iM;
                    }
                    throw new IllegalArgumentException();
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i10) {
                        case 14:
                            int iB = C3267b.b(byteBuffer);
                            if (iB == -1) {
                                return 0;
                            }
                            return C3267b.i(byteBuffer, iB) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            return C3268c.c(byteBuffer);
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException("Unexpected audio encoding: " + i10);
                    }
                    break;
            }
            return C3267b.e(byteBuffer);
        }
        return C3280o.f(byteBuffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long W() {
        g gVar = this.f19707v;
        return gVar.f19724c == 0 ? this.f19655I / ((long) gVar.f19723b) : this.f19656J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long X() {
        g gVar = this.f19707v;
        return gVar.f19724c == 0 ? G.k(this.f19657K, gVar.f19725d) : this.f19658L;
    }

    private void Y(long j10) {
        this.f19696l0 += j10;
        if (this.f19698m0 == null) {
            this.f19698m0 = new Handler(Looper.myLooper());
        }
        this.f19698m0.removeCallbacksAndMessages(null);
        this.f19698m0.postDelayed(new Runnable() { // from class: S0.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f11036a.e0();
            }
        }, 100L);
    }

    private boolean Z() throws AudioSink.InitializationException {
        androidx.media3.exoplayer.audio.b bVar;
        u1 u1Var;
        if (!this.f19687h.d()) {
            return false;
        }
        AudioTrack audioTrackS = S();
        this.f19709x = audioTrackS;
        if (c0(audioTrackS)) {
            j0(this.f19709x);
            g gVar = this.f19707v;
            if (gVar.f19732k) {
                AudioTrack audioTrack = this.f19709x;
                r rVar = gVar.f19722a;
                audioTrack.setOffloadDelayPadding(rVar.f3442E, rVar.f3443F);
            }
        }
        int i10 = G.f7399a;
        if (i10 >= 31 && (u1Var = this.f19704s) != null) {
            c.a(this.f19709x, u1Var);
        }
        this.f19676b0 = this.f19709x.getAudioSessionId();
        androidx.media3.exoplayer.audio.g gVar2 = this.f19689i;
        AudioTrack audioTrack2 = this.f19709x;
        g gVar3 = this.f19707v;
        gVar2.s(audioTrack2, gVar3.f19724c == 2, gVar3.f19728g, gVar3.f19725d, gVar3.f19729h);
        o0();
        int i11 = this.f19678c0.f3349a;
        if (i11 != 0) {
            this.f19709x.attachAuxEffect(i11);
            this.f19709x.setAuxEffectSendLevel(this.f19678c0.f3350b);
        }
        androidx.media3.exoplayer.audio.c cVar = this.f19680d0;
        if (cVar != null && i10 >= 23) {
            b.a(this.f19709x, cVar);
            androidx.media3.exoplayer.audio.b bVar2 = this.f19711z;
            if (bVar2 != null) {
                bVar2.i(this.f19680d0.f19776a);
            }
        }
        if (i10 >= 24 && (bVar = this.f19711z) != null) {
            this.f19647A = new j(this.f19709x, bVar);
        }
        this.f19661O = true;
        AudioSink.b bVar3 = this.f19705t;
        if (bVar3 != null) {
            bVar3.b(this.f19707v.b());
        }
        return true;
    }

    private static boolean a0(int i10) {
        return (G.f7399a >= 24 && i10 == -6) || i10 == -32;
    }

    private boolean b0() {
        return this.f19709x != null;
    }

    private static boolean c0(AudioTrack audioTrack) {
        return G.f7399a >= 29 && audioTrack.isOffloadedPlayback();
    }

    private void d0() {
        if (this.f19707v.m()) {
            this.f19688h0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0() {
        if (this.f19696l0 >= 300000) {
            this.f19705t.c();
            this.f19696l0 = 0L;
        }
    }

    private void f0() {
        if (this.f19711z != null || this.f19673a == null) {
            return;
        }
        this.f19692j0 = Looper.myLooper();
        androidx.media3.exoplayer.audio.b bVar = new androidx.media3.exoplayer.audio.b(this.f19673a, new androidx.media3.exoplayer.audio.b.f() { // from class: S0.v
            @Override // androidx.media3.exoplayer.audio.b.f
            public final void a(androidx.media3.exoplayer.audio.a aVar) {
                this.f11037a.g0(aVar);
            }
        }, this.f19648B, this.f19680d0);
        this.f19711z = bVar;
        this.f19710y = bVar.g();
    }

    private void h0() {
        if (this.f19670X) {
            return;
        }
        this.f19670X = true;
        this.f19689i.g(X());
        if (c0(this.f19709x)) {
            this.f19671Y = false;
        }
        this.f19709x.stop();
        this.f19654H = 0;
    }

    private void i0(long j10) throws Exception {
        ByteBuffer byteBufferD;
        if (!this.f19708w.f()) {
            ByteBuffer byteBuffer = this.f19664R;
            if (byteBuffer == null) {
                byteBuffer = AudioProcessor.f19197a;
            }
            v0(byteBuffer, j10);
            return;
        }
        while (!this.f19708w.e()) {
            do {
                byteBufferD = this.f19708w.d();
                if (byteBufferD.hasRemaining()) {
                    v0(byteBufferD, j10);
                } else {
                    ByteBuffer byteBuffer2 = this.f19664R;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f19708w.i(this.f19664R);
                    }
                }
            } while (!byteBufferD.hasRemaining());
            return;
        }
    }

    private void j0(AudioTrack audioTrack) {
        if (this.f19697m == null) {
            this.f19697m = new m();
        }
        this.f19697m.a(audioTrack);
    }

    private static void k0(final AudioTrack audioTrack, final C1471f c1471f, final AudioSink.b bVar, final AudioSink.a aVar) {
        c1471f.c();
        final Handler handler = new Handler(Looper.myLooper());
        synchronized (f19644o0) {
            try {
                if (f19645p0 == null) {
                    f19645p0 = G.M0("ExoPlayer:AudioTrackReleaseThread");
                }
                f19646q0++;
                f19645p0.execute(new Runnable() { // from class: S0.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultAudioSink.E(audioTrack, bVar, handler, aVar, c1471f);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void l0() {
        this.f19655I = 0L;
        this.f19656J = 0L;
        this.f19657K = 0L;
        this.f19658L = 0L;
        this.f19690i0 = false;
        this.f19659M = 0;
        this.f19650D = new i(this.f19651E, 0L, 0L);
        this.f19662P = 0L;
        this.f19649C = null;
        this.f19691j.clear();
        this.f19664R = null;
        this.f19665S = 0;
        this.f19666T = null;
        this.f19670X = false;
        this.f19669W = false;
        this.f19671Y = false;
        this.f19653G = null;
        this.f19654H = 0;
        this.f19681e.o();
        r0();
    }

    private void m0(z zVar) {
        i iVar = new i(zVar, -9223372036854775807L, -9223372036854775807L);
        if (b0()) {
            this.f19649C = iVar;
        } else {
            this.f19650D = iVar;
        }
    }

    private void n0() {
        if (b0()) {
            try {
                this.f19709x.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.f19651E.f3780a).setPitch(this.f19651E.f3781b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e10) {
                M0.m.i("DefaultAudioSink", "Failed to set playback params", e10);
            }
            z zVar = new z(this.f19709x.getPlaybackParams().getSpeed(), this.f19709x.getPlaybackParams().getPitch());
            this.f19651E = zVar;
            this.f19689i.t(zVar.f3780a);
        }
    }

    private void o0() {
        if (b0()) {
            if (G.f7399a >= 21) {
                p0(this.f19709x, this.f19663Q);
            } else {
                q0(this.f19709x, this.f19663Q);
            }
        }
    }

    private static void p0(AudioTrack audioTrack, float f10) {
        audioTrack.setVolume(f10);
    }

    private static void q0(AudioTrack audioTrack, float f10) {
        audioTrack.setStereoVolume(f10, f10);
    }

    private void r0() {
        androidx.media3.common.audio.a aVar = this.f19707v.f19730i;
        this.f19708w = aVar;
        aVar.b();
    }

    private boolean s0() {
        if (this.f19682e0) {
            return false;
        }
        g gVar = this.f19707v;
        return gVar.f19724c == 0 && !t0(gVar.f19722a.f3441D);
    }

    private boolean t0(int i10) {
        return this.f19677c && G.B0(i10);
    }

    private boolean u0() {
        g gVar = this.f19707v;
        return gVar != null && gVar.f19731j && G.f7399a >= 23;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c6  */
    private void v0(ByteBuffer byteBuffer, long j10) throws Exception {
        DefaultAudioSink defaultAudioSink;
        ByteBuffer byteBuffer2;
        int iW0;
        AudioSink.b bVar;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer3 = this.f19666T;
            boolean z10 = true;
            if (byteBuffer3 != null) {
                C1466a.a(byteBuffer3 == byteBuffer);
            } else {
                this.f19666T = byteBuffer;
                if (G.f7399a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.f19667U;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.f19667U = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.f19667U, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.f19668V = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (G.f7399a < 21) {
                int iC = this.f19689i.c(this.f19657K);
                if (iC > 0) {
                    iW0 = this.f19709x.write(this.f19667U, this.f19668V, Math.min(iRemaining2, iC));
                    if (iW0 > 0) {
                        this.f19668V += iW0;
                        byteBuffer.position(byteBuffer.position() + iW0);
                    }
                } else {
                    iW0 = 0;
                }
                defaultAudioSink = this;
                byteBuffer2 = byteBuffer;
            } else if (this.f19682e0) {
                C1466a.g(j10 != -9223372036854775807L);
                if (j10 == Long.MIN_VALUE) {
                    j10 = this.f19684f0;
                } else {
                    this.f19684f0 = j10;
                }
                defaultAudioSink = this;
                byteBuffer2 = byteBuffer;
                iW0 = defaultAudioSink.x0(this.f19709x, byteBuffer2, iRemaining2, j10);
            } else {
                defaultAudioSink = this;
                byteBuffer2 = byteBuffer;
                iW0 = w0(defaultAudioSink.f19709x, byteBuffer2, iRemaining2);
            }
            defaultAudioSink.f19686g0 = SystemClock.elapsedRealtime();
            if (iW0 < 0) {
                if (!a0(iW0)) {
                    z10 = false;
                } else if (defaultAudioSink.X() <= 0) {
                    if (c0(defaultAudioSink.f19709x)) {
                        defaultAudioSink.d0();
                    } else {
                        z10 = false;
                    }
                }
                AudioSink.WriteException writeException = new AudioSink.WriteException(iW0, defaultAudioSink.f19707v.f19722a, z10);
                AudioSink.b bVar2 = defaultAudioSink.f19705t;
                if (bVar2 != null) {
                    bVar2.f(writeException);
                }
                if (writeException.f19635b) {
                    defaultAudioSink.f19710y = androidx.media3.exoplayer.audio.a.f19752c;
                    throw writeException;
                }
                defaultAudioSink.f19700o.b(writeException);
                return;
            }
            defaultAudioSink.f19700o.a();
            if (c0(defaultAudioSink.f19709x)) {
                if (defaultAudioSink.f19658L > 0) {
                    defaultAudioSink.f19690i0 = false;
                }
                if (defaultAudioSink.f19672Z && (bVar = defaultAudioSink.f19705t) != null && iW0 < iRemaining2 && !defaultAudioSink.f19690i0) {
                    bVar.g();
                }
            }
            int i10 = defaultAudioSink.f19707v.f19724c;
            if (i10 == 0) {
                defaultAudioSink.f19657K += (long) iW0;
            }
            if (iW0 == iRemaining2) {
                if (i10 != 0) {
                    C1466a.g(byteBuffer2 == defaultAudioSink.f19664R);
                    defaultAudioSink.f19658L += ((long) defaultAudioSink.f19659M) * ((long) defaultAudioSink.f19665S);
                }
                defaultAudioSink.f19666T = null;
            }
        }
    }

    private static int w0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10) {
        return audioTrack.write(byteBuffer, i10, 1);
    }

    private int x0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10, long j10) {
        if (G.f7399a >= 26) {
            return audioTrack.write(byteBuffer, i10, 1, j10 * 1000);
        }
        if (this.f19653G == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f19653G = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f19653G.putInt(1431633921);
        }
        if (this.f19654H == 0) {
            this.f19653G.putInt(4, i10);
            this.f19653G.putLong(8, j10 * 1000);
            this.f19653G.position(0);
            this.f19654H = i10;
        }
        int iRemaining = this.f19653G.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f19653G, iRemaining, 1);
            if (iWrite < 0) {
                this.f19654H = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iW0 = w0(audioTrack, byteBuffer, i10);
        if (iW0 < 0) {
            this.f19654H = 0;
            return iW0;
        }
        this.f19654H -= iW0;
        return iW0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void A() {
        C1466a.g(G.f7399a >= 21);
        C1466a.g(this.f19674a0);
        if (this.f19682e0) {
            return;
        }
        this.f19682e0 = true;
        flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void B(boolean z10) {
        this.f19652F = z10;
        m0(u0() ? z.f3777d : this.f19651E);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void C(u1 u1Var) {
        this.f19704s = u1Var;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public int D(r rVar) {
        f0();
        if (!"audio/raw".equals(rVar.f3463n)) {
            return this.f19710y.k(rVar, this.f19648B) ? 2 : 0;
        }
        if (G.C0(rVar.f3441D)) {
            int i10 = rVar.f3441D;
            return (i10 == 2 || (this.f19677c && i10 == 4)) ? 2 : 1;
        }
        M0.m.h("DefaultAudioSink", "Invalid PCM encoding: " + rVar.f3441D);
        return 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void a() {
        androidx.media3.exoplayer.audio.b bVar = this.f19711z;
        if (bVar != null) {
            bVar.j();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void b() {
        flush();
        Y<AudioProcessor> it = this.f19683f.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        Y<AudioProcessor> it2 = this.f19685g.iterator();
        while (it2.hasNext()) {
            it2.next().b();
        }
        androidx.media3.common.audio.a aVar = this.f19708w;
        if (aVar != null) {
            aVar.j();
        }
        this.f19672Z = false;
        this.f19688h0 = false;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean c(r rVar) {
        return D(rVar) != 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean d() {
        if (b0()) {
            return this.f19669W && !f();
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void e(AudioDeviceInfo audioDeviceInfo) {
        this.f19680d0 = audioDeviceInfo == null ? null : new androidx.media3.exoplayer.audio.c(audioDeviceInfo);
        androidx.media3.exoplayer.audio.b bVar = this.f19711z;
        if (bVar != null) {
            bVar.i(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.f19709x;
        if (audioTrack != null) {
            b.a(audioTrack, this.f19680d0);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean f() {
        if (b0()) {
            return !(G.f7399a >= 29 && this.f19709x.isOffloadedPlayback() && this.f19671Y) && this.f19689i.h(X());
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void flush() {
        j jVar;
        if (b0()) {
            l0();
            if (this.f19689i.i()) {
                this.f19709x.pause();
            }
            if (c0(this.f19709x)) {
                ((m) C1466a.e(this.f19697m)).b(this.f19709x);
            }
            int i10 = G.f7399a;
            if (i10 < 21 && !this.f19674a0) {
                this.f19676b0 = 0;
            }
            AudioSink.a aVarB = this.f19707v.b();
            g gVar = this.f19706u;
            if (gVar != null) {
                this.f19707v = gVar;
                this.f19706u = null;
            }
            this.f19689i.q();
            if (i10 >= 24 && (jVar = this.f19647A) != null) {
                jVar.c();
                this.f19647A = null;
            }
            k0(this.f19709x, this.f19687h, this.f19705t, aVarB);
            this.f19709x = null;
        }
        this.f19700o.a();
        this.f19699n.a();
        this.f19694k0 = 0L;
        this.f19696l0 = 0L;
        Handler handler = this.f19698m0;
        if (handler != null) {
            ((Handler) C1466a.e(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void g(int i10) {
        if (this.f19676b0 != i10) {
            this.f19676b0 = i10;
            this.f19674a0 = i10 != 0;
            flush();
        }
    }

    public void g0(androidx.media3.exoplayer.audio.a aVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f19692j0;
        if (looper == looperMyLooper) {
            if (aVar.equals(this.f19710y)) {
                return;
            }
            this.f19710y = aVar;
            AudioSink.b bVar = this.f19705t;
            if (bVar != null) {
                bVar.i();
                return;
            }
            return;
        }
        String name = looper == null ? "null" : looper.getThread().getName();
        throw new IllegalStateException("Current looper (" + (looperMyLooper != null ? looperMyLooper.getThread().getName() : "null") + ") is not the playback looper (" + name + ")");
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void h(AudioSink.b bVar) {
        this.f19705t = bVar;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void i(int i10) {
        C1466a.g(G.f7399a >= 29);
        this.f19695l = i10;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void j() {
        if (this.f19682e0) {
            this.f19682e0 = false;
            flush();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean k(ByteBuffer byteBuffer, long j10, int i10) throws Exception {
        ByteBuffer byteBuffer2 = this.f19664R;
        C1466a.a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f19706u != null) {
            if (!T()) {
                return false;
            }
            if (this.f19706u.c(this.f19707v)) {
                this.f19707v = this.f19706u;
                this.f19706u = null;
                AudioTrack audioTrack = this.f19709x;
                if (audioTrack != null && c0(audioTrack) && this.f19707v.f19732k) {
                    if (this.f19709x.getPlayState() == 3) {
                        this.f19709x.setOffloadEndOfStream();
                        this.f19689i.a();
                    }
                    AudioTrack audioTrack2 = this.f19709x;
                    r rVar = this.f19707v.f19722a;
                    audioTrack2.setOffloadDelayPadding(rVar.f3442E, rVar.f3443F);
                    this.f19690i0 = true;
                }
            } else {
                h0();
                if (f()) {
                    return false;
                }
                flush();
            }
            O(j10);
        }
        if (!b0()) {
            try {
                if (!Z()) {
                    return false;
                }
            } catch (AudioSink.InitializationException e10) {
                if (e10.f19630b) {
                    throw e10;
                }
                this.f19699n.b(e10);
                return false;
            }
        }
        this.f19699n.a();
        if (this.f19661O) {
            this.f19662P = Math.max(0L, j10);
            this.f19660N = false;
            this.f19661O = false;
            if (u0()) {
                n0();
            }
            O(j10);
            if (this.f19672Z) {
                y();
            }
        }
        if (!this.f19689i.k(X())) {
            return false;
        }
        if (this.f19664R == null) {
            C1466a.a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            g gVar = this.f19707v;
            if (gVar.f19724c != 0 && this.f19659M == 0) {
                int iV = V(gVar.f19728g, byteBuffer);
                this.f19659M = iV;
                if (iV == 0) {
                    return true;
                }
            }
            if (this.f19649C != null) {
                if (!T()) {
                    return false;
                }
                O(j10);
                this.f19649C = null;
            }
            long jL = this.f19662P + this.f19707v.l(W() - this.f19681e.n());
            if (!this.f19660N && Math.abs(jL - j10) > 200000) {
                AudioSink.b bVar = this.f19705t;
                if (bVar != null) {
                    bVar.f(new AudioSink.UnexpectedDiscontinuityException(j10, jL));
                }
                this.f19660N = true;
            }
            if (this.f19660N) {
                if (!T()) {
                    return false;
                }
                long j11 = j10 - jL;
                this.f19662P += j11;
                this.f19660N = false;
                O(j10);
                AudioSink.b bVar2 = this.f19705t;
                if (bVar2 != null && j11 != 0) {
                    bVar2.j();
                }
            }
            if (this.f19707v.f19724c == 0) {
                this.f19655I += (long) byteBuffer.remaining();
            } else {
                this.f19656J += ((long) this.f19659M) * ((long) i10);
            }
            this.f19664R = byteBuffer;
            this.f19665S = i10;
        }
        i0(j10);
        if (!this.f19664R.hasRemaining()) {
            this.f19664R = null;
            this.f19665S = 0;
            return true;
        }
        if (!this.f19689i.j(X())) {
            return false;
        }
        M0.m.h("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public androidx.media3.exoplayer.audio.d l(r rVar) {
        return this.f19688h0 ? androidx.media3.exoplayer.audio.d.f19777d : this.f19702q.a(rVar, this.f19648B);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void m() {
        this.f19672Z = false;
        if (b0()) {
            if (this.f19689i.p() || c0(this.f19709x)) {
                this.f19709x.pause();
            }
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void n(z zVar) {
        this.f19651E = new z(G.n(zVar.f3780a, 0.1f, 8.0f), G.n(zVar.f3781b, 0.1f, 8.0f));
        if (u0()) {
            n0();
        } else {
            m0(zVar);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void o(r rVar, int i10, int[] iArr) throws AudioSink.ConfigurationException {
        int i11;
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        int i14;
        androidx.media3.common.audio.a aVar;
        int i15;
        int i16;
        int iA;
        int[] iArr2;
        f0();
        int iF0 = -1;
        if ("audio/raw".equals(rVar.f3463n)) {
            C1466a.a(G.C0(rVar.f3441D));
            iF0 = G.f0(rVar.f3441D, rVar.f3439B);
            AbstractC5173t.a aVar2 = new AbstractC5173t.a();
            if (t0(rVar.f3441D)) {
                aVar2.j(this.f19685g);
            } else {
                aVar2.j(this.f19683f);
                aVar2.i(this.f19675b.b());
            }
            androidx.media3.common.audio.a aVar3 = new androidx.media3.common.audio.a(aVar2.k());
            if (aVar3.equals(this.f19708w)) {
                aVar3 = this.f19708w;
            }
            this.f19681e.p(rVar.f3442E, rVar.f3443F);
            if (G.f7399a < 21 && rVar.f3439B == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i17 = 0; i17 < 6; i17++) {
                    iArr2[i17] = i17;
                }
            } else {
                iArr2 = iArr;
            }
            this.f19679d.n(iArr2);
            try {
                AudioProcessor.a aVarA = aVar3.a(new AudioProcessor.a(rVar));
                int i18 = aVarA.f19202c;
                i11 = aVarA.f19200a;
                int iL = G.L(aVarA.f19201b);
                int iF1 = G.f0(i18, aVarA.f19201b);
                z10 = this.f19693k;
                i12 = 0;
                i13 = i18;
                i14 = iL;
                aVar = aVar3;
                i15 = iF1;
                z11 = false;
            } catch (AudioProcessor.UnhandledAudioFormatException e10) {
                throw new AudioSink.ConfigurationException(e10, rVar);
            }
        } else {
            androidx.media3.common.audio.a aVar4 = new androidx.media3.common.audio.a(AbstractC5173t.B());
            i11 = rVar.f3440C;
            androidx.media3.exoplayer.audio.d dVarL = this.f19695l != 0 ? l(rVar) : androidx.media3.exoplayer.audio.d.f19777d;
            if (this.f19695l == 0 || !dVarL.f19778a) {
                Pair<Integer, Integer> pairI = this.f19710y.i(rVar, this.f19648B);
                if (pairI == null) {
                    throw new AudioSink.ConfigurationException("Unable to configure passthrough for: " + rVar, rVar);
                }
                int iIntValue = ((Integer) pairI.first).intValue();
                int iIntValue2 = ((Integer) pairI.second).intValue();
                z10 = this.f19693k;
                i12 = 2;
                z11 = false;
                i13 = iIntValue;
                i14 = iIntValue2;
            } else {
                int iD = y.d((String) C1466a.e(rVar.f3463n), rVar.f3459j);
                int iL2 = G.L(rVar.f3439B);
                z11 = dVarL.f19779b;
                i13 = iD;
                i14 = iL2;
                z10 = true;
                i12 = 1;
            }
            aVar = aVar4;
            i15 = iF0;
        }
        if (i13 == 0) {
            throw new AudioSink.ConfigurationException("Invalid output encoding (mode=" + i12 + ") for: " + rVar, rVar);
        }
        if (i14 == 0) {
            throw new AudioSink.ConfigurationException("Invalid output channel config (mode=" + i12 + ") for: " + rVar, rVar);
        }
        int i19 = rVar.f3458i;
        if ("audio/vnd.dts.hd;profile=lbr".equals(rVar.f3463n) && i19 == -1) {
            i19 = 768000;
        }
        int i20 = i19;
        if (i10 != 0) {
            i16 = i11;
            iA = i10;
        } else {
            i16 = i11;
            iA = this.f19701p.a(U(i11, i14, i13), i13, i12, i15 != -1 ? i15 : 1, i16, i20, z10 ? 8.0d : 1.0d);
        }
        this.f19688h0 = false;
        g gVar = new g(rVar, iF0, i12, i15, i16, i14, i13, iA, aVar, z10, z11, this.f19682e0);
        if (b0()) {
            this.f19706u = gVar;
        } else {
            this.f19707v = gVar;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public z p() {
        return this.f19651E;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void q() throws AudioSink.WriteException {
        if (!this.f19669W && b0() && T()) {
            h0();
            this.f19669W = true;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void r(C0886e c0886e) {
        if (this.f19678c0.equals(c0886e)) {
            return;
        }
        int i10 = c0886e.f3349a;
        float f10 = c0886e.f3350b;
        AudioTrack audioTrack = this.f19709x;
        if (audioTrack != null) {
            if (this.f19678c0.f3349a != i10) {
                audioTrack.attachAuxEffect(i10);
            }
            if (i10 != 0) {
                this.f19709x.setAuxEffectSendLevel(f10);
            }
        }
        this.f19678c0 = c0886e;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void s(int i10, int i11) {
        g gVar;
        AudioTrack audioTrack = this.f19709x;
        if (audioTrack == null || !c0(audioTrack) || (gVar = this.f19707v) == null || !gVar.f19732k) {
            return;
        }
        this.f19709x.setOffloadDelayPadding(i10, i11);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void t(InterfaceC1468c interfaceC1468c) {
        this.f19689i.u(interfaceC1468c);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void u(C0884c c0884c) {
        if (this.f19648B.equals(c0884c)) {
            return;
        }
        this.f19648B = c0884c;
        if (this.f19682e0) {
            return;
        }
        androidx.media3.exoplayer.audio.b bVar = this.f19711z;
        if (bVar != null) {
            bVar.h(c0884c);
        }
        flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public long v(boolean z10) {
        if (!b0() || this.f19661O) {
            return Long.MIN_VALUE;
        }
        return Q(P(Math.min(this.f19689i.d(z10), this.f19707v.i(X()))));
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void x() {
        this.f19660N = true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void y() {
        this.f19672Z = true;
        if (b0()) {
            this.f19689i.v();
            this.f19709x.play();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void z(float f10) {
        if (this.f19663Q != f10) {
            this.f19663Q = f10;
            o0();
        }
    }

    @RequiresNonNull({"#1.audioProcessorChain"})
    private DefaultAudioSink(f fVar) {
        Context context = fVar.f19713a;
        this.f19673a = context;
        C0884c c0884c = C0884c.f3331g;
        this.f19648B = c0884c;
        this.f19710y = context != null ? androidx.media3.exoplayer.audio.a.e(context, c0884c, null) : fVar.f19714b;
        this.f19675b = fVar.f19715c;
        int i10 = G.f7399a;
        this.f19677c = i10 >= 21 && fVar.f19716d;
        this.f19693k = i10 >= 23 && fVar.f19717e;
        this.f19695l = 0;
        this.f19701p = fVar.f19719g;
        this.f19702q = (d) C1466a.e(fVar.f19720h);
        C1471f c1471f = new C1471f(InterfaceC1468c.f7416a);
        this.f19687h = c1471f;
        c1471f.e();
        this.f19689i = new androidx.media3.exoplayer.audio.g(new l());
        androidx.media3.exoplayer.audio.h hVar = new androidx.media3.exoplayer.audio.h();
        this.f19679d = hVar;
        n nVar = new n();
        this.f19681e = nVar;
        this.f19683f = AbstractC5173t.H(new androidx.media3.common.audio.e(), hVar, nVar);
        this.f19685g = AbstractC5173t.C(new androidx.media3.exoplayer.audio.m());
        this.f19663Q = 1.0f;
        this.f19676b0 = 0;
        this.f19678c0 = new C0886e(0, 0.0f);
        z zVar = z.f3777d;
        this.f19650D = new i(zVar, 0L, 0L);
        this.f19651E = zVar;
        this.f19652F = false;
        this.f19691j = new ArrayDeque<>();
        this.f19699n = new k<>(100L);
        this.f19700o = new k<>(100L);
        this.f19703r = fVar.f19721i;
    }
}
