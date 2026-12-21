package androidx.media3.exoplayer.audio;

import M0.C1466a;
import M0.G;
import M0.InterfaceC1468c;
import android.media.AudioTrack;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: AudioTrackPositionTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class g {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f19799A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f19800B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f19801C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f19802D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f19803E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f19804F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f19805G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f19806H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f19807I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private InterfaceC1468c f19808J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f19809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f19810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AudioTrack f19811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f19814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f19815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f19816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f19817i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f19818j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f19819k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f19820l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f19821m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Method f19822n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f19823o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f19824p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f19825q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f19826r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f19827s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f19828t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f19829u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f19830v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f19831w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f19832x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f19833y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f19834z;

    /* JADX INFO: compiled from: AudioTrackPositionTracker.java */
    public interface a {
        void a(long j10);

        void b(int i10, long j10);

        void c(long j10);

        void d(long j10, long j11, long j12, long j13);

        void e(long j10, long j11, long j12, long j13);
    }

    public g(a aVar) {
        this.f19809a = (a) C1466a.e(aVar);
        try {
            this.f19822n = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f19810b = new long[10];
        this.f19808J = InterfaceC1468c.f7416a;
    }

    private boolean b() {
        return this.f19816h && ((AudioTrack) C1466a.e(this.f19811c)).getPlayState() == 2 && e() == 0;
    }

    private long e() {
        long jC = this.f19808J.c();
        if (this.f19833y != -9223372036854775807L) {
            if (((AudioTrack) C1466a.e(this.f19811c)).getPlayState() == 2) {
                return this.f19799A;
            }
            return Math.min(this.f19800B, this.f19799A + G.E(G.b0(G.L0(jC) - this.f19833y, this.f19818j), this.f19815g));
        }
        if (jC - this.f19827s >= 5) {
            w(jC);
            this.f19827s = jC;
        }
        return this.f19828t + this.f19807I + (this.f19829u << 32);
    }

    private long f() {
        return G.T0(e(), this.f19815g);
    }

    private void l(long j10) {
        f fVar = (f) C1466a.e(this.f19814f);
        if (fVar.f(j10)) {
            long jD = fVar.d();
            long jC = fVar.c();
            long jF = f();
            if (Math.abs(jD - j10) > 5000000) {
                this.f19809a.e(jC, jD, j10, jF);
                fVar.g();
            } else if (Math.abs(G.T0(jC, this.f19815g) - jF) <= 5000000) {
                fVar.a();
            } else {
                this.f19809a.d(jC, jD, j10, jF);
                fVar.g();
            }
        }
    }

    private void m() {
        long jB = this.f19808J.b() / 1000;
        if (jB - this.f19821m >= 30000) {
            long jF = f();
            if (jF != 0) {
                this.f19810b[this.f19831w] = G.g0(jF, this.f19818j) - jB;
                this.f19831w = (this.f19831w + 1) % 10;
                int i10 = this.f19832x;
                if (i10 < 10) {
                    this.f19832x = i10 + 1;
                }
                this.f19821m = jB;
                this.f19820l = 0L;
                int i11 = 0;
                while (true) {
                    int i12 = this.f19832x;
                    if (i11 >= i12) {
                        break;
                    }
                    this.f19820l += this.f19810b[i11] / ((long) i12);
                    i11++;
                }
            } else {
                return;
            }
        }
        if (this.f19816h) {
            return;
        }
        l(jB);
        n(jB);
    }

    private void n(long j10) {
        Method method;
        if (!this.f19825q || (method = this.f19822n) == null || j10 - this.f19826r < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) G.h((Integer) method.invoke(C1466a.e(this.f19811c), new Object[0]))).intValue()) * 1000) - this.f19817i;
            this.f19823o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f19823o = jMax;
            if (jMax > 5000000) {
                this.f19809a.c(jMax);
                this.f19823o = 0L;
            }
        } catch (Exception unused) {
            this.f19822n = null;
        }
        this.f19826r = j10;
    }

    private static boolean o(int i10) {
        if (G.f7399a < 23) {
            return i10 == 5 || i10 == 6;
        }
        return false;
    }

    private void r() {
        this.f19820l = 0L;
        this.f19832x = 0;
        this.f19831w = 0;
        this.f19821m = 0L;
        this.f19802D = 0L;
        this.f19805G = 0L;
        this.f19819k = false;
    }

    private void w(long j10) {
        AudioTrack audioTrack = (AudioTrack) C1466a.e(this.f19811c);
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f19816h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f19830v = this.f19828t;
            }
            playbackHeadPosition += this.f19830v;
        }
        if (G.f7399a <= 29) {
            if (playbackHeadPosition == 0 && this.f19828t > 0 && playState == 3) {
                if (this.f19834z == -9223372036854775807L) {
                    this.f19834z = j10;
                    return;
                }
                return;
            }
            this.f19834z = -9223372036854775807L;
        }
        long j11 = this.f19828t;
        if (j11 > playbackHeadPosition) {
            if (this.f19806H) {
                this.f19807I += j11;
                this.f19806H = false;
            } else {
                this.f19829u++;
            }
        }
        this.f19828t = playbackHeadPosition;
    }

    public void a() {
        this.f19806H = true;
        f fVar = this.f19814f;
        if (fVar != null) {
            fVar.b();
        }
    }

    public int c(long j10) {
        return this.f19813e - ((int) (j10 - (e() * ((long) this.f19812d))));
    }

    public long d(boolean z10) {
        long jF;
        if (((AudioTrack) C1466a.e(this.f19811c)).getPlayState() == 3) {
            m();
        }
        long jB = this.f19808J.b() / 1000;
        f fVar = (f) C1466a.e(this.f19814f);
        boolean zE = fVar.e();
        if (zE) {
            jF = G.T0(fVar.c(), this.f19815g) + G.b0(jB - fVar.d(), this.f19818j);
        } else {
            jF = this.f19832x == 0 ? f() : G.b0(this.f19820l + jB, this.f19818j);
            if (!z10) {
                jF = Math.max(0L, jF - this.f19823o);
            }
        }
        if (this.f19803E != zE) {
            this.f19805G = this.f19802D;
            this.f19804F = this.f19801C;
        }
        long j10 = jB - this.f19805G;
        if (j10 < 1000000) {
            long jB0 = this.f19804F + G.b0(j10, this.f19818j);
            long j11 = (j10 * 1000) / 1000000;
            jF = ((jF * j11) + ((1000 - j11) * jB0)) / 1000;
        }
        if (!this.f19819k) {
            long j12 = this.f19801C;
            if (jF > j12) {
                this.f19819k = true;
                this.f19809a.a(this.f19808J.a() - G.h1(G.g0(G.h1(jF - j12), this.f19818j)));
            }
        }
        this.f19802D = jB;
        this.f19801C = jF;
        this.f19803E = zE;
        return jF;
    }

    public void g(long j10) {
        this.f19799A = e();
        this.f19833y = G.L0(this.f19808J.c());
        this.f19800B = j10;
    }

    public boolean h(long j10) {
        return j10 > G.E(d(false), this.f19815g) || b();
    }

    public boolean i() {
        return ((AudioTrack) C1466a.e(this.f19811c)).getPlayState() == 3;
    }

    public boolean j(long j10) {
        return this.f19834z != -9223372036854775807L && j10 > 0 && this.f19808J.c() - this.f19834z >= 200;
    }

    public boolean k(long j10) {
        int playState = ((AudioTrack) C1466a.e(this.f19811c)).getPlayState();
        if (this.f19816h) {
            if (playState == 2) {
                this.f19824p = false;
                return false;
            }
            if (playState == 1 && e() == 0) {
                return false;
            }
        }
        boolean z10 = this.f19824p;
        boolean zH = h(j10);
        this.f19824p = zH;
        if (z10 && !zH && playState != 1) {
            this.f19809a.b(this.f19813e, G.h1(this.f19817i));
        }
        return true;
    }

    public boolean p() {
        r();
        if (this.f19833y == -9223372036854775807L) {
            ((f) C1466a.e(this.f19814f)).h();
            return true;
        }
        this.f19799A = e();
        return false;
    }

    public void q() {
        r();
        this.f19811c = null;
        this.f19814f = null;
    }

    public void s(AudioTrack audioTrack, boolean z10, int i10, int i11, int i12) {
        this.f19811c = audioTrack;
        this.f19812d = i11;
        this.f19813e = i12;
        this.f19814f = new f(audioTrack);
        this.f19815g = audioTrack.getSampleRate();
        this.f19816h = z10 && o(i10);
        boolean zC0 = G.C0(i10);
        this.f19825q = zC0;
        this.f19817i = zC0 ? G.T0(i12 / i11, this.f19815g) : -9223372036854775807L;
        this.f19828t = 0L;
        this.f19829u = 0L;
        this.f19806H = false;
        this.f19807I = 0L;
        this.f19830v = 0L;
        this.f19824p = false;
        this.f19833y = -9223372036854775807L;
        this.f19834z = -9223372036854775807L;
        this.f19826r = 0L;
        this.f19823o = 0L;
        this.f19818j = 1.0f;
    }

    public void t(float f10) {
        this.f19818j = f10;
        f fVar = this.f19814f;
        if (fVar != null) {
            fVar.h();
        }
        r();
    }

    public void u(InterfaceC1468c interfaceC1468c) {
        this.f19808J = interfaceC1468c;
    }

    public void v() {
        if (this.f19833y != -9223372036854775807L) {
            this.f19833y = G.L0(this.f19808J.c());
        }
        ((f) C1466a.e(this.f19814f)).h();
    }
}
