package h6;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlayer;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.google.common.collect.b2;
import g6.k2;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class s0 implements v {
    private static final AtomicInteger f0 = new AtomicInteger();
    private x5.y A;
    private boolean B;
    private long C;
    private long D;
    private long E;
    private long F;
    private int G;
    private boolean H;
    private boolean I;
    private long J;
    private float K;
    private ByteBuffer L;
    private int M;
    private ByteBuffer N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private int T;
    private boolean U;
    private x5.d V;
    private AudioDeviceInfo W;
    private int X;
    private boolean Y;
    private long Z;
    private final Context a;
    private boolean a0;
    private final androidx.media3.common.audio.m b;
    private boolean b0;
    private final boolean c;
    private long c0;
    private final n0 d;
    private long d0;
    private final z0 e;
    private Handler e0;
    private final androidx.media3.common.audio.q f;
    private final y0 g;
    private final com.google.common.collect.j0<androidx.media3.common.audio.l> h;
    private final ArrayDeque<i> i;
    private final boolean j;
    private int k;
    private c l;
    private final j<v.c> m;
    private final j<v.f> n;
    private final ExoPlayer.a o;
    private k2 p;
    private v.d q;
    private g r;
    private g s;
    private androidx.media3.common.audio.k t;
    private h6.f u;
    private h6.f.InterfaceC0183f v;
    private h6.e w;
    private x5.c x;
    private i y;
    private i z;

    public interface b {
        h6.d a(androidx.media3.common.a aVar, x5.c cVar);
    }

    private final class c implements h6.e.a {
        private final h6.f.g a;

        @Override // h6.e.a
        public void a(long j) {
            if (equals(s0.this.l) && s0.this.q != null) {
                s0.this.q.a(j);
            }
        }

        @Override // h6.e.a
        public void b() {
            s0.f0.getAndDecrement();
            if (s0.this.q != null) {
                v.d dVar = s0.this.q;
                h6.f.g gVar = this.a;
                dVar.d(new v.a(gVar.a, gVar.b, gVar.c, gVar.d, gVar.e, gVar.f));
            }
        }

        @Override // h6.e.a
        public void c() {
            if (equals(s0.this.l) && s0.this.q != null) {
                s0.this.q.f(s0.this.s.e.f, z5.t0.F1(s0.this.s.d != -1 ? z5.t0.j1(s0.this.s.e.f / s0.this.s.d, ((h6.e) com.google.common.base.p.s(s0.this.w)).n()) : -9223372036854775807L), SystemClock.elapsedRealtime() - s0.this.Z);
            }
        }

        @Override // h6.e.a
        public void d() {
            if (equals(s0.this.l) && s0.this.q != null && s0.this.R) {
                s0.this.q.j();
            }
        }

        @Override // h6.e.a
        public void e() {
            if (equals(s0.this.l)) {
                s0.this.Q = true;
            }
        }

        private c(h6.f.g gVar) {
            this.a = gVar;
        }
    }

    public interface d {
        public static final d a = new t0.a().h();

        int a(int i, int i2, int i3, int i4, int i5, int i10, double d);
    }

    @Deprecated
    public interface e {
    }

    private static final class g {
        private final androidx.media3.common.a a;
        private final androidx.media3.common.a b;
        private final int c;
        private final int d;
        private final h6.f.g e;
        private final androidx.media3.common.audio.k f;

        /* JADX INFO: Access modifiers changed from: private */
        public v.a m() {
            h6.f.g gVar = this.e;
            return new v.a(gVar.a, gVar.b, gVar.c, gVar.d, gVar.e, gVar.f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean n(g gVar) {
            return gVar.e.equals(this.e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public g o(h6.f.g gVar) {
            return new g(this.a, this.b, this.c, this.d, gVar, this.f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long p(long j) {
            return z5.t0.j1(j, this.e.b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long q(long j) {
            return z5.t0.j1(j, this.a.H);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean r() {
            return Objects.equals(this.a.o, "audio/raw");
        }

        private g(androidx.media3.common.a aVar, androidx.media3.common.a aVar2, int i, int i2, h6.f.g gVar, androidx.media3.common.audio.k kVar) {
            this.a = aVar;
            this.b = aVar2;
            this.c = i;
            this.d = i2;
            this.e = gVar;
            this.f = kVar;
        }
    }

    public static class h implements androidx.media3.common.audio.m {
        private final androidx.media3.common.audio.l[] a;
        private final x0 b;
        private final androidx.media3.common.audio.p c;

        public h(androidx.media3.common.audio.l... lVarArr) {
            this(lVarArr, new x0(), new androidx.media3.common.audio.p());
        }

        public androidx.media3.common.audio.l[] a() {
            return this.a;
        }

        public x5.y b(x5.y yVar) {
            this.c.e(yVar.a);
            this.c.d(yVar.b);
            return yVar;
        }

        public long c() {
            return this.b.i();
        }

        public long d(long j) {
            return this.c.isActive() ? this.c.b(j) : j;
        }

        public boolean e(boolean z) {
            this.b.r(z);
            return z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public h(androidx.media3.common.audio.l[] lVarArr, x0 x0Var, androidx.media3.common.audio.p pVar) {
            androidx.media3.common.audio.l[] lVarArr2 = new androidx.media3.common.audio.l[lVarArr.length + 2];
            this.a = lVarArr2;
            System.arraycopy(lVarArr, 0, lVarArr2, 0, lVarArr.length);
            this.b = x0Var;
            this.c = pVar;
            lVarArr2[lVarArr.length] = x0Var;
            lVarArr2[lVarArr.length + 1] = pVar;
        }
    }

    private static final class i {
        public final x5.y a;
        public final long b;
        public final long c;
        public long d;

        private i(x5.y yVar, long j, long j2) {
            this.a = yVar;
            this.b = j;
            this.c = j2;
        }
    }

    private static final class j<T extends Exception> {
        private T a;
        private long b = -9223372036854775807L;
        private long c = -9223372036854775807L;

        public void a() {
            this.a = null;
            this.b = -9223372036854775807L;
            this.c = -9223372036854775807L;
        }

        public boolean b() {
            if (this.a == null) {
                return false;
            }
            return s0.c0() || SystemClock.elapsedRealtime() < this.c;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        public void c(T t) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.a == null) {
                this.a = t;
            }
            if (this.b == -9223372036854775807L && !s0.c0()) {
                this.b = 200 + jElapsedRealtime;
            }
            long j = this.b;
            if (j == -9223372036854775807L || jElapsedRealtime < j) {
                this.c = jElapsedRealtime + 50;
                return;
            }
            T t2 = this.a;
            if (t2 != t) {
                t2.addSuppressed(t);
            }
            T t3 = this.a;
            a();
            throw t3;
        }
    }

    public static /* synthetic */ void B(s0 s0Var) {
        v.d dVar = s0Var.q;
        if (dVar != null) {
            dVar.g();
        }
    }

    private void M(long j2) {
        x5.y yVarB;
        if (v0()) {
            yVarB = x5.y.d;
        } else {
            yVarB = t0() ? this.b.b(this.A) : x5.y.d;
            this.A = yVarB;
        }
        x5.y yVar = yVarB;
        this.B = t0() ? this.b.e(this.B) : false;
        this.i.add(new i(yVar, Math.max(0L, j2), this.s.p(Z())));
        s0();
        v.d dVar = this.q;
        if (dVar != null) {
            dVar.onSkipSilenceEnabledChanged(this.B);
        }
    }

    private long N(long j2) {
        while (!this.i.isEmpty() && j2 >= this.i.getFirst().c) {
            this.z = this.i.remove();
        }
        i iVar = this.z;
        long j3 = j2 - iVar.c;
        long jI0 = z5.t0.i0(j3, iVar.a.a);
        if (!this.i.isEmpty()) {
            i iVar2 = this.z;
            return iVar2.b + jI0 + iVar2.d;
        }
        long jD = this.b.d(j3);
        i iVar3 = this.z;
        long j4 = iVar3.b + jD;
        iVar3.d = jD - jI0;
        return j4;
    }

    private long O(long j2) {
        long jC = this.b.c();
        long jP = j2 + this.s.p(jC);
        long j3 = this.c0;
        if (jC > j3) {
            long jP2 = this.s.p(jC - j3);
            this.c0 = jC;
            a0(jP2);
        }
        return jP;
    }

    private h6.e P(h6.f.g gVar) throws v.c {
        try {
            return this.u.f(gVar);
        } catch (h6.f.e e2) {
            v.c cVar = new v.c(0, gVar.b, gVar.c, gVar.a, gVar.f, this.s.a, gVar.e, e2);
            v.d dVar = this.q;
            if (dVar == null) {
                throw cVar;
            }
            dVar.c(cVar);
            throw cVar;
        }
    }

    private h6.e Q() throws v.c {
        try {
            return P(this.s.e);
        } catch (v.c e2) {
            if (this.s.e.f > 1000000) {
                h6.f.g gVarL = this.s.e.a().o(1000000).l();
                try {
                    h6.e eVarP = P(gVarL);
                    this.s = this.s.o(gVarL);
                    return eVarP;
                } catch (v.c e3) {
                    e2.addSuppressed(e3);
                    g0();
                    throw e2;
                }
            }
            g0();
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a4  */
    private void R(long j2) throws Exception {
        v.d dVar;
        if (this.N == null || this.n.b()) {
            return;
        }
        int iRemaining = this.N.remaining();
        boolean z = true;
        try {
            boolean zL = this.w.l(this.N, this.M, j2);
            this.Z = SystemClock.elapsedRealtime();
            this.n.a();
            if (this.w.p()) {
                if (this.F > 0) {
                    this.b0 = false;
                }
                if (this.R && (dVar = this.q) != null && !zL && !this.b0) {
                    dVar.h();
                }
            }
            if (this.s.r()) {
                this.E += (long) (iRemaining - this.N.remaining());
            }
            if (zL) {
                if (!this.s.r()) {
                    com.google.common.base.p.y(this.N == this.L);
                    this.F += ((long) this.G) * ((long) this.M);
                }
                this.N = null;
            }
        } catch (h6.e.b e2) {
            if (!e2.b) {
                z = false;
            } else if (Z() <= 0) {
                if (this.w.p()) {
                    g0();
                } else {
                    z = false;
                }
            }
            v.f fVar = new v.f(e2.a, this.s.a, z);
            v.d dVar2 = this.q;
            if (dVar2 != null) {
                dVar2.c(fVar);
            }
            if (e2.b) {
                throw fVar;
            }
            this.n.c(fVar);
        }
    }

    private boolean S() throws Exception {
        ByteBuffer byteBuffer;
        if (!this.t.g()) {
            R(Long.MIN_VALUE);
            return this.N == null;
        }
        this.t.i();
        k0(Long.MIN_VALUE);
        return this.t.f() && ((byteBuffer = this.N) == null || !byteBuffer.hasRemaining());
    }

    private static int T(Context context) {
        return n0(context.getDeviceId());
    }

    private h6.f.c U(androidx.media3.common.a aVar) {
        return V(aVar, -1);
    }

    private h6.f.c V(androidx.media3.common.a aVar, int i2) {
        return new h6.f.c.a(aVar).l(this.x).n(this.c).p(this.j).o(this.k != 0).s(this.W).m(this.T).q(this.Y).r(i2).t(this.X).k();
    }

    static int W(int i2, ByteBuffer byteBuffer) {
        if (i2 == 20) {
            return e7.l0.h(byteBuffer);
        }
        if (i2 != 30) {
            switch (i2) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int iM = e7.j0.m(z5.t0.P(byteBuffer, byteBuffer.position()));
                    if (iM != -1) {
                        return iM;
                    }
                    throw new IllegalArgumentException();
                case 10:
                    return BmLocated.HALF_TOP;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i2) {
                        case 14:
                            int iB = e7.b.b(byteBuffer);
                            if (iB == -1) {
                                return 0;
                            }
                            return e7.b.i(byteBuffer, iB) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return BmLocated.HALF_TOP;
                        case 17:
                            return e7.c.f(byteBuffer);
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException("Unexpected audio encoding: " + i2);
                    }
                    break;
            }
            return e7.b.e(byteBuffer);
        }
        return e7.p.g(byteBuffer);
    }

    private static int X(int i2) {
        int iB = e7.t.b(i2);
        com.google.common.base.p.y(iB != -2147483647);
        return iB;
    }

    private long Y() {
        return this.s.r() ? this.C / ((long) this.s.c) : this.D;
    }

    private long Z() {
        return this.s.r() ? z5.t0.l(this.E, this.s.d) : this.F;
    }

    private void a0(long j2) {
        this.d0 += j2;
        if (this.e0 == null) {
            this.e0 = new Handler(Looper.myLooper());
        }
        this.e0.removeCallbacksAndMessages(null);
        this.e0.postDelayed(new Runnable() { // from class: h6.r0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i0();
            }
        }, 100L);
    }

    private boolean b0(long j2) {
        return j2 > z5.t0.E(this.w.h(), ((h6.e) com.google.common.base.p.s(this.w)).n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c0() {
        return f0.get() > 0;
    }

    private boolean d0() throws v.c {
        if (this.m.b()) {
            return false;
        }
        this.w = Q();
        c cVar = new c(this.s.e);
        this.l = cVar;
        this.w.m(cVar);
        ExoPlayer.a aVar = this.o;
        if (aVar != null) {
            aVar.o(this.w.p());
        }
        if (this.w.p() && this.s.e.k) {
            this.w.f(this.s.a.J, this.s.a.K);
        }
        k2 k2Var = this.p;
        if (k2Var != null) {
            this.w.g(k2Var);
        }
        r0();
        int i2 = this.V.a;
        if (i2 != 0) {
            this.w.j(i2);
            this.w.o(this.V.b);
        }
        AudioDeviceInfo audioDeviceInfo = this.W;
        if (audioDeviceInfo != null) {
            this.w.setPreferredDevice(audioDeviceInfo);
        }
        this.I = true;
        int audioSessionId = this.w.getAudioSessionId();
        boolean z = audioSessionId != this.T;
        this.T = audioSessionId;
        v.d dVar = this.q;
        if (dVar != null) {
            dVar.b(this.s.m());
            if (z) {
                this.U = true;
                g gVar = this.s;
                this.s = gVar.o(gVar.e.a().n(this.T).l());
                g gVar2 = this.r;
                if (gVar2 != null) {
                    this.r = gVar2.o(gVar2.e.a().n(this.T).l());
                }
                this.q.onAudioSessionIdChanged(this.T);
            }
        }
        return true;
    }

    private boolean e0() {
        return this.w != null;
    }

    private void f0() {
        if (this.v != null || this.a == null) {
            return;
        }
        h6.f.InterfaceC0183f interfaceC0183f = new h6.f.InterfaceC0183f() { // from class: h6.q0
            @Override // h6.f.InterfaceC0183f
            public final void a() {
                s0.B(this.a);
            }
        };
        this.v = interfaceC0183f;
        this.u.i(interfaceC0183f);
    }

    private void g0() {
        if (this.s.e.e) {
            this.a0 = true;
        }
    }

    private ByteBuffer h0(ByteBuffer byteBuffer) {
        if (this.s.r()) {
            int iE = (int) z5.t0.E(z5.t0.U0(20L), this.s.e.b);
            long jZ = Z();
            if (jZ < iE) {
                return w0.a(byteBuffer, this.s.e.a, this.s.d, (int) jZ, iE);
            }
        }
        return byteBuffer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0() {
        if (this.d0 >= androidx.media3.exoplayer.upstream.j.DEFAULT_LOCATION_EXCLUSION_MS) {
            this.q.e();
            this.d0 = 0L;
        }
    }

    private void j0() {
        if (this.P) {
            return;
        }
        this.P = true;
        if (this.w.p()) {
            this.Q = false;
        }
        this.w.stop();
    }

    private void k0(long j2) throws Exception {
        R(j2);
        if (this.N != null) {
            return;
        }
        if (!this.t.g()) {
            ByteBuffer byteBuffer = this.L;
            if (byteBuffer != null) {
                q0(byteBuffer);
                R(j2);
                return;
            }
            return;
        }
        while (!this.t.f()) {
            do {
                ByteBuffer byteBufferE = this.t.e();
                if (byteBufferE.hasRemaining()) {
                    q0(byteBufferE);
                    R(j2);
                } else {
                    ByteBuffer byteBuffer2 = this.L;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.t.j(this.L);
                    }
                }
            } while (this.N == null);
            return;
        }
    }

    private void l0() {
        if (this.s != null) {
            g gVar = this.r;
            if (gVar != null) {
                this.s = gVar;
                this.r = null;
            }
            try {
                this.s = new g(this.s.a, this.s.b, this.s.c, this.s.d, this.u.g(U(this.s.b)), this.s.f);
            } catch (h6.f.b e2) {
                throw new IllegalStateException(new v.b(e2, this.s.a));
            }
        }
        flush();
    }

    private void m0() {
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        this.F = 0L;
        this.b0 = false;
        this.G = 0;
        this.z = new i(this.A, 0L, 0L);
        this.J = 0L;
        this.y = null;
        this.i.clear();
        this.L = null;
        this.M = 0;
        this.N = null;
        this.P = false;
        this.O = false;
        this.Q = false;
        this.e.b();
        s0();
    }

    private static int n0(int i2) {
        if (i2 == 0 || i2 == -1) {
            return -1;
        }
        return i2;
    }

    private void o0() {
        if (e0()) {
            this.w.b(this.A);
            this.A = this.w.c();
        }
    }

    private void p0(x5.y yVar) {
        i iVar = new i(yVar, -9223372036854775807L, -9223372036854775807L);
        if (e0()) {
            this.y = iVar;
        } else {
            this.z = iVar;
        }
    }

    private void q0(ByteBuffer byteBuffer) {
        com.google.common.base.p.y(this.N == null);
        if (byteBuffer.hasRemaining()) {
            this.N = h0(byteBuffer);
        }
    }

    private void r0() {
        if (e0()) {
            this.w.d(this.K);
        }
    }

    private void s0() {
        androidx.media3.common.audio.k kVar = this.s.f;
        this.t = kVar;
        kVar.b();
    }

    private boolean t0() {
        return (this.Y || !this.s.r() || u0(this.s.a.I)) ? false : true;
    }

    private boolean u0(int i2) {
        return this.c && z5.t0.I0(i2);
    }

    private boolean v0() {
        g gVar = this.s;
        return gVar != null && gVar.e.j;
    }

    @Override // h6.v
    public void A(boolean z) {
        this.B = z;
        p0(v0() ? x5.y.d : this.A);
    }

    @Override // h6.v
    public boolean a(androidx.media3.common.a aVar) {
        return o(aVar) != 0;
    }

    @Override // h6.v
    public void b(x5.y yVar) {
        this.A = new x5.y(z5.t0.n(yVar.a, 0.1f, 8.0f), z5.t0.n(yVar.b, 0.1f, 8.0f));
        if (v0()) {
            o0();
        } else {
            p0(yVar);
        }
    }

    @Override // h6.v
    public x5.y c() {
        return this.A;
    }

    @Override // h6.v
    public void d(float f2) {
        if (this.K != f2) {
            this.K = f2;
            r0();
        }
    }

    @Override // h6.v
    public void e(z5.i iVar) {
        this.u.e(iVar);
    }

    @Override // h6.v
    public void f(int i2, int i3) {
        g gVar;
        h6.e eVar = this.w;
        if (eVar == null || !eVar.p() || (gVar = this.s) == null || !gVar.e.k) {
            return;
        }
        this.w.f(i2, i3);
    }

    @Override // h6.v
    public void flush() {
        if (e0()) {
            m0();
            this.l = null;
            g gVar = this.r;
            if (gVar != null) {
                this.s = gVar;
                this.r = null;
            }
            f0.incrementAndGet();
            this.w.release();
            this.w = null;
        }
        this.n.a();
        this.m.a();
        this.c0 = 0L;
        this.d0 = 0L;
        Handler handler = this.e0;
        if (handler != null) {
            ((Handler) com.google.common.base.p.s(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // h6.v
    public void g(k2 k2Var) {
        this.p = k2Var;
    }

    @Override // h6.v
    public long h() {
        if (e0()) {
            return this.s.r() ? this.s.p(this.w.q()) : z5.t0.n1(this.w.q(), 1000000L, X(this.s.e.a), RoundingMode.DOWN);
        }
        return -9223372036854775807L;
    }

    @Override // h6.v
    public void i(int i2) {
        com.google.common.base.p.y(true);
        this.k = i2;
    }

    @Override // h6.v
    public boolean isEnded() {
        if (e0()) {
            return this.O && !r();
        }
        return true;
    }

    @Override // h6.v
    public void j() {
        if (this.Y) {
            this.Y = false;
            l0();
        }
    }

    @Override // h6.v
    public void k(int i2) {
        int iN0 = n0(i2);
        if (this.X == iN0) {
            return;
        }
        this.X = iN0;
        l0();
    }

    @Override // h6.v
    public void l(androidx.media3.common.a aVar, int i2, int[] iArr) throws v.b {
        androidx.media3.common.audio.k kVar;
        androidx.media3.common.a aVar2;
        int i3;
        int iN0;
        f0();
        if ("audio/raw".equals(aVar.o)) {
            com.google.common.base.p.d(z5.t0.J0(aVar.I));
            int iN1 = z5.t0.n0(aVar.I, aVar.G);
            com.google.common.collect.j0.a aVar3 = new com.google.common.collect.j0.a();
            aVar3.k(this.h);
            if (u0(aVar.I)) {
                aVar3.i(this.g);
            } else {
                aVar3.i(this.f);
                aVar3.j(this.b.a());
            }
            kVar = new androidx.media3.common.audio.k(aVar3.m());
            if (kVar.equals(this.t)) {
                kVar = this.t;
            }
            this.e.c(aVar.J, aVar.K);
            this.d.a(iArr);
            try {
                androidx.media3.common.audio.l.a aVarA = kVar.a(new androidx.media3.common.audio.l.a(aVar));
                androidx.media3.common.a aVarP = aVar.b().s0(aVarA.c).z0(aVarA.a).T(aVarA.b).P();
                iN0 = z5.t0.n0(aVarA.c, aVarA.b);
                i3 = iN1;
                aVar2 = aVarP;
            } catch (androidx.media3.common.audio.l.c e2) {
                throw new v.b((Throwable) e2, aVar);
            }
        } else {
            kVar = new androidx.media3.common.audio.k(com.google.common.collect.j0.w());
            aVar2 = aVar;
            i3 = -1;
            iN0 = -1;
        }
        androidx.media3.common.audio.k kVar2 = kVar;
        if (i2 == 0) {
            i2 = -1;
        }
        h6.f.c cVarV = V(aVar2, i2);
        try {
            h6.f.g gVarG = this.u.g(cVarV);
            if (gVarG.a == 0) {
                throw new v.b("Invalid output encoding (isOffload=" + gVarG.e + ")", cVarV.a);
            }
            if (gVarG.c == 0) {
                throw new v.b("Invalid output channel config (isOffload=" + gVarG.e + ")", cVarV.a);
            }
            this.a0 = false;
            g gVar = new g(aVar, aVar2, i3, iN0, gVarG, kVar2);
            if (e0()) {
                this.r = gVar;
            } else {
                this.s = gVar;
            }
        } catch (h6.f.b e3) {
            throw new v.b(e3, aVar);
        }
    }

    @Override // h6.v
    public void m() {
        com.google.common.base.p.y(this.S);
        if (this.Y) {
            return;
        }
        this.Y = true;
        l0();
    }

    @Override // h6.v
    public void n(x5.c cVar) {
        if (this.x.equals(cVar)) {
            return;
        }
        this.x = cVar;
        if (this.Y) {
            return;
        }
        l0();
    }

    @Override // h6.v
    public int o(androidx.media3.common.a aVar) {
        boolean z;
        if (z5.t0.J0(aVar.I)) {
            boolean zU0 = u0(aVar.I);
            if (!zU0 || aVar.I == 4) {
                z = false;
            } else {
                aVar = aVar.b().s0(4).P();
                z = true;
            }
            if (!zU0 && aVar.I != 2) {
                aVar = aVar.b().s0(2).P();
                z = true;
            }
        } else {
            z = false;
        }
        int i2 = this.u.h(U(aVar)).d;
        if (i2 == 1) {
            return 1;
        }
        if (i2 != 2) {
            return 0;
        }
        return z ? 1 : 2;
    }

    @Override // h6.v
    public void p(v.d dVar) {
        this.q = dVar;
    }

    @Override // h6.v
    public void pause() {
        this.R = false;
        if (e0()) {
            this.w.pause();
        }
    }

    @Override // h6.v
    public void play() {
        this.R = true;
        if (e0()) {
            this.w.play();
        }
    }

    @Override // h6.v
    public h6.d q(androidx.media3.common.a aVar) {
        if (this.a0) {
            return h6.d.d;
        }
        h6.f.d dVarH = this.u.h(U(aVar));
        return new h6.d.b().e(dVarH.a).f(dVarH.b).g(dVarH.c).d();
    }

    @Override // h6.v
    public boolean r() {
        if (e0()) {
            return !(this.w.p() && this.Q) && b0(Z());
        }
        return false;
    }

    @Override // h6.v
    public void release() {
        this.u.release();
    }

    @Override // h6.v
    public void reset() {
        flush();
        b2 b2VarH = this.h.h();
        while (b2VarH.hasNext()) {
            ((androidx.media3.common.audio.l) b2VarH.next()).reset();
        }
        this.f.reset();
        this.g.reset();
        androidx.media3.common.audio.k kVar = this.t;
        if (kVar != null) {
            kVar.k();
        }
        this.R = false;
        this.a0 = false;
    }

    @Override // h6.v
    public void s(int i2) {
        if (this.U) {
            if (this.T != i2) {
                return;
            } else {
                this.U = false;
            }
        }
        if (this.T != i2) {
            this.T = i2;
            this.S = i2 != 0;
            l0();
        }
    }

    @Override // h6.v
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.W = audioDeviceInfo;
        h6.e eVar = this.w;
        if (eVar != null) {
            eVar.setPreferredDevice(audioDeviceInfo);
        }
    }

    @Override // h6.v
    public void t(h6.f fVar) {
        if (fVar.equals(this.u)) {
            return;
        }
        this.u.release();
        this.u = fVar;
        h6.f.InterfaceC0183f interfaceC0183f = this.v;
        if (interfaceC0183f != null) {
            fVar.i(interfaceC0183f);
        }
        l0();
    }

    @Override // h6.v
    public void u(x5.d dVar) {
        if (this.V.equals(dVar)) {
            return;
        }
        int i2 = dVar.a;
        float f2 = dVar.b;
        h6.e eVar = this.w;
        if (eVar != null) {
            if (this.V.a != i2) {
                eVar.j(i2);
            }
            if (i2 != 0) {
                this.w.o(f2);
            }
        }
        this.V = dVar;
    }

    @Override // h6.v
    public boolean v(ByteBuffer byteBuffer, long j2, int i2) throws Exception {
        ByteBuffer byteBuffer2 = this.L;
        com.google.common.base.p.d(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.r != null) {
            if (!S()) {
                return false;
            }
            if (this.r.n(this.s)) {
                this.s = this.r;
                this.r = null;
                h6.e eVar = this.w;
                if (eVar != null && eVar.p() && this.s.e.k) {
                    this.w.k();
                    this.w.f(this.s.a.J, this.s.a.K);
                    this.b0 = true;
                }
            } else {
                j0();
                if (r()) {
                    return false;
                }
                flush();
            }
            M(j2);
        }
        if (!e0()) {
            try {
                if (!d0()) {
                    return false;
                }
            } catch (v.c e2) {
                if (e2.b) {
                    throw e2;
                }
                this.m.c(e2);
                return false;
            }
        }
        this.m.a();
        if (this.I) {
            this.J = Math.max(0L, j2);
            this.H = false;
            this.I = false;
            if (v0()) {
                o0();
            }
            M(j2);
            if (this.R) {
                play();
            }
        }
        if (this.L == null) {
            com.google.common.base.p.d(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.s.r() && this.G == 0) {
                int iW = W(this.s.e.a, byteBuffer);
                this.G = iW;
                if (iW == 0) {
                    return true;
                }
            }
            if (this.y != null) {
                if (!S()) {
                    return false;
                }
                M(j2);
                this.y = null;
            }
            long jQ = this.J + this.s.q(Y() - this.e.a());
            if (!this.H && Math.abs(jQ - j2) > 200000) {
                v.d dVar = this.q;
                if (dVar != null) {
                    dVar.c(new v.e(j2, jQ));
                }
                this.H = true;
            }
            if (this.H) {
                if (!S()) {
                    return false;
                }
                long j3 = j2 - jQ;
                this.J += j3;
                this.H = false;
                M(j2);
                v.d dVar2 = this.q;
                if (dVar2 != null && j3 != 0) {
                    dVar2.i();
                }
            }
            if (this.s.r()) {
                this.C += (long) byteBuffer.remaining();
            } else {
                this.D += ((long) this.G) * ((long) i2);
            }
            this.L = byteBuffer;
            this.M = i2;
        }
        k0(j2);
        if (!this.L.hasRemaining()) {
            this.L = null;
            this.M = 0;
            return true;
        }
        if (!this.w.i()) {
            return false;
        }
        z5.v.h("DefaultAudioSink", "Resetting stalled audio output");
        flush();
        return true;
    }

    @Override // h6.v
    public void w() throws v.f {
        if (!this.O && e0() && S()) {
            j0();
            this.O = true;
        }
    }

    @Override // h6.v
    public long x(boolean z) {
        if (!e0() || this.I) {
            return Long.MIN_VALUE;
        }
        return O(N(Math.min(this.w.h(), this.s.p(Z()))));
    }

    @Override // h6.v
    public void z() {
        this.H = true;
    }

    private s0(f fVar) {
        this.a = fVar.a == null ? null : fVar.a.getApplicationContext();
        this.x = x5.c.i;
        this.b = fVar.c;
        this.c = fVar.d;
        this.j = fVar.e;
        this.k = 0;
        this.u = fVar.h;
        n0 n0Var = new n0();
        this.d = n0Var;
        z0 z0Var = new z0();
        this.e = z0Var;
        this.f = new androidx.media3.common.audio.q();
        this.g = new y0();
        this.h = com.google.common.collect.j0.z(z0Var, n0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new x5.d(0, 0.0f);
        x5.y yVar = x5.y.d;
        this.z = new i(yVar, 0L, 0L);
        this.A = yVar;
        this.B = false;
        this.i = new ArrayDeque<>();
        this.m = new j<>();
        this.n = new j<>();
        this.o = fVar.j;
        this.X = (Build.VERSION.SDK_INT < 34 || fVar.a == null) ? -1 : T(fVar.a);
    }

    public static final class f {
        private final Context a;
        private h6.b b;
        private androidx.media3.common.audio.m c;
        private boolean d;
        private boolean e;
        private boolean f;
        private d g;
        private h6.f h;
        private b i;
        private ExoPlayer.a j;

        @Deprecated
        public f() {
            this.a = null;
            this.b = h6.b.c;
        }

        public s0 g() {
            com.google.common.base.p.y(!this.f);
            this.f = true;
            if (this.c == null) {
                this.c = new h(new androidx.media3.common.audio.l[0]);
            }
            if (this.h == null) {
                if (this.i == null) {
                    this.i = new p0(this.a);
                }
                if (this.g == null) {
                    this.g = d.a;
                }
                this.h = new l0.b(this.a).h(this.a != null ? null : this.b).i(this.i).j(this.g).k(null).g();
            } else {
                com.google.common.base.p.y(this.i == null);
                com.google.common.base.p.y(this.g == null);
                com.google.common.base.p.y(true);
            }
            return new s0(this);
        }

        @Deprecated
        public f h(h6.b bVar) {
            com.google.common.base.p.s(bVar);
            this.b = bVar;
            return this;
        }

        public f i(androidx.media3.common.audio.m mVar) {
            com.google.common.base.p.s(mVar);
            this.c = mVar;
            return this;
        }

        public f j(androidx.media3.common.audio.l[] lVarArr) {
            com.google.common.base.p.s(lVarArr);
            return i(new h(lVarArr));
        }

        public f k(boolean z) {
            this.e = z;
            return this;
        }

        public f l(boolean z) {
            this.d = z;
            return this;
        }

        public f(Context context) {
            this.a = context;
            this.b = h6.b.c;
        }
    }
}
