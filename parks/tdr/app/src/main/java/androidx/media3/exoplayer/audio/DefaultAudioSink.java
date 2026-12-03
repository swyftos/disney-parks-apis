package androidx.media3.exoplayer.audio;

import K0.C0396c;
import K0.C0398e;
import K0.r;
import K0.y;
import K0.z;
import N0.C0574a;
import N0.C0579f;
import N0.G;
import N0.InterfaceC0576c;
import S0.u1;
import T0.B;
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
import p023e1.C1147b;
import p023e1.C1148c;
import p023e1.C1160o;
import p023e1.F;
import p023e1.H;
import v5.Y;
import v5.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class DefaultAudioSink implements AudioSink {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static boolean f10291n0 = false;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final Object f10292o0 = new Object();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static ExecutorService f10293p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static int f10294q0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private j f10295A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private C0396c f10296B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private i f10297C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private i f10298D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private z f10299E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f10300F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private ByteBuffer f10301G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f10302H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f10303I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f10304J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f10305K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private long f10306L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f10307M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f10308N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f10309O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private long f10310P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f10311Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private ByteBuffer f10312R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f10313S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private ByteBuffer f10314T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private byte[] f10315U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f10316V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f10317W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f10318X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f10319Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f10320Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10321a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f10322a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L0.a f10323b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f10324b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10325c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private C0398e f10326c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.audio.h f10327d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private androidx.media3.exoplayer.audio.c f10328d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f10329e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f10330e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t<AudioProcessor> f10331f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private long f10332f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t<AudioProcessor> f10333g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private long f10334g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C0579f f10335h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f10336h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final androidx.media3.exoplayer.audio.g f10337i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f10338i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ArrayDeque<i> f10339j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Looper f10340j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f10341k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private long f10342k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f10343l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private long f10344l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private m f10345m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private Handler f10346m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final k<AudioSink.InitializationException> f10347n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final k<AudioSink.WriteException> f10348o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final e f10349p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f10350q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ExoPlayer.a f10351r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private u1 f10352s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private AudioSink.b f10353t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private g f10354u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private g f10355v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private androidx.media3.common.audio.a f10356w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private AudioTrack f10357x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private androidx.media3.exoplayer.audio.a f10358y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private androidx.media3.exoplayer.audio.b f10359z;

    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        private InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    private static final class b {
        public static void a(AudioTrack audioTrack, androidx.media3.exoplayer.audio.c cVar) {
            audioTrack.setPreferredDevice(cVar == null ? null : cVar.f10424a);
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
        androidx.media3.exoplayer.audio.d a(r rVar, C0396c c0396c);
    }

    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f10360a = new androidx.media3.exoplayer.audio.k.a().h();

        int a(int i5, int i6, int i7, int i8, int i9, int i10, double d5);
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f10361a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private L0.a f10363c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f10364d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f10365e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f10366f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private d f10368h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ExoPlayer.a f10369i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.media3.exoplayer.audio.a f10362b = androidx.media3.exoplayer.audio.a.f10400c;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private e f10367g = e.f10360a;

        public f(Context context) {
            this.f10361a = context;
        }

        public DefaultAudioSink i() {
            C0574a.g(!this.f10366f);
            this.f10366f = true;
            if (this.f10363c == null) {
                this.f10363c = new h(new AudioProcessor[0]);
            }
            if (this.f10368h == null) {
                this.f10368h = new androidx.media3.exoplayer.audio.i(this.f10361a);
            }
            return new DefaultAudioSink(this);
        }

        public f j(boolean z4) {
            this.f10365e = z4;
            return this;
        }

        public f k(boolean z4) {
            this.f10364d = z4;
            return this;
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f10370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10372c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f10373d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f10374e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f10375f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f10376g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f10377h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final androidx.media3.common.audio.a f10378i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f10379j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f10380k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f10381l;

        public g(r rVar, int i5, int i6, int i7, int i8, int i9, int i10, int i11, androidx.media3.common.audio.a aVar, boolean z4, boolean z5, boolean z6) {
            this.f10370a = rVar;
            this.f10371b = i5;
            this.f10372c = i6;
            this.f10373d = i7;
            this.f10374e = i8;
            this.f10375f = i9;
            this.f10376g = i10;
            this.f10377h = i11;
            this.f10378i = aVar;
            this.f10379j = z4;
            this.f10380k = z5;
            this.f10381l = z6;
        }

        private AudioTrack e(C0396c c0396c, int i5) {
            int i6 = G.f3052a;
            if (i6 >= 29) {
                return g(c0396c, i5);
            }
            return i6 >= 21 ? f(c0396c, i5) : h(c0396c, i5);
        }

        private AudioTrack f(C0396c c0396c, int i5) {
            return new AudioTrack(j(c0396c, this.f10381l), G.K(this.f10374e, this.f10375f, this.f10376g), this.f10377h, 1, i5);
        }

        private AudioTrack g(C0396c c0396c, int i5) {
            return new AudioTrack.Builder().setAudioAttributes(j(c0396c, this.f10381l)).setAudioFormat(G.K(this.f10374e, this.f10375f, this.f10376g)).setTransferMode(1).setBufferSizeInBytes(this.f10377h).setSessionId(i5).setOffloadedPlayback(this.f10372c == 1).build();
        }

        private AudioTrack h(C0396c c0396c, int i5) {
            int iJ0 = G.j0(c0396c.f1784c);
            return i5 == 0 ? new AudioTrack(iJ0, this.f10374e, this.f10375f, this.f10376g, this.f10377h, 1) : new AudioTrack(iJ0, this.f10374e, this.f10375f, this.f10376g, this.f10377h, 1, i5);
        }

        private static AudioAttributes j(C0396c c0396c, boolean z4) {
            return z4 ? k() : c0396c.a().f1788a;
        }

        private static AudioAttributes k() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        public AudioTrack a(C0396c c0396c, int i5) throws AudioSink.InitializationException {
            try {
                AudioTrack audioTrackE = e(c0396c, i5);
                int state = audioTrackE.getState();
                if (state == 1) {
                    return audioTrackE;
                }
                try {
                    audioTrackE.release();
                } catch (Exception unused) {
                }
                throw new AudioSink.InitializationException(state, this.f10374e, this.f10375f, this.f10377h, this.f10370a, m(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e5) {
                throw new AudioSink.InitializationException(0, this.f10374e, this.f10375f, this.f10377h, this.f10370a, m(), e5);
            }
        }

        public AudioSink.a b() {
            return new AudioSink.a(this.f10376g, this.f10374e, this.f10375f, this.f10381l, this.f10372c == 1, this.f10377h);
        }

        public boolean c(g gVar) {
            return gVar.f10372c == this.f10372c && gVar.f10376g == this.f10376g && gVar.f10374e == this.f10374e && gVar.f10375f == this.f10375f && gVar.f10373d == this.f10373d && gVar.f10379j == this.f10379j && gVar.f10380k == this.f10380k;
        }

        public g d(int i5) {
            return new g(this.f10370a, this.f10371b, this.f10372c, this.f10373d, this.f10374e, this.f10375f, this.f10376g, i5, this.f10378i, this.f10379j, this.f10380k, this.f10381l);
        }

        public long i(long j5) {
            return G.T0(j5, this.f10374e);
        }

        public long l(long j5) {
            return G.T0(j5, this.f10370a.f1885C);
        }

        public boolean m() {
            return this.f10372c == 1;
        }
    }

    public static class h implements L0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioProcessor[] f10382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final B f10383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.media3.common.audio.d f10384c;

        public h(AudioProcessor... audioProcessorArr) {
            this(audioProcessorArr, new B(), new androidx.media3.common.audio.d());
        }

        @Override // L0.a
        public z a(z zVar) {
            this.f10384c.j(zVar.f2225a);
            this.f10384c.i(zVar.f2226b);
            return zVar;
        }

        @Override // L0.a
        public long b(long j5) {
            return this.f10384c.a() ? this.f10384c.b(j5) : j5;
        }

        @Override // L0.a
        public AudioProcessor[] c() {
            return this.f10382a;
        }

        @Override // L0.a
        public long d() {
            return this.f10383b.v();
        }

        @Override // L0.a
        public boolean e(boolean z4) {
            this.f10383b.E(z4);
            return z4;
        }

        public h(AudioProcessor[] audioProcessorArr, B b5, androidx.media3.common.audio.d dVar) {
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.f10382a = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.f10383b = b5;
            this.f10384c = dVar;
            audioProcessorArr2[audioProcessorArr.length] = b5;
            audioProcessorArr2[audioProcessorArr.length + 1] = dVar;
        }
    }

    private static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z f10385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f10387c;

        private i(z zVar, long j5, long j6) {
            this.f10385a = zVar;
            this.f10386b = j5;
            this.f10387c = j6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f10388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.media3.exoplayer.audio.b f10389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AudioRouting.OnRoutingChangedListener f10390c = new AudioRouting.OnRoutingChangedListener() { // from class: androidx.media3.exoplayer.audio.j
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                this.f10487a.b(audioRouting);
            }
        };

        public j(AudioTrack audioTrack, androidx.media3.exoplayer.audio.b bVar) {
            this.f10388a = audioTrack;
            this.f10389b = bVar;
            audioTrack.addOnRoutingChangedListener(this.f10390c, new Handler(Looper.myLooper()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(AudioRouting audioRouting) {
            if (this.f10390c == null || audioRouting.getRoutedDevice() == null) {
                return;
            }
            this.f10389b.i(audioRouting.getRoutedDevice());
        }

        public void c() {
            this.f10388a.removeOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) C0574a.e(this.f10390c));
            this.f10390c = null;
        }
    }

    private static final class k<T extends Exception> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f10391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private T f10392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f10393c;

        public k(long j5) {
            this.f10391a = j5;
        }

        public void a() {
            this.f10392b = null;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        public void b(T t5) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f10392b == null) {
                this.f10392b = t5;
                this.f10393c = this.f10391a + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f10393c) {
                T t6 = this.f10392b;
                if (t6 != t5) {
                    t6.addSuppressed(t5);
                }
                T t7 = this.f10392b;
                a();
                throw t7;
            }
        }
    }

    private final class l implements androidx.media3.exoplayer.audio.g.a {
        private l() {
        }

        @Override // androidx.media3.exoplayer.audio.g.a
        public void a(long j5) {
            if (DefaultAudioSink.this.f10353t != null) {
                DefaultAudioSink.this.f10353t.a(j5);
            }
        }

        @Override // androidx.media3.exoplayer.audio.g.a
        public void b(int i5, long j5) {
            if (DefaultAudioSink.this.f10353t != null) {
                DefaultAudioSink.this.f10353t.h(i5, j5, SystemClock.elapsedRealtime() - DefaultAudioSink.this.f10334g0);
            }
        }

        @Override // androidx.media3.exoplayer.audio.g.a
        public void c(long j5) {
            N0.m.h("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j5);
        }

        @Override // androidx.media3.exoplayer.audio.g.a
        public void d(long j5, long j6, long j7, long j8) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j5 + ", " + j6 + ", " + j7 + ", " + j8 + ", " + DefaultAudioSink.this.W() + ", " + DefaultAudioSink.this.X();
            if (DefaultAudioSink.f10291n0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            N0.m.h("DefaultAudioSink", str);
        }

        @Override // androidx.media3.exoplayer.audio.g.a
        public void e(long j5, long j6, long j7, long j8) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j5 + ", " + j6 + ", " + j7 + ", " + j8 + ", " + DefaultAudioSink.this.W() + ", " + DefaultAudioSink.this.X();
            if (DefaultAudioSink.f10291n0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            N0.m.h("DefaultAudioSink", str);
        }
    }

    private final class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f10395a = new Handler(Looper.myLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTrack.StreamEventCallback f10396b;

        class a extends AudioTrack.StreamEventCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ DefaultAudioSink f10398a;

            a(DefaultAudioSink defaultAudioSink) {
                this.f10398a = defaultAudioSink;
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onDataRequest(AudioTrack audioTrack, int i5) {
                if (audioTrack.equals(DefaultAudioSink.this.f10357x) && DefaultAudioSink.this.f10353t != null && DefaultAudioSink.this.f10320Z) {
                    DefaultAudioSink.this.f10353t.k();
                }
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onPresentationEnded(AudioTrack audioTrack) {
                if (audioTrack.equals(DefaultAudioSink.this.f10357x)) {
                    DefaultAudioSink.this.f10319Y = true;
                }
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onTearDown(AudioTrack audioTrack) {
                if (audioTrack.equals(DefaultAudioSink.this.f10357x) && DefaultAudioSink.this.f10353t != null && DefaultAudioSink.this.f10320Z) {
                    DefaultAudioSink.this.f10353t.k();
                }
            }
        }

        public m() {
            this.f10396b = new a(DefaultAudioSink.this);
        }

        public void a(AudioTrack audioTrack) {
            Handler handler = this.f10395a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new T0.z(handler), this.f10396b);
        }

        public void b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f10396b);
            this.f10395a.removeCallbacksAndMessages(null);
        }
    }

    public static /* synthetic */ void E(AudioTrack audioTrack, final AudioSink.b bVar, Handler handler, final AudioSink.a aVar, C0579f c0579f) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (bVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: T0.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.c(aVar);
                    }
                });
            }
            c0579f.e();
            synchronized (f10292o0) {
                try {
                    int i5 = f10294q0 - 1;
                    f10294q0 = i5;
                    if (i5 == 0) {
                        f10293p0.shutdown();
                        f10293p0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (bVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: T0.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.c(aVar);
                    }
                });
            }
            c0579f.e();
            synchronized (f10292o0) {
                try {
                    int i6 = f10294q0 - 1;
                    f10294q0 = i6;
                    if (i6 == 0) {
                        f10293p0.shutdown();
                        f10293p0 = null;
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    private void O(long j5) {
        z zVarA;
        if (u0()) {
            zVarA = z.f2222d;
        } else {
            zVarA = s0() ? this.f10323b.a(this.f10299E) : z.f2222d;
            this.f10299E = zVarA;
        }
        z zVar = zVarA;
        this.f10300F = s0() ? this.f10323b.e(this.f10300F) : false;
        this.f10339j.add(new i(zVar, Math.max(0L, j5), this.f10355v.i(X())));
        r0();
        AudioSink.b bVar = this.f10353t;
        if (bVar != null) {
            bVar.d(this.f10300F);
        }
    }

    private long P(long j5) {
        while (!this.f10339j.isEmpty() && j5 >= this.f10339j.getFirst().f10387c) {
            this.f10298D = this.f10339j.remove();
        }
        long j6 = j5 - this.f10298D.f10387c;
        if (this.f10339j.isEmpty()) {
            return this.f10298D.f10386b + this.f10323b.b(j6);
        }
        i first = this.f10339j.getFirst();
        return first.f10386b - G.b0(first.f10387c - j5, this.f10298D.f10385a.f2225a);
    }

    private long Q(long j5) {
        long jD = this.f10323b.d();
        long jI = j5 + this.f10355v.i(jD);
        long j6 = this.f10342k0;
        if (jD > j6) {
            long jI2 = this.f10355v.i(jD - j6);
            this.f10342k0 = jD;
            Y(jI2);
        }
        return jI;
    }

    private AudioTrack R(g gVar) throws AudioSink.InitializationException {
        try {
            AudioTrack audioTrackA = gVar.a(this.f10296B, this.f10324b0);
            ExoPlayer.a aVar = this.f10351r;
            if (aVar == null) {
                return audioTrackA;
            }
            aVar.C(c0(audioTrackA));
            return audioTrackA;
        } catch (AudioSink.InitializationException e5) {
            AudioSink.b bVar = this.f10353t;
            if (bVar != null) {
                bVar.e(e5);
            }
            throw e5;
        }
    }

    private AudioTrack S() throws AudioSink.InitializationException {
        try {
            return R((g) C0574a.e(this.f10355v));
        } catch (AudioSink.InitializationException e5) {
            g gVar = this.f10355v;
            if (gVar.f10377h > 1000000) {
                g gVarD = gVar.d(1000000);
                try {
                    AudioTrack audioTrackR = R(gVarD);
                    this.f10355v = gVarD;
                    return audioTrackR;
                } catch (AudioSink.InitializationException e6) {
                    e5.addSuppressed(e6);
                    d0();
                    throw e5;
                }
            }
            d0();
            throw e5;
        }
    }

    private boolean T() throws Exception {
        ByteBuffer byteBuffer;
        if (this.f10356w.f()) {
            this.f10356w.h();
            i0(Long.MIN_VALUE);
            return this.f10356w.e() && ((byteBuffer = this.f10314T) == null || !byteBuffer.hasRemaining());
        }
        ByteBuffer byteBuffer2 = this.f10314T;
        if (byteBuffer2 == null) {
            return true;
        }
        v0(byteBuffer2, Long.MIN_VALUE);
        return this.f10314T == null;
    }

    private static int U(int i5, int i6, int i7) {
        int minBufferSize = AudioTrack.getMinBufferSize(i5, i6, i7);
        C0574a.g(minBufferSize != -2);
        return minBufferSize;
    }

    private static int V(int i5, ByteBuffer byteBuffer) {
        if (i5 == 20) {
            return H.h(byteBuffer);
        }
        if (i5 != 30) {
            switch (i5) {
                case 5:
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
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
                    switch (i5) {
                        case 14:
                            int iB = C1147b.b(byteBuffer);
                            if (iB == -1) {
                                return 0;
                            }
                            return C1147b.i(byteBuffer, iB) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            return C1148c.c(byteBuffer);
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException("Unexpected audio encoding: " + i5);
                    }
                    break;
            }
            return C1147b.e(byteBuffer);
        }
        return C1160o.f(byteBuffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long W() {
        g gVar = this.f10355v;
        return gVar.f10372c == 0 ? this.f10303I / ((long) gVar.f10371b) : this.f10304J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long X() {
        g gVar = this.f10355v;
        return gVar.f10372c == 0 ? G.k(this.f10305K, gVar.f10373d) : this.f10306L;
    }

    private void Y(long j5) {
        this.f10344l0 += j5;
        if (this.f10346m0 == null) {
            this.f10346m0 = new Handler(Looper.myLooper());
        }
        this.f10346m0.removeCallbacksAndMessages(null);
        this.f10346m0.postDelayed(new Runnable() { // from class: T0.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f4281a.e0();
            }
        }, 100L);
    }

    private boolean Z() throws AudioSink.InitializationException {
        androidx.media3.exoplayer.audio.b bVar;
        u1 u1Var;
        if (!this.f10335h.d()) {
            return false;
        }
        AudioTrack audioTrackS = S();
        this.f10357x = audioTrackS;
        if (c0(audioTrackS)) {
            j0(this.f10357x);
            g gVar = this.f10355v;
            if (gVar.f10380k) {
                AudioTrack audioTrack = this.f10357x;
                r rVar = gVar.f10370a;
                audioTrack.setOffloadDelayPadding(rVar.f1887E, rVar.f1888F);
            }
        }
        int i5 = G.f3052a;
        if (i5 >= 31 && (u1Var = this.f10352s) != null) {
            c.a(this.f10357x, u1Var);
        }
        this.f10324b0 = this.f10357x.getAudioSessionId();
        androidx.media3.exoplayer.audio.g gVar2 = this.f10337i;
        AudioTrack audioTrack2 = this.f10357x;
        g gVar3 = this.f10355v;
        gVar2.s(audioTrack2, gVar3.f10372c == 2, gVar3.f10376g, gVar3.f10373d, gVar3.f10377h);
        o0();
        int i6 = this.f10326c0.f1794a;
        if (i6 != 0) {
            this.f10357x.attachAuxEffect(i6);
            this.f10357x.setAuxEffectSendLevel(this.f10326c0.f1795b);
        }
        androidx.media3.exoplayer.audio.c cVar = this.f10328d0;
        if (cVar != null && i5 >= 23) {
            b.a(this.f10357x, cVar);
            androidx.media3.exoplayer.audio.b bVar2 = this.f10359z;
            if (bVar2 != null) {
                bVar2.i(this.f10328d0.f10424a);
            }
        }
        if (i5 >= 24 && (bVar = this.f10359z) != null) {
            this.f10295A = new j(this.f10357x, bVar);
        }
        this.f10309O = true;
        AudioSink.b bVar3 = this.f10353t;
        if (bVar3 != null) {
            bVar3.b(this.f10355v.b());
        }
        return true;
    }

    private static boolean a0(int i5) {
        return (G.f3052a >= 24 && i5 == -6) || i5 == -32;
    }

    private boolean b0() {
        return this.f10357x != null;
    }

    private static boolean c0(AudioTrack audioTrack) {
        return G.f3052a >= 29 && audioTrack.isOffloadedPlayback();
    }

    private void d0() {
        if (this.f10355v.m()) {
            this.f10336h0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0() {
        if (this.f10344l0 >= 300000) {
            this.f10353t.f();
            this.f10344l0 = 0L;
        }
    }

    private void f0() {
        if (this.f10359z != null || this.f10321a == null) {
            return;
        }
        this.f10340j0 = Looper.myLooper();
        androidx.media3.exoplayer.audio.b bVar = new androidx.media3.exoplayer.audio.b(this.f10321a, new androidx.media3.exoplayer.audio.b.f() { // from class: T0.v
            @Override // androidx.media3.exoplayer.audio.b.f
            public final void a(androidx.media3.exoplayer.audio.a aVar) {
                this.f4282a.g0(aVar);
            }
        }, this.f10296B, this.f10328d0);
        this.f10359z = bVar;
        this.f10358y = bVar.g();
    }

    private void h0() {
        if (this.f10318X) {
            return;
        }
        this.f10318X = true;
        this.f10337i.g(X());
        if (c0(this.f10357x)) {
            this.f10319Y = false;
        }
        this.f10357x.stop();
        this.f10302H = 0;
    }

    private void i0(long j5) throws Exception {
        ByteBuffer byteBufferD;
        if (!this.f10356w.f()) {
            ByteBuffer byteBuffer = this.f10312R;
            if (byteBuffer == null) {
                byteBuffer = AudioProcessor.f9845a;
            }
            v0(byteBuffer, j5);
            return;
        }
        while (!this.f10356w.e()) {
            do {
                byteBufferD = this.f10356w.d();
                if (byteBufferD.hasRemaining()) {
                    v0(byteBufferD, j5);
                } else {
                    ByteBuffer byteBuffer2 = this.f10312R;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f10356w.i(this.f10312R);
                    }
                }
            } while (!byteBufferD.hasRemaining());
            return;
        }
    }

    private void j0(AudioTrack audioTrack) {
        if (this.f10345m == null) {
            this.f10345m = new m();
        }
        this.f10345m.a(audioTrack);
    }

    private static void k0(final AudioTrack audioTrack, final C0579f c0579f, final AudioSink.b bVar, final AudioSink.a aVar) {
        c0579f.c();
        final Handler handler = new Handler(Looper.myLooper());
        synchronized (f10292o0) {
            try {
                if (f10293p0 == null) {
                    f10293p0 = G.M0("ExoPlayer:AudioTrackReleaseThread");
                }
                f10294q0++;
                f10293p0.execute(new Runnable() { // from class: T0.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultAudioSink.E(audioTrack, bVar, handler, aVar, c0579f);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void l0() {
        this.f10303I = 0L;
        this.f10304J = 0L;
        this.f10305K = 0L;
        this.f10306L = 0L;
        this.f10338i0 = false;
        this.f10307M = 0;
        this.f10298D = new i(this.f10299E, 0L, 0L);
        this.f10310P = 0L;
        this.f10297C = null;
        this.f10339j.clear();
        this.f10312R = null;
        this.f10313S = 0;
        this.f10314T = null;
        this.f10318X = false;
        this.f10317W = false;
        this.f10319Y = false;
        this.f10301G = null;
        this.f10302H = 0;
        this.f10329e.o();
        r0();
    }

    private void m0(z zVar) {
        i iVar = new i(zVar, -9223372036854775807L, -9223372036854775807L);
        if (b0()) {
            this.f10297C = iVar;
        } else {
            this.f10298D = iVar;
        }
    }

    private void n0() {
        if (b0()) {
            try {
                this.f10357x.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.f10299E.f2225a).setPitch(this.f10299E.f2226b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e5) {
                N0.m.i("DefaultAudioSink", "Failed to set playback params", e5);
            }
            z zVar = new z(this.f10357x.getPlaybackParams().getSpeed(), this.f10357x.getPlaybackParams().getPitch());
            this.f10299E = zVar;
            this.f10337i.t(zVar.f2225a);
        }
    }

    private void o0() {
        if (b0()) {
            if (G.f3052a >= 21) {
                p0(this.f10357x, this.f10311Q);
            } else {
                q0(this.f10357x, this.f10311Q);
            }
        }
    }

    private static void p0(AudioTrack audioTrack, float f5) {
        audioTrack.setVolume(f5);
    }

    private static void q0(AudioTrack audioTrack, float f5) {
        audioTrack.setStereoVolume(f5, f5);
    }

    private void r0() {
        androidx.media3.common.audio.a aVar = this.f10355v.f10378i;
        this.f10356w = aVar;
        aVar.b();
    }

    private boolean s0() {
        if (this.f10330e0) {
            return false;
        }
        g gVar = this.f10355v;
        return gVar.f10372c == 0 && !t0(gVar.f10370a.f1886D);
    }

    private boolean t0(int i5) {
        return this.f10325c && G.B0(i5);
    }

    private boolean u0() {
        g gVar = this.f10355v;
        return gVar != null && gVar.f10379j && G.f3052a >= 23;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c6  */
    private void v0(ByteBuffer byteBuffer, long j5) throws Exception {
        DefaultAudioSink defaultAudioSink;
        ByteBuffer byteBuffer2;
        int iW0;
        AudioSink.b bVar;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer3 = this.f10314T;
            boolean z4 = true;
            if (byteBuffer3 != null) {
                C0574a.a(byteBuffer3 == byteBuffer);
            } else {
                this.f10314T = byteBuffer;
                if (G.f3052a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.f10315U;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.f10315U = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.f10315U, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.f10316V = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (G.f3052a < 21) {
                int iC = this.f10337i.c(this.f10305K);
                if (iC > 0) {
                    iW0 = this.f10357x.write(this.f10315U, this.f10316V, Math.min(iRemaining2, iC));
                    if (iW0 > 0) {
                        this.f10316V += iW0;
                        byteBuffer.position(byteBuffer.position() + iW0);
                    }
                } else {
                    iW0 = 0;
                }
                defaultAudioSink = this;
                byteBuffer2 = byteBuffer;
            } else if (this.f10330e0) {
                C0574a.g(j5 != -9223372036854775807L);
                if (j5 == Long.MIN_VALUE) {
                    j5 = this.f10332f0;
                } else {
                    this.f10332f0 = j5;
                }
                defaultAudioSink = this;
                byteBuffer2 = byteBuffer;
                iW0 = defaultAudioSink.x0(this.f10357x, byteBuffer2, iRemaining2, j5);
            } else {
                defaultAudioSink = this;
                byteBuffer2 = byteBuffer;
                iW0 = w0(defaultAudioSink.f10357x, byteBuffer2, iRemaining2);
            }
            defaultAudioSink.f10334g0 = SystemClock.elapsedRealtime();
            if (iW0 < 0) {
                if (!a0(iW0)) {
                    z4 = false;
                } else if (defaultAudioSink.X() <= 0) {
                    if (c0(defaultAudioSink.f10357x)) {
                        defaultAudioSink.d0();
                    } else {
                        z4 = false;
                    }
                }
                AudioSink.WriteException writeException = new AudioSink.WriteException(iW0, defaultAudioSink.f10355v.f10370a, z4);
                AudioSink.b bVar2 = defaultAudioSink.f10353t;
                if (bVar2 != null) {
                    bVar2.e(writeException);
                }
                if (writeException.f10283b) {
                    defaultAudioSink.f10358y = androidx.media3.exoplayer.audio.a.f10400c;
                    throw writeException;
                }
                defaultAudioSink.f10348o.b(writeException);
                return;
            }
            defaultAudioSink.f10348o.a();
            if (c0(defaultAudioSink.f10357x)) {
                if (defaultAudioSink.f10306L > 0) {
                    defaultAudioSink.f10338i0 = false;
                }
                if (defaultAudioSink.f10320Z && (bVar = defaultAudioSink.f10353t) != null && iW0 < iRemaining2 && !defaultAudioSink.f10338i0) {
                    bVar.g();
                }
            }
            int i5 = defaultAudioSink.f10355v.f10372c;
            if (i5 == 0) {
                defaultAudioSink.f10305K += (long) iW0;
            }
            if (iW0 == iRemaining2) {
                if (i5 != 0) {
                    C0574a.g(byteBuffer2 == defaultAudioSink.f10312R);
                    defaultAudioSink.f10306L += ((long) defaultAudioSink.f10307M) * ((long) defaultAudioSink.f10313S);
                }
                defaultAudioSink.f10314T = null;
            }
        }
    }

    private static int w0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i5) {
        return audioTrack.write(byteBuffer, i5, 1);
    }

    private int x0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i5, long j5) {
        if (G.f3052a >= 26) {
            return audioTrack.write(byteBuffer, i5, 1, j5 * 1000);
        }
        if (this.f10301G == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f10301G = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f10301G.putInt(1431633921);
        }
        if (this.f10302H == 0) {
            this.f10301G.putInt(4, i5);
            this.f10301G.putLong(8, j5 * 1000);
            this.f10301G.position(0);
            this.f10302H = i5;
        }
        int iRemaining = this.f10301G.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f10301G, iRemaining, 1);
            if (iWrite < 0) {
                this.f10302H = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iW0 = w0(audioTrack, byteBuffer, i5);
        if (iW0 < 0) {
            this.f10302H = 0;
            return iW0;
        }
        this.f10302H -= iW0;
        return iW0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void A(u1 u1Var) {
        this.f10352s = u1Var;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void B() {
        C0574a.g(G.f3052a >= 21);
        C0574a.g(this.f10322a0);
        if (this.f10330e0) {
            return;
        }
        this.f10330e0 = true;
        flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public int C(r rVar) {
        f0();
        if (!"audio/raw".equals(rVar.f1908n)) {
            return this.f10358y.k(rVar, this.f10296B) ? 2 : 0;
        }
        if (G.C0(rVar.f1886D)) {
            int i5 = rVar.f1886D;
            return (i5 == 2 || (this.f10325c && i5 == 4)) ? 2 : 1;
        }
        N0.m.h("DefaultAudioSink", "Invalid PCM encoding: " + rVar.f1886D);
        return 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void D(boolean z4) {
        this.f10300F = z4;
        m0(u0() ? z.f2222d : this.f10299E);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void a() {
        androidx.media3.exoplayer.audio.b bVar = this.f10359z;
        if (bVar != null) {
            bVar.j();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean b(r rVar) {
        return C(rVar) != 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void c() {
        flush();
        Y yK = this.f10331f.k();
        while (yK.hasNext()) {
            ((AudioProcessor) yK.next()).c();
        }
        Y yK2 = this.f10333g.k();
        while (yK2.hasNext()) {
            ((AudioProcessor) yK2.next()).c();
        }
        androidx.media3.common.audio.a aVar = this.f10356w;
        if (aVar != null) {
            aVar.j();
        }
        this.f10320Z = false;
        this.f10336h0 = false;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean d() {
        if (b0()) {
            return this.f10317W && !g();
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void e(C0398e c0398e) {
        if (this.f10326c0.equals(c0398e)) {
            return;
        }
        int i5 = c0398e.f1794a;
        float f5 = c0398e.f1795b;
        AudioTrack audioTrack = this.f10357x;
        if (audioTrack != null) {
            if (this.f10326c0.f1794a != i5) {
                audioTrack.attachAuxEffect(i5);
            }
            if (i5 != 0) {
                this.f10357x.setAuxEffectSendLevel(f5);
            }
        }
        this.f10326c0 = c0398e;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void f(AudioDeviceInfo audioDeviceInfo) {
        this.f10328d0 = audioDeviceInfo == null ? null : new androidx.media3.exoplayer.audio.c(audioDeviceInfo);
        androidx.media3.exoplayer.audio.b bVar = this.f10359z;
        if (bVar != null) {
            bVar.i(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.f10357x;
        if (audioTrack != null) {
            b.a(audioTrack, this.f10328d0);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void flush() {
        j jVar;
        if (b0()) {
            l0();
            if (this.f10337i.i()) {
                this.f10357x.pause();
            }
            if (c0(this.f10357x)) {
                ((m) C0574a.e(this.f10345m)).b(this.f10357x);
            }
            int i5 = G.f3052a;
            if (i5 < 21 && !this.f10322a0) {
                this.f10324b0 = 0;
            }
            AudioSink.a aVarB = this.f10355v.b();
            g gVar = this.f10354u;
            if (gVar != null) {
                this.f10355v = gVar;
                this.f10354u = null;
            }
            this.f10337i.q();
            if (i5 >= 24 && (jVar = this.f10295A) != null) {
                jVar.c();
                this.f10295A = null;
            }
            k0(this.f10357x, this.f10335h, this.f10353t, aVarB);
            this.f10357x = null;
        }
        this.f10348o.a();
        this.f10347n.a();
        this.f10342k0 = 0L;
        this.f10344l0 = 0L;
        Handler handler = this.f10346m0;
        if (handler != null) {
            ((Handler) C0574a.e(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean g() {
        if (b0()) {
            return !(G.f3052a >= 29 && this.f10357x.isOffloadedPlayback() && this.f10319Y) && this.f10337i.h(X());
        }
        return false;
    }

    public void g0(androidx.media3.exoplayer.audio.a aVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f10340j0;
        if (looper == looperMyLooper) {
            if (aVar.equals(this.f10358y)) {
                return;
            }
            this.f10358y = aVar;
            AudioSink.b bVar = this.f10353t;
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
    public void h(int i5) {
        if (this.f10324b0 != i5) {
            this.f10324b0 = i5;
            this.f10322a0 = i5 != 0;
            flush();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void i(AudioSink.b bVar) {
        this.f10353t = bVar;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void j(int i5) {
        C0574a.g(G.f3052a >= 29);
        this.f10343l = i5;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void k() {
        if (this.f10330e0) {
            this.f10330e0 = false;
            flush();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void l(r rVar, int i5, int[] iArr) throws AudioSink.ConfigurationException {
        int i6;
        boolean z4;
        int i7;
        boolean z5;
        int i8;
        int i9;
        androidx.media3.common.audio.a aVar;
        int i10;
        int i11;
        int iA;
        int[] iArr2;
        f0();
        int iF0 = -1;
        if ("audio/raw".equals(rVar.f1908n)) {
            C0574a.a(G.C0(rVar.f1886D));
            iF0 = G.f0(rVar.f1886D, rVar.f1884B);
            t.a aVar2 = new t.a();
            if (t0(rVar.f1886D)) {
                aVar2.j(this.f10333g);
            } else {
                aVar2.j(this.f10331f);
                aVar2.i(this.f10323b.c());
            }
            androidx.media3.common.audio.a aVar3 = new androidx.media3.common.audio.a(aVar2.k());
            if (aVar3.equals(this.f10356w)) {
                aVar3 = this.f10356w;
            }
            this.f10329e.p(rVar.f1887E, rVar.f1888F);
            if (G.f3052a < 21 && rVar.f1884B == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i12 = 0; i12 < 6; i12++) {
                    iArr2[i12] = i12;
                }
            } else {
                iArr2 = iArr;
            }
            this.f10327d.n(iArr2);
            try {
                AudioProcessor.a aVarA = aVar3.a(new AudioProcessor.a(rVar));
                int i13 = aVarA.f9850c;
                i6 = aVarA.f9848a;
                int iL = G.L(aVarA.f9849b);
                int iF1 = G.f0(i13, aVarA.f9849b);
                z4 = this.f10341k;
                i7 = 0;
                i8 = i13;
                i9 = iL;
                aVar = aVar3;
                i10 = iF1;
                z5 = false;
            } catch (AudioProcessor.UnhandledAudioFormatException e5) {
                throw new AudioSink.ConfigurationException(e5, rVar);
            }
        } else {
            androidx.media3.common.audio.a aVar4 = new androidx.media3.common.audio.a(t.z());
            i6 = rVar.f1885C;
            androidx.media3.exoplayer.audio.d dVarR = this.f10343l != 0 ? r(rVar) : androidx.media3.exoplayer.audio.d.f10425d;
            if (this.f10343l == 0 || !dVarR.f10426a) {
                Pair<Integer, Integer> pairI = this.f10358y.i(rVar, this.f10296B);
                if (pairI == null) {
                    throw new AudioSink.ConfigurationException("Unable to configure passthrough for: " + rVar, rVar);
                }
                int iIntValue = ((Integer) pairI.first).intValue();
                int iIntValue2 = ((Integer) pairI.second).intValue();
                z4 = this.f10341k;
                i7 = 2;
                z5 = false;
                i8 = iIntValue;
                i9 = iIntValue2;
            } else {
                int iD = y.d((String) C0574a.e(rVar.f1908n), rVar.f1904j);
                int iL2 = G.L(rVar.f1884B);
                z5 = dVarR.f10427b;
                i8 = iD;
                i9 = iL2;
                z4 = true;
                i7 = 1;
            }
            aVar = aVar4;
            i10 = iF0;
        }
        if (i8 == 0) {
            throw new AudioSink.ConfigurationException("Invalid output encoding (mode=" + i7 + ") for: " + rVar, rVar);
        }
        if (i9 == 0) {
            throw new AudioSink.ConfigurationException("Invalid output channel config (mode=" + i7 + ") for: " + rVar, rVar);
        }
        int i14 = rVar.f1903i;
        if ("audio/vnd.dts.hd;profile=lbr".equals(rVar.f1908n) && i14 == -1) {
            i14 = 768000;
        }
        int i15 = i14;
        if (i5 != 0) {
            i11 = i6;
            iA = i5;
        } else {
            i11 = i6;
            iA = this.f10349p.a(U(i6, i9, i8), i8, i7, i10 != -1 ? i10 : 1, i11, i15, z4 ? 8.0d : 1.0d);
        }
        this.f10336h0 = false;
        g gVar = new g(rVar, iF0, i7, i10, i11, i9, i8, iA, aVar, z4, z5, this.f10330e0);
        if (b0()) {
            this.f10354u = gVar;
        } else {
            this.f10355v = gVar;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void m() {
        this.f10320Z = false;
        if (b0()) {
            if (this.f10337i.p() || c0(this.f10357x)) {
                this.f10357x.pause();
            }
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void n(C0396c c0396c) {
        if (this.f10296B.equals(c0396c)) {
            return;
        }
        this.f10296B = c0396c;
        if (this.f10330e0) {
            return;
        }
        androidx.media3.exoplayer.audio.b bVar = this.f10359z;
        if (bVar != null) {
            bVar.h(c0396c);
        }
        flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public z o() {
        return this.f10299E;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean p(ByteBuffer byteBuffer, long j5, int i5) throws Exception {
        ByteBuffer byteBuffer2 = this.f10312R;
        C0574a.a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f10354u != null) {
            if (!T()) {
                return false;
            }
            if (this.f10354u.c(this.f10355v)) {
                this.f10355v = this.f10354u;
                this.f10354u = null;
                AudioTrack audioTrack = this.f10357x;
                if (audioTrack != null && c0(audioTrack) && this.f10355v.f10380k) {
                    if (this.f10357x.getPlayState() == 3) {
                        this.f10357x.setOffloadEndOfStream();
                        this.f10337i.a();
                    }
                    AudioTrack audioTrack2 = this.f10357x;
                    r rVar = this.f10355v.f10370a;
                    audioTrack2.setOffloadDelayPadding(rVar.f1887E, rVar.f1888F);
                    this.f10338i0 = true;
                }
            } else {
                h0();
                if (g()) {
                    return false;
                }
                flush();
            }
            O(j5);
        }
        if (!b0()) {
            try {
                if (!Z()) {
                    return false;
                }
            } catch (AudioSink.InitializationException e5) {
                if (e5.f10278b) {
                    throw e5;
                }
                this.f10347n.b(e5);
                return false;
            }
        }
        this.f10347n.a();
        if (this.f10309O) {
            this.f10310P = Math.max(0L, j5);
            this.f10308N = false;
            this.f10309O = false;
            if (u0()) {
                n0();
            }
            O(j5);
            if (this.f10320Z) {
                y();
            }
        }
        if (!this.f10337i.k(X())) {
            return false;
        }
        if (this.f10312R == null) {
            C0574a.a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            g gVar = this.f10355v;
            if (gVar.f10372c != 0 && this.f10307M == 0) {
                int iV = V(gVar.f10376g, byteBuffer);
                this.f10307M = iV;
                if (iV == 0) {
                    return true;
                }
            }
            if (this.f10297C != null) {
                if (!T()) {
                    return false;
                }
                O(j5);
                this.f10297C = null;
            }
            long jL = this.f10310P + this.f10355v.l(W() - this.f10329e.n());
            if (!this.f10308N && Math.abs(jL - j5) > 200000) {
                AudioSink.b bVar = this.f10353t;
                if (bVar != null) {
                    bVar.e(new AudioSink.UnexpectedDiscontinuityException(j5, jL));
                }
                this.f10308N = true;
            }
            if (this.f10308N) {
                if (!T()) {
                    return false;
                }
                long j6 = j5 - jL;
                this.f10310P += j6;
                this.f10308N = false;
                O(j5);
                AudioSink.b bVar2 = this.f10353t;
                if (bVar2 != null && j6 != 0) {
                    bVar2.j();
                }
            }
            if (this.f10355v.f10372c == 0) {
                this.f10303I += (long) byteBuffer.remaining();
            } else {
                this.f10304J += ((long) this.f10307M) * ((long) i5);
            }
            this.f10312R = byteBuffer;
            this.f10313S = i5;
        }
        i0(j5);
        if (!this.f10312R.hasRemaining()) {
            this.f10312R = null;
            this.f10313S = 0;
            return true;
        }
        if (!this.f10337i.j(X())) {
            return false;
        }
        N0.m.h("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void q() throws AudioSink.WriteException {
        if (!this.f10317W && b0() && T()) {
            h0();
            this.f10317W = true;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public androidx.media3.exoplayer.audio.d r(r rVar) {
        return this.f10336h0 ? androidx.media3.exoplayer.audio.d.f10425d : this.f10350q.a(rVar, this.f10296B);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void s(int i5, int i6) {
        g gVar;
        AudioTrack audioTrack = this.f10357x;
        if (audioTrack == null || !c0(audioTrack) || (gVar = this.f10355v) == null || !gVar.f10380k) {
            return;
        }
        this.f10357x.setOffloadDelayPadding(i5, i6);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void t(InterfaceC0576c interfaceC0576c) {
        this.f10337i.u(interfaceC0576c);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public long u(boolean z4) {
        if (!b0() || this.f10309O) {
            return Long.MIN_VALUE;
        }
        return Q(P(Math.min(this.f10337i.d(z4), this.f10355v.i(X()))));
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void w() {
        this.f10308N = true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void x(float f5) {
        if (this.f10311Q != f5) {
            this.f10311Q = f5;
            o0();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void y() {
        this.f10320Z = true;
        if (b0()) {
            this.f10337i.v();
            this.f10357x.play();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void z(z zVar) {
        this.f10299E = new z(G.n(zVar.f2225a, 0.1f, 8.0f), G.n(zVar.f2226b, 0.1f, 8.0f));
        if (u0()) {
            n0();
        } else {
            m0(zVar);
        }
    }

    @RequiresNonNull({"#1.audioProcessorChain"})
    private DefaultAudioSink(f fVar) {
        Context context = fVar.f10361a;
        this.f10321a = context;
        C0396c c0396c = C0396c.f1776g;
        this.f10296B = c0396c;
        this.f10358y = context != null ? androidx.media3.exoplayer.audio.a.e(context, c0396c, null) : fVar.f10362b;
        this.f10323b = fVar.f10363c;
        int i5 = G.f3052a;
        this.f10325c = i5 >= 21 && fVar.f10364d;
        this.f10341k = i5 >= 23 && fVar.f10365e;
        this.f10343l = 0;
        this.f10349p = fVar.f10367g;
        this.f10350q = (d) C0574a.e(fVar.f10368h);
        C0579f c0579f = new C0579f(InterfaceC0576c.f3069a);
        this.f10335h = c0579f;
        c0579f.e();
        this.f10337i = new androidx.media3.exoplayer.audio.g(new l());
        androidx.media3.exoplayer.audio.h hVar = new androidx.media3.exoplayer.audio.h();
        this.f10327d = hVar;
        n nVar = new n();
        this.f10329e = nVar;
        this.f10331f = t.E(new androidx.media3.common.audio.e(), hVar, nVar);
        this.f10333g = t.C(new androidx.media3.exoplayer.audio.m());
        this.f10311Q = 1.0f;
        this.f10324b0 = 0;
        this.f10326c0 = new C0398e(0, 0.0f);
        z zVar = z.f2222d;
        this.f10298D = new i(zVar, 0L, 0L);
        this.f10299E = zVar;
        this.f10300F = false;
        this.f10339j = new ArrayDeque<>();
        this.f10347n = new k<>(100L);
        this.f10348o = new k<>(100L);
        this.f10351r = fVar.f10369i;
    }
}
