package n6;

import android.media.AudioTrack;
import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class m0 {
    private boolean A;
    private long B;
    private final a a;
    private final h6.g b;
    private final long[] c;
    private final AudioTrack d;
    private final int e;
    private final long f;
    private final boolean g;
    private w h;
    private float i;
    private long j;
    private long k;
    private long l;
    private Method m;
    private long n;
    private long o;
    private long p;
    private long q;
    private long r;
    private int s;
    private int t;
    private long u;
    private long v;
    private long w;
    private long x;
    private long y;
    private long z;

    public interface a {
        void onInvalidLatency(long j);

        void onPositionAdvancing(long j);

        void onPositionFramesMismatch(long j, long j2, long j3, long j4);

        void onSystemTimeUsMismatch(long j, long j2, long j3, long j4);
    }

    public m0(a aVar, h6.g gVar, AudioTrack audioTrack, int i, int i2, int i3) {
        this.a = (a) com.google.common.base.s.s(aVar);
        this.b = gVar;
        this.d = audioTrack;
        try {
            this.m = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.c = new long[10];
        this.z = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.h = new w(audioTrack, aVar);
        int sampleRate = audioTrack.getSampleRate();
        this.e = sampleRate;
        boolean zJ0 = h6.q0.J0(i);
        this.g = zJ0;
        this.f = zJ0 ? h6.q0.i1(i3 / i2, sampleRate) : -9223372036854775807L;
        this.q = 0L;
        this.r = 0L;
        this.A = false;
        this.B = 0L;
        this.u = -9223372036854775807L;
        this.v = -9223372036854775807L;
        this.o = 0L;
        this.n = 0L;
        this.i = 1.0f;
        this.j = -9223372036854775807L;
    }

    private long c() {
        if (this.u != -9223372036854775807L) {
            return Math.min(this.x, f());
        }
        long jElapsedRealtime = this.b.elapsedRealtime();
        if (jElapsedRealtime - this.p >= 5) {
            q(jElapsedRealtime);
            this.p = jElapsedRealtime;
        }
        return this.q + this.B + (this.r << 32);
    }

    private long d(long j) {
        long jI0;
        if (this.t == 0) {
            jI0 = this.u != -9223372036854775807L ? h6.q0.i1(f(), this.e) : e();
        } else {
            jI0 = h6.q0.i0(j + this.k, this.i);
        }
        long jMax = Math.max(0L, jI0 - this.n);
        return this.u != -9223372036854775807L ? Math.min(h6.q0.i1(this.x, this.e), jMax) : jMax;
    }

    private long e() {
        return h6.q0.i1(c(), this.e);
    }

    private long f() {
        if (((AudioTrack) com.google.common.base.s.s(this.d)).getPlayState() == 2) {
            return this.w;
        }
        return this.w + h6.q0.E(h6.q0.i0(h6.q0.U0(this.b.elapsedRealtime()) - this.u, this.i), this.e);
    }

    private void j() {
        long jNanoTime = this.b.nanoTime() / 1000;
        if (jNanoTime - this.l >= 30000) {
            long jE = e();
            if (jE != 0) {
                this.c[this.s] = h6.q0.o0(jE, this.i) - jNanoTime;
                this.s = (this.s + 1) % 10;
                int i = this.t;
                if (i < 10) {
                    this.t = i + 1;
                }
                this.l = jNanoTime;
                this.k = 0L;
                int i2 = 0;
                while (true) {
                    int i3 = this.t;
                    if (i2 >= i3) {
                        break;
                    }
                    this.k += this.c[i2] / ((long) i3);
                    i2++;
                }
            } else {
                return;
            }
        }
        this.h.i(jNanoTime, this.i, d(jNanoTime), l(jNanoTime));
    }

    private void k(long j) {
        long j2 = this.j;
        if (j2 == -9223372036854775807L || j < j2) {
            return;
        }
        long jCurrentTimeMillis = this.b.currentTimeMillis() - h6.q0.A1(h6.q0.o0(j - j2, this.i));
        this.j = -9223372036854775807L;
        this.a.onPositionAdvancing(jCurrentTimeMillis);
    }

    private boolean l(long j) {
        Method method;
        long j2 = this.n;
        if (this.g && (method = this.m) != null && j - this.o >= 500000) {
            try {
                long jIntValue = (((long) ((Integer) h6.q0.i((Integer) method.invoke(com.google.common.base.s.s(this.d), null))).intValue()) * 1000) - this.f;
                this.n = jIntValue;
                long jMax = Math.max(jIntValue, 0L);
                this.n = jMax;
                if (jMax > 10000000) {
                    this.a.onInvalidLatency(jMax);
                    this.n = 0L;
                }
            } catch (Exception unused) {
                this.m = null;
            }
            this.o = j;
        }
        return j2 != this.n;
    }

    private void n() {
        this.k = 0L;
        this.t = 0;
        this.s = 0;
        this.l = 0L;
        this.y = -9223372036854775807L;
        this.z = -9223372036854775807L;
    }

    private void q(long j) {
        AudioTrack audioTrack = (AudioTrack) com.google.common.base.s.s(this.d);
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (Build.VERSION.SDK_INT <= 29) {
            if (playbackHeadPosition == 0 && this.q > 0 && playState == 3) {
                if (this.v == -9223372036854775807L) {
                    this.v = j;
                    return;
                }
                return;
            }
            this.v = -9223372036854775807L;
        }
        long j2 = this.q;
        if (j2 > playbackHeadPosition) {
            if (this.A) {
                this.B += j2;
                this.A = false;
            } else {
                this.r++;
            }
        }
        this.q = playbackHeadPosition;
    }

    public void a() {
        this.A = true;
        this.h.d();
    }

    public long b() {
        AudioTrack audioTrack = (AudioTrack) com.google.common.base.s.s(this.d);
        if (audioTrack.getPlayState() == 3) {
            j();
        }
        long jNanoTime = this.b.nanoTime() / 1000;
        boolean zF = this.h.f();
        long jE = zF ? this.h.e(jNanoTime, this.i) : d(jNanoTime);
        int playState = audioTrack.getPlayState();
        if (playState != 3) {
            if (playState == 1) {
                k(jE);
            }
            return jE;
        }
        if (zF || !this.h.h()) {
            k(jE);
        }
        long j = this.z;
        if (j != -9223372036854775807L) {
            long j2 = jE - this.y;
            long jI0 = h6.q0.i0(jNanoTime - j, this.i);
            long j3 = this.y + jI0;
            long jAbs = Math.abs(j3 - jE);
            if (j2 != 0 && jAbs < 1000000) {
                long j4 = (jI0 * 10) / 100;
                jE = h6.q0.p(jE, j3 - j4, j3 + j4);
            }
        }
        this.z = jNanoTime;
        this.y = jE;
        return jE;
    }

    public void g(long j) {
        this.w = c();
        this.u = h6.q0.U0(this.b.elapsedRealtime());
        this.x = j;
    }

    public boolean h() {
        return ((AudioTrack) com.google.common.base.s.s(this.d)).getPlayState() == 3;
    }

    public boolean i(long j) {
        return this.v != -9223372036854775807L && j > 0 && this.b.elapsedRealtime() - this.v >= 200;
    }

    public void m() {
        n();
        if (this.u == -9223372036854775807L) {
            this.h.j();
        }
        this.w = c();
    }

    public void o(float f) {
        this.i = f;
        this.h.j();
        n();
    }

    public void p() {
        if (this.u != -9223372036854775807L) {
            this.u = h6.q0.U0(this.b.elapsedRealtime());
        }
        this.j = e();
        this.h.j();
    }
}
