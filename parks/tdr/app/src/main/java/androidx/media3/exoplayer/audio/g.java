package androidx.media3.exoplayer.audio;

import N0.C0574a;
import N0.G;
import N0.InterfaceC0576c;
import android.media.AudioTrack;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: AudioTrackPositionTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class g {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f10447A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f10448B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f10449C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f10450D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f10451E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f10452F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f10453G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f10454H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f10455I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private InterfaceC0576c f10456J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f10457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f10458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AudioTrack f10459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f10462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f10465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f10466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f10467k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f10468l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f10469m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Method f10470n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f10471o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f10472p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f10473q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f10474r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f10475s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f10476t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f10477u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f10478v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f10479w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f10480x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f10481y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f10482z;

    /* JADX INFO: compiled from: AudioTrackPositionTracker.java */
    public interface a {
        void a(long j5);

        void b(int i5, long j5);

        void c(long j5);

        void d(long j5, long j6, long j7, long j8);

        void e(long j5, long j6, long j7, long j8);
    }

    public g(a aVar) {
        this.f10457a = (a) C0574a.e(aVar);
        try {
            this.f10470n = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f10458b = new long[10];
        this.f10456J = InterfaceC0576c.f3069a;
    }

    private boolean b() {
        return this.f10464h && ((AudioTrack) C0574a.e(this.f10459c)).getPlayState() == 2 && e() == 0;
    }

    private long e() {
        long jC = this.f10456J.c();
        if (this.f10481y != -9223372036854775807L) {
            if (((AudioTrack) C0574a.e(this.f10459c)).getPlayState() == 2) {
                return this.f10447A;
            }
            return Math.min(this.f10448B, this.f10447A + G.E(G.b0(G.L0(jC) - this.f10481y, this.f10466j), this.f10463g));
        }
        if (jC - this.f10475s >= 5) {
            w(jC);
            this.f10475s = jC;
        }
        return this.f10476t + this.f10455I + (this.f10477u << 32);
    }

    private long f() {
        return G.T0(e(), this.f10463g);
    }

    private void l(long j5) {
        f fVar = (f) C0574a.e(this.f10462f);
        if (fVar.f(j5)) {
            long jD = fVar.d();
            long jC = fVar.c();
            long jF = f();
            if (Math.abs(jD - j5) > 5000000) {
                this.f10457a.e(jC, jD, j5, jF);
                fVar.g();
            } else if (Math.abs(G.T0(jC, this.f10463g) - jF) <= 5000000) {
                fVar.a();
            } else {
                this.f10457a.d(jC, jD, j5, jF);
                fVar.g();
            }
        }
    }

    private void m() {
        long jB = this.f10456J.b() / 1000;
        if (jB - this.f10469m >= 30000) {
            long jF = f();
            if (jF != 0) {
                this.f10458b[this.f10479w] = G.g0(jF, this.f10466j) - jB;
                this.f10479w = (this.f10479w + 1) % 10;
                int i5 = this.f10480x;
                if (i5 < 10) {
                    this.f10480x = i5 + 1;
                }
                this.f10469m = jB;
                this.f10468l = 0L;
                int i6 = 0;
                while (true) {
                    int i7 = this.f10480x;
                    if (i6 >= i7) {
                        break;
                    }
                    this.f10468l += this.f10458b[i6] / ((long) i7);
                    i6++;
                }
            } else {
                return;
            }
        }
        if (this.f10464h) {
            return;
        }
        l(jB);
        n(jB);
    }

    private void n(long j5) {
        Method method;
        if (!this.f10473q || (method = this.f10470n) == null || j5 - this.f10474r < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) G.h((Integer) method.invoke(C0574a.e(this.f10459c), new Object[0]))).intValue()) * 1000) - this.f10465i;
            this.f10471o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f10471o = jMax;
            if (jMax > 5000000) {
                this.f10457a.c(jMax);
                this.f10471o = 0L;
            }
        } catch (Exception unused) {
            this.f10470n = null;
        }
        this.f10474r = j5;
    }

    private static boolean o(int i5) {
        if (G.f3052a < 23) {
            return i5 == 5 || i5 == 6;
        }
        return false;
    }

    private void r() {
        this.f10468l = 0L;
        this.f10480x = 0;
        this.f10479w = 0;
        this.f10469m = 0L;
        this.f10450D = 0L;
        this.f10453G = 0L;
        this.f10467k = false;
    }

    private void w(long j5) {
        AudioTrack audioTrack = (AudioTrack) C0574a.e(this.f10459c);
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f10464h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f10478v = this.f10476t;
            }
            playbackHeadPosition += this.f10478v;
        }
        if (G.f3052a <= 29) {
            if (playbackHeadPosition == 0 && this.f10476t > 0 && playState == 3) {
                if (this.f10482z == -9223372036854775807L) {
                    this.f10482z = j5;
                    return;
                }
                return;
            }
            this.f10482z = -9223372036854775807L;
        }
        long j6 = this.f10476t;
        if (j6 > playbackHeadPosition) {
            if (this.f10454H) {
                this.f10455I += j6;
                this.f10454H = false;
            } else {
                this.f10477u++;
            }
        }
        this.f10476t = playbackHeadPosition;
    }

    public void a() {
        this.f10454H = true;
        f fVar = this.f10462f;
        if (fVar != null) {
            fVar.b();
        }
    }

    public int c(long j5) {
        return this.f10461e - ((int) (j5 - (e() * ((long) this.f10460d))));
    }

    public long d(boolean z4) {
        long jF;
        if (((AudioTrack) C0574a.e(this.f10459c)).getPlayState() == 3) {
            m();
        }
        long jB = this.f10456J.b() / 1000;
        f fVar = (f) C0574a.e(this.f10462f);
        boolean zE = fVar.e();
        if (zE) {
            jF = G.T0(fVar.c(), this.f10463g) + G.b0(jB - fVar.d(), this.f10466j);
        } else {
            jF = this.f10480x == 0 ? f() : G.b0(this.f10468l + jB, this.f10466j);
            if (!z4) {
                jF = Math.max(0L, jF - this.f10471o);
            }
        }
        if (this.f10451E != zE) {
            this.f10453G = this.f10450D;
            this.f10452F = this.f10449C;
        }
        long j5 = jB - this.f10453G;
        if (j5 < 1000000) {
            long jB0 = this.f10452F + G.b0(j5, this.f10466j);
            long j6 = (j5 * 1000) / 1000000;
            jF = ((jF * j6) + ((1000 - j6) * jB0)) / 1000;
        }
        if (!this.f10467k) {
            long j7 = this.f10449C;
            if (jF > j7) {
                this.f10467k = true;
                this.f10457a.a(this.f10456J.a() - G.h1(G.g0(G.h1(jF - j7), this.f10466j)));
            }
        }
        this.f10450D = jB;
        this.f10449C = jF;
        this.f10451E = zE;
        return jF;
    }

    public void g(long j5) {
        this.f10447A = e();
        this.f10481y = G.L0(this.f10456J.c());
        this.f10448B = j5;
    }

    public boolean h(long j5) {
        return j5 > G.E(d(false), this.f10463g) || b();
    }

    public boolean i() {
        return ((AudioTrack) C0574a.e(this.f10459c)).getPlayState() == 3;
    }

    public boolean j(long j5) {
        return this.f10482z != -9223372036854775807L && j5 > 0 && this.f10456J.c() - this.f10482z >= 200;
    }

    public boolean k(long j5) {
        int playState = ((AudioTrack) C0574a.e(this.f10459c)).getPlayState();
        if (this.f10464h) {
            if (playState == 2) {
                this.f10472p = false;
                return false;
            }
            if (playState == 1 && e() == 0) {
                return false;
            }
        }
        boolean z4 = this.f10472p;
        boolean zH = h(j5);
        this.f10472p = zH;
        if (z4 && !zH && playState != 1) {
            this.f10457a.b(this.f10461e, G.h1(this.f10465i));
        }
        return true;
    }

    public boolean p() {
        r();
        if (this.f10481y == -9223372036854775807L) {
            ((f) C0574a.e(this.f10462f)).h();
            return true;
        }
        this.f10447A = e();
        return false;
    }

    public void q() {
        r();
        this.f10459c = null;
        this.f10462f = null;
    }

    public void s(AudioTrack audioTrack, boolean z4, int i5, int i6, int i7) {
        this.f10459c = audioTrack;
        this.f10460d = i6;
        this.f10461e = i7;
        this.f10462f = new f(audioTrack);
        this.f10463g = audioTrack.getSampleRate();
        this.f10464h = z4 && o(i5);
        boolean zC0 = G.C0(i5);
        this.f10473q = zC0;
        this.f10465i = zC0 ? G.T0(i7 / i6, this.f10463g) : -9223372036854775807L;
        this.f10476t = 0L;
        this.f10477u = 0L;
        this.f10454H = false;
        this.f10455I = 0L;
        this.f10478v = 0L;
        this.f10472p = false;
        this.f10481y = -9223372036854775807L;
        this.f10482z = -9223372036854775807L;
        this.f10474r = 0L;
        this.f10471o = 0L;
        this.f10466j = 1.0f;
    }

    public void t(float f5) {
        this.f10466j = f5;
        f fVar = this.f10462f;
        if (fVar != null) {
            fVar.h();
        }
        r();
    }

    public void u(InterfaceC0576c interfaceC0576c) {
        this.f10456J = interfaceC0576c;
    }

    public void v() {
        if (this.f10481y != -9223372036854775807L) {
            this.f10481y = G.L0(this.f10456J.c());
        }
        ((f) C0574a.e(this.f10462f)).h();
    }
}
