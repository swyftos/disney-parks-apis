package n6;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.d3;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import m6.k2;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class r0 implements v {
    private static final AtomicInteger f0 = new AtomicInteger();
    private e6.y A;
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
    private e6.d V;
    private AudioDeviceInfo W;
    private int X;
    private boolean Y;
    private long Z;
    private final Context a;
    private boolean a0;
    private final f6.m b;
    private boolean b0;
    private final boolean c;
    private long c0;
    private final n0 d;
    private long d0;
    private final y0 e;
    private Handler e0;
    private final f6.q f;
    private final x0 g;
    private final com.google.common.collect.v0<f6.l> h;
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
    private f6.k t;
    private n6.f u;
    private n6.f.InterfaceC0268f v;
    private n6.e w;
    private e6.c x;
    private i y;
    private i z;

    public interface b {
        n6.d a(androidx.media3.common.a aVar, e6.c cVar);
    }

    private final class c implements n6.e.a {
        private final n6.f.g a;

        @Override // n6.e.a
        public void a() {
            if (equals(r0.this.l) && r0.this.q != null) {
                r0.this.q.onUnderrun(r0.this.s.e.f, h6.q0.A1(r0.this.s.d != -1 ? h6.q0.i1(r0.this.s.e.f / r0.this.s.d, ((n6.e) com.google.common.base.s.s(r0.this.w)).d()) : -9223372036854775807L), SystemClock.elapsedRealtime() - r0.this.Z);
            }
        }

        @Override // n6.e.a
        public void b() {
            if (equals(r0.this.l) && r0.this.q != null && r0.this.R) {
                r0.this.q.onOffloadBufferEmptying();
            }
        }

        @Override // n6.e.a
        public void c() {
            if (equals(r0.this.l)) {
                r0.this.Q = true;
            }
        }

        @Override // n6.e.a
        public void onPositionAdvancing(long j) {
            if (equals(r0.this.l) && r0.this.q != null) {
                r0.this.q.onPositionAdvancing(j);
            }
        }

        @Override // n6.e.a
        public void onReleased() {
            r0.f0.getAndDecrement();
            if (r0.this.q != null) {
                v.d dVar = r0.this.q;
                n6.f.g gVar = this.a;
                dVar.a(new v.a(gVar.a, gVar.b, gVar.c, gVar.d, gVar.e, gVar.f));
            }
        }

        private c(n6.f.g gVar) {
            this.a = gVar;
        }
    }

    public interface d {
        public static final d a = new s0.a().h();

        int a(int i, int i2, int i3, int i4, int i5, int i10, double d);
    }

    @Deprecated
    public interface e {
    }

    public static final class f {
        private final Context a;
        private n6.b b = n6.b.c;
        private f6.m c;
        private boolean d;
        private boolean e;
        private boolean f;
        private d g;
        private n6.f h;
        private b i;
        private ExoPlayer.a j;

        public f(Context context) {
            this.a = context;
        }

        public r0 g() {
            com.google.common.base.s.y(!this.f);
            this.f = true;
            if (this.c == null) {
                this.c = new h(new f6.l[0]);
            }
            if (this.h == null) {
                if (this.i == null) {
                    this.i = new o0(this.a);
                }
                if (this.g == null) {
                    this.g = d.a;
                }
                this.h = new l0.b(this.a).h(this.a != null ? null : this.b).i(this.i).j(this.g).k(null).g();
            } else {
                com.google.common.base.s.y(this.i == null);
                com.google.common.base.s.y(this.g == null);
                com.google.common.base.s.y(true);
            }
            return new r0(this);
        }

        public f h(boolean z) {
            this.e = z;
            return this;
        }

        public f i(boolean z) {
            this.d = z;
            return this;
        }
    }

    private static final class g {
        private final androidx.media3.common.a a;
        private final androidx.media3.common.a b;
        private final int c;
        private final int d;
        private final n6.f.g e;
        private final f6.k f;

        /* JADX INFO: Access modifiers changed from: private */
        public v.a m() {
            n6.f.g gVar = this.e;
            return new v.a(gVar.a, gVar.b, gVar.c, gVar.d, gVar.e, gVar.f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean n(g gVar) {
            return gVar.e.equals(this.e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public g o(n6.f.g gVar) {
            return new g(this.a, this.b, this.c, this.d, gVar, this.f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long p(long j) {
            return h6.q0.i1(j, this.e.b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long q(long j) {
            return h6.q0.i1(j, this.a.H);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean r() {
            return Objects.equals(this.a.o, "audio/raw");
        }

        private g(androidx.media3.common.a aVar, androidx.media3.common.a aVar2, int i, int i2, n6.f.g gVar, f6.k kVar) {
            this.a = aVar;
            this.b = aVar2;
            this.c = i;
            this.d = i2;
            this.e = gVar;
            this.f = kVar;
        }
    }

    public static class h implements f6.m {
        private final f6.l[] a;
        private final w0 b;
        private final f6.p c;

        public h(f6.l... lVarArr) {
            this(lVarArr, new w0(), new f6.p());
        }

        @Override // f6.m
        public e6.y a(e6.y yVar) {
            this.c.h(yVar.a);
            this.c.g(yVar.b);
            return yVar;
        }

        @Override // f6.m
        public boolean applySkipSilenceEnabled(boolean z) {
            this.b.B(z);
            return z;
        }

        @Override // f6.m
        public f6.l[] getAudioProcessors() {
            return this.a;
        }

        @Override // f6.m
        public long getMediaDuration(long j) {
            return this.c.isActive() ? this.c.e(j) : j;
        }

        @Override // f6.m
        public long getSkippedOutputFrameCount() {
            return this.b.s();
        }

        public h(f6.l[] lVarArr, w0 w0Var, f6.p pVar) {
            f6.l[] lVarArr2 = new f6.l[lVarArr.length + 2];
            this.a = lVarArr2;
            System.arraycopy(lVarArr, 0, lVarArr2, 0, lVarArr.length);
            this.b = w0Var;
            this.c = pVar;
            lVarArr2[lVarArr.length] = w0Var;
            lVarArr2[lVarArr.length + 1] = pVar;
        }
    }

    private static final class i {
        public final e6.y a;
        public final long b;
        public final long c;
        public long d;

        private i(e6.y yVar, long j, long j2) {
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
            return r0.R() || SystemClock.elapsedRealtime() < this.c;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        public void c(T t) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.a == null) {
                this.a = t;
            }
            if (this.b == -9223372036854775807L && !r0.R()) {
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

    private void B(long j2) {
        e6.y yVarA;
        if (k0()) {
            yVarA = e6.y.d;
        } else {
            yVarA = i0() ? this.b.a(this.A) : e6.y.d;
            this.A = yVarA;
        }
        e6.y yVar = yVarA;
        this.B = i0() ? this.b.applySkipSilenceEnabled(this.B) : false;
        this.i.add(new i(yVar, Math.max(0L, j2), this.s.p(O())));
        h0();
        v.d dVar = this.q;
        if (dVar != null) {
            dVar.onSkipSilenceEnabledChanged(this.B);
        }
    }

    private long C(long j2) {
        while (!this.i.isEmpty() && j2 >= this.i.getFirst().c) {
            this.z = this.i.remove();
        }
        i iVar = this.z;
        long j3 = j2 - iVar.c;
        long jI0 = h6.q0.i0(j3, iVar.a.a);
        if (!this.i.isEmpty()) {
            i iVar2 = this.z;
            return iVar2.b + jI0 + iVar2.d;
        }
        long mediaDuration = this.b.getMediaDuration(j3);
        i iVar3 = this.z;
        long j4 = iVar3.b + mediaDuration;
        iVar3.d = mediaDuration - jI0;
        return j4;
    }

    private long D(long j2) {
        long skippedOutputFrameCount = this.b.getSkippedOutputFrameCount();
        long jP = j2 + this.s.p(skippedOutputFrameCount);
        long j3 = this.c0;
        if (skippedOutputFrameCount > j3) {
            long jP2 = this.s.p(skippedOutputFrameCount - j3);
            this.c0 = skippedOutputFrameCount;
            P(jP2);
        }
        return jP;
    }

    private n6.e E(n6.f.g gVar) throws v.c {
        try {
            return this.u.g(gVar);
        } catch (n6.f.e e2) {
            v.c cVar = new v.c(0, gVar.b, gVar.c, gVar.a, gVar.f, this.s.a, gVar.e, e2);
            v.d dVar = this.q;
            if (dVar == null) {
                throw cVar;
            }
            dVar.onAudioSinkError(cVar);
            throw cVar;
        }
    }

    private n6.e F() throws v.c {
        try {
            return E(this.s.e);
        } catch (v.c e2) {
            if (this.s.e.f > 1000000) {
                n6.f.g gVarL = this.s.e.a().o(1000000).l();
                try {
                    n6.e eVarE = E(gVarL);
                    this.s = this.s.o(gVarL);
                    return eVarE;
                } catch (v.c e3) {
                    e2.addSuppressed(e3);
                    V();
                    throw e2;
                }
            }
            V();
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a4  */
    private void G(long j2) throws Exception {
        v.d dVar;
        if (this.N == null || this.n.b()) {
            return;
        }
        int iRemaining = this.N.remaining();
        boolean z = true;
        try {
            boolean zI = this.w.i(this.N, this.M, j2);
            this.Z = SystemClock.elapsedRealtime();
            this.n.a();
            if (this.w.l()) {
                if (this.F > 0) {
                    this.b0 = false;
                }
                if (this.R && (dVar = this.q) != null && !zI && !this.b0) {
                    dVar.e();
                }
            }
            if (this.s.r()) {
                this.E += (long) (iRemaining - this.N.remaining());
            }
            if (zI) {
                if (!this.s.r()) {
                    com.google.common.base.s.y(this.N == this.L);
                    this.F += ((long) this.G) * ((long) this.M);
                }
                this.N = null;
            }
        } catch (n6.e.b e2) {
            if (!e2.b) {
                z = false;
            } else if (O() <= 0) {
                if (this.w.l()) {
                    V();
                } else {
                    z = false;
                }
            }
            v.f fVar = new v.f(e2.a, this.s.a, z);
            v.d dVar2 = this.q;
            if (dVar2 != null) {
                dVar2.onAudioSinkError(fVar);
            }
            if (e2.b) {
                throw fVar;
            }
            this.n.c(fVar);
        }
    }

    private boolean H() throws Exception {
        ByteBuffer byteBuffer;
        if (!this.t.g()) {
            G(Long.MIN_VALUE);
            return this.N == null;
        }
        this.t.i();
        Z(Long.MIN_VALUE);
        return this.t.f() && ((byteBuffer = this.N) == null || !byteBuffer.hasRemaining());
    }

    private static int I(Context context) {
        return c0(context.getDeviceId());
    }

    private n6.f.c J(androidx.media3.common.a aVar) {
        return K(aVar, -1);
    }

    private n6.f.c K(androidx.media3.common.a aVar, int i2) {
        return new n6.f.c.a(aVar).l(this.x).n(this.c).p(this.j).o(this.k != 0).s(this.W).m(this.T).q(this.Y).r(i2).t(this.X).k();
    }

    static int L(int i2, ByteBuffer byteBuffer) {
        if (i2 == 20) {
            return j7.l0.h(byteBuffer);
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
                    int iM = j7.j0.m(h6.q0.P(byteBuffer, byteBuffer.position()));
                    if (iM != -1) {
                        return iM;
                    }
                    throw new IllegalArgumentException();
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return RecyclerView.n.FLAG_MOVED;
                default:
                    switch (i2) {
                        case 14:
                            int iB = j7.b.b(byteBuffer);
                            if (iB == -1) {
                                return 0;
                            }
                            return j7.b.i(byteBuffer, iB) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            return j7.c.f(byteBuffer);
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException("Unexpected audio encoding: " + i2);
                    }
                    break;
            }
            return j7.b.e(byteBuffer);
        }
        return j7.p.g(byteBuffer);
    }

    private static int M(int i2) {
        int iB = j7.t.b(i2);
        com.google.common.base.s.y(iB != -2147483647);
        return iB;
    }

    private long N() {
        return this.s.r() ? this.C / ((long) this.s.c) : this.D;
    }

    private long O() {
        return this.s.r() ? h6.q0.l(this.E, this.s.d) : this.F;
    }

    private void P(long j2) {
        this.d0 += j2;
        if (this.e0 == null) {
            this.e0 = new Handler(Looper.myLooper());
        }
        this.e0.removeCallbacksAndMessages(null);
        this.e0.postDelayed(new Runnable() { // from class: n6.q0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.X();
            }
        }, 100L);
    }

    private boolean Q(long j2) {
        return j2 > h6.q0.E(this.w.getPositionUs(), ((n6.e) com.google.common.base.s.s(this.w)).d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean R() {
        return f0.get() > 0;
    }

    private boolean S() throws v.c {
        if (this.m.b()) {
            return false;
        }
        this.w = F();
        c cVar = new c(this.s.e);
        this.l = cVar;
        this.w.j(cVar);
        ExoPlayer.a aVar = this.o;
        if (aVar != null) {
            aVar.k(this.w.l());
        }
        if (this.w.l() && this.s.e.k) {
            this.w.e(this.s.a.J, this.s.a.K);
        }
        k2 k2Var = this.p;
        if (k2Var != null) {
            this.w.c(k2Var);
        }
        g0();
        int i2 = this.V.a;
        if (i2 != 0) {
            this.w.g(i2);
            this.w.k(this.V.b);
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

    private boolean T() {
        return this.w != null;
    }

    private void U() {
        if (this.v != null || this.a == null) {
            return;
        }
        n6.f.InterfaceC0268f interfaceC0268f = new n6.f.InterfaceC0268f() { // from class: n6.p0
            @Override // n6.f.InterfaceC0268f
            public final void a() {
                r0.q(this.a);
            }
        };
        this.v = interfaceC0268f;
        this.u.f(interfaceC0268f);
    }

    private void V() {
        if (this.s.e.e) {
            this.a0 = true;
        }
    }

    private ByteBuffer W(ByteBuffer byteBuffer) {
        if (this.s.r()) {
            int iE = (int) h6.q0.E(h6.q0.U0(20L), this.s.e.b);
            long jO = O();
            if (jO < iE) {
                return v0.a(byteBuffer, this.s.e.a, this.s.d, (int) jO, iE);
            }
        }
        return byteBuffer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        if (this.d0 >= 300000) {
            this.q.c();
            this.d0 = 0L;
        }
    }

    private void Y() {
        if (this.P) {
            return;
        }
        this.P = true;
        if (this.w.l()) {
            this.Q = false;
        }
        this.w.stop();
    }

    private void Z(long j2) throws Exception {
        G(j2);
        if (this.N != null) {
            return;
        }
        if (!this.t.g()) {
            ByteBuffer byteBuffer = this.L;
            if (byteBuffer != null) {
                f0(byteBuffer);
                G(j2);
                return;
            }
            return;
        }
        while (!this.t.f()) {
            do {
                ByteBuffer byteBufferE = this.t.e();
                if (byteBufferE.hasRemaining()) {
                    f0(byteBufferE);
                    G(j2);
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

    private void a0() {
        if (this.s != null) {
            g gVar = this.r;
            if (gVar != null) {
                this.s = gVar;
                this.r = null;
            }
            try {
                this.s = new g(this.s.a, this.s.b, this.s.c, this.s.d, this.u.e(J(this.s.b)), this.s.f);
            } catch (n6.f.b e2) {
                throw new IllegalStateException(new v.b(e2, this.s.a));
            }
        }
        flush();
    }

    private void b0() {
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
        this.e.l();
        h0();
    }

    private static int c0(int i2) {
        if (i2 == 0 || i2 == -1) {
            return -1;
        }
        return i2;
    }

    private void d0() {
        if (T()) {
            this.w.b(this.A);
            this.A = this.w.getPlaybackParameters();
        }
    }

    private void e0(e6.y yVar) {
        i iVar = new i(yVar, -9223372036854775807L, -9223372036854775807L);
        if (T()) {
            this.y = iVar;
        } else {
            this.z = iVar;
        }
    }

    private void f0(ByteBuffer byteBuffer) {
        com.google.common.base.s.y(this.N == null);
        if (byteBuffer.hasRemaining()) {
            this.N = W(byteBuffer);
        }
    }

    private void g0() {
        if (T()) {
            this.w.setVolume(this.K);
        }
    }

    private void h0() {
        f6.k kVar = this.s.f;
        this.t = kVar;
        kVar.b();
    }

    private boolean i0() {
        return (this.Y || !this.s.r() || j0(this.s.a.I)) ? false : true;
    }

    private boolean j0(int i2) {
        return this.c && h6.q0.I0(i2);
    }

    private boolean k0() {
        g gVar = this.s;
        return gVar != null && gVar.e.j;
    }

    public static /* synthetic */ void q(r0 r0Var) {
        v.d dVar = r0Var.q;
        if (dVar != null) {
            dVar.d();
        }
    }

    @Override // n6.v
    public boolean a(androidx.media3.common.a aVar) {
        return l(aVar) != 0;
    }

    @Override // n6.v
    public void b(e6.y yVar) {
        this.A = new e6.y(h6.q0.n(yVar.a, 0.1f, 8.0f), h6.q0.n(yVar.b, 0.1f, 8.0f));
        if (k0()) {
            d0();
        } else {
            e0(yVar);
        }
    }

    @Override // n6.v
    public void c(k2 k2Var) {
        this.p = k2Var;
    }

    @Override // n6.v
    public void d(h6.g gVar) {
        this.u.d(gVar);
    }

    @Override // n6.v
    public void disableTunneling() {
        if (this.Y) {
            this.Y = false;
            a0();
        }
    }

    @Override // n6.v
    public void e(int i2, int i3) {
        g gVar;
        n6.e eVar = this.w;
        if (eVar == null || !eVar.l() || (gVar = this.s) == null || !gVar.e.k) {
            return;
        }
        this.w.e(i2, i3);
    }

    @Override // n6.v
    public void enableTunnelingV21() {
        com.google.common.base.s.y(this.S);
        if (this.Y) {
            return;
        }
        this.Y = true;
        a0();
    }

    @Override // n6.v
    public long f() {
        if (T()) {
            return this.s.r() ? this.s.p(this.w.m()) : h6.q0.m1(this.w.m(), 1000000L, M(this.s.e.a), RoundingMode.DOWN);
        }
        return -9223372036854775807L;
    }

    @Override // n6.v
    public void flush() {
        if (T()) {
            b0();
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
            ((Handler) com.google.common.base.s.s(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // n6.v
    public void g(int i2) {
        com.google.common.base.s.y(true);
        this.k = i2;
    }

    @Override // n6.v
    public long getCurrentPositionUs(boolean z) {
        if (!T() || this.I) {
            return Long.MIN_VALUE;
        }
        return D(C(Math.min(this.w.getPositionUs(), this.s.p(O()))));
    }

    @Override // n6.v
    public e6.y getPlaybackParameters() {
        return this.A;
    }

    @Override // n6.v
    public void h(e6.d dVar) {
        if (this.V.equals(dVar)) {
            return;
        }
        int i2 = dVar.a;
        float f2 = dVar.b;
        n6.e eVar = this.w;
        if (eVar != null) {
            if (this.V.a != i2) {
                eVar.g(i2);
            }
            if (i2 != 0) {
                this.w.k(f2);
            }
        }
        this.V = dVar;
    }

    @Override // n6.v
    public boolean handleBuffer(ByteBuffer byteBuffer, long j2, int i2) throws Exception {
        ByteBuffer byteBuffer2 = this.L;
        com.google.common.base.s.d(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.r != null) {
            if (!H()) {
                return false;
            }
            if (this.r.n(this.s)) {
                this.s = this.r;
                this.r = null;
                n6.e eVar = this.w;
                if (eVar != null && eVar.l() && this.s.e.k) {
                    this.w.h();
                    this.w.e(this.s.a.J, this.s.a.K);
                    this.b0 = true;
                }
            } else {
                Y();
                if (hasPendingData()) {
                    return false;
                }
                flush();
            }
            B(j2);
        }
        if (!T()) {
            try {
                if (!S()) {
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
            if (k0()) {
                d0();
            }
            B(j2);
            if (this.R) {
                play();
            }
        }
        if (this.L == null) {
            com.google.common.base.s.d(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.s.r() && this.G == 0) {
                int iL = L(this.s.e.a, byteBuffer);
                this.G = iL;
                if (iL == 0) {
                    return true;
                }
            }
            if (this.y != null) {
                if (!H()) {
                    return false;
                }
                B(j2);
                this.y = null;
            }
            long jQ = this.J + this.s.q(N() - this.e.k());
            if (!this.H && Math.abs(jQ - j2) > 200000) {
                v.d dVar = this.q;
                if (dVar != null) {
                    dVar.onAudioSinkError(new v.e(j2, jQ));
                }
                this.H = true;
            }
            if (this.H) {
                if (!H()) {
                    return false;
                }
                long j3 = j2 - jQ;
                this.J += j3;
                this.H = false;
                B(j2);
                v.d dVar2 = this.q;
                if (dVar2 != null && j3 != 0) {
                    dVar2.onPositionDiscontinuity();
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
        Z(j2);
        if (!this.L.hasRemaining()) {
            this.L = null;
            this.M = 0;
            return true;
        }
        if (!this.w.f()) {
            return false;
        }
        h6.t.h("DefaultAudioSink", "Resetting stalled audio output");
        flush();
        return true;
    }

    @Override // n6.v
    public void handleDiscontinuity() {
        this.H = true;
    }

    @Override // n6.v
    public boolean hasPendingData() {
        if (T()) {
            return !(this.w.l() && this.Q) && Q(O());
        }
        return false;
    }

    @Override // n6.v
    public void i(int i2) {
        int iC0 = c0(i2);
        if (this.X == iC0) {
            return;
        }
        this.X = iC0;
        a0();
    }

    @Override // n6.v
    public boolean isEnded() {
        if (T()) {
            return this.O && !hasPendingData();
        }
        return true;
    }

    @Override // n6.v
    public void j(androidx.media3.common.a aVar, int i2, int[] iArr) throws v.b {
        f6.k kVar;
        androidx.media3.common.a aVar2;
        int i3;
        int iN0;
        U();
        if ("audio/raw".equals(aVar.o)) {
            com.google.common.base.s.d(h6.q0.J0(aVar.I));
            int iN1 = h6.q0.n0(aVar.I, aVar.G);
            com.google.common.collect.v0.a aVar3 = new com.google.common.collect.v0.a();
            aVar3.k(this.h);
            if (j0(aVar.I)) {
                aVar3.i(this.g);
            } else {
                aVar3.i(this.f);
                aVar3.j(this.b.getAudioProcessors());
            }
            kVar = new f6.k(aVar3.m());
            if (kVar.equals(this.t)) {
                kVar = this.t;
            }
            this.e.m(aVar.J, aVar.K);
            this.d.k(iArr);
            try {
                f6.l.a aVarA = kVar.a(new f6.l.a(aVar));
                androidx.media3.common.a aVarP = aVar.b().s0(aVarA.c).z0(aVarA.a).T(aVarA.b).P();
                iN0 = h6.q0.n0(aVarA.c, aVarA.b);
                i3 = iN1;
                aVar2 = aVarP;
            } catch (f6.l.c e2) {
                throw new v.b(e2, aVar);
            }
        } else {
            kVar = new f6.k(com.google.common.collect.v0.y());
            aVar2 = aVar;
            i3 = -1;
            iN0 = -1;
        }
        f6.k kVar2 = kVar;
        if (i2 == 0) {
            i2 = -1;
        }
        n6.f.c cVarK = K(aVar2, i2);
        try {
            n6.f.g gVarE = this.u.e(cVarK);
            if (gVarE.a == 0) {
                throw new v.b("Invalid output encoding (isOffload=" + gVarE.e + ")", cVarK.a);
            }
            if (gVarE.c == 0) {
                throw new v.b("Invalid output channel config (isOffload=" + gVarE.e + ")", cVarK.a);
            }
            this.a0 = false;
            g gVar = new g(aVar, aVar2, i3, iN0, gVarE, kVar2);
            if (T()) {
                this.r = gVar;
            } else {
                this.s = gVar;
            }
        } catch (n6.f.b e3) {
            throw new v.b(e3, aVar);
        }
    }

    @Override // n6.v
    public void k(n6.f fVar) {
        if (fVar.equals(this.u)) {
            return;
        }
        this.u.release();
        this.u = fVar;
        n6.f.InterfaceC0268f interfaceC0268f = this.v;
        if (interfaceC0268f != null) {
            fVar.f(interfaceC0268f);
        }
        a0();
    }

    @Override // n6.v
    public int l(androidx.media3.common.a aVar) {
        boolean z;
        if (h6.q0.J0(aVar.I)) {
            boolean zJ0 = j0(aVar.I);
            if (!zJ0 || aVar.I == 4) {
                z = false;
            } else {
                aVar = aVar.b().s0(4).P();
                z = true;
            }
            if (!zJ0 && aVar.I != 2) {
                aVar = aVar.b().s0(2).P();
                z = true;
            }
        } else {
            z = false;
        }
        int i2 = this.u.h(J(aVar)).d;
        if (i2 == 1) {
            return 1;
        }
        if (i2 != 2) {
            return 0;
        }
        return z ? 1 : 2;
    }

    @Override // n6.v
    public n6.d m(androidx.media3.common.a aVar) {
        if (this.a0) {
            return n6.d.d;
        }
        n6.f.d dVarH = this.u.h(J(aVar));
        return new n6.d.b().e(dVarH.a).f(dVarH.b).g(dVarH.c).d();
    }

    @Override // n6.v
    public void n(e6.c cVar) {
        if (this.x.equals(cVar)) {
            return;
        }
        this.x = cVar;
        if (this.Y) {
            return;
        }
        a0();
    }

    @Override // n6.v
    public void o(v.d dVar) {
        this.q = dVar;
    }

    @Override // n6.v
    public void pause() {
        this.R = false;
        if (T()) {
            this.w.pause();
        }
    }

    @Override // n6.v
    public void play() {
        this.R = true;
        if (T()) {
            this.w.play();
        }
    }

    @Override // n6.v
    public void playToEndOfStream() throws v.f {
        if (!this.O && T() && H()) {
            Y();
            this.O = true;
        }
    }

    @Override // n6.v
    public void release() {
        this.u.release();
    }

    @Override // n6.v
    public void reset() {
        flush();
        d3 d3VarJ = this.h.j();
        while (d3VarJ.hasNext()) {
            ((f6.l) d3VarJ.next()).reset();
        }
        this.f.reset();
        this.g.reset();
        f6.k kVar = this.t;
        if (kVar != null) {
            kVar.k();
        }
        this.R = false;
        this.a0 = false;
    }

    @Override // n6.v
    public void setAudioSessionId(int i2) {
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
            a0();
        }
    }

    @Override // n6.v
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.W = audioDeviceInfo;
        n6.e eVar = this.w;
        if (eVar != null) {
            eVar.setPreferredDevice(audioDeviceInfo);
        }
    }

    @Override // n6.v
    public void setSkipSilenceEnabled(boolean z) {
        this.B = z;
        e0(k0() ? e6.y.d : this.A);
    }

    @Override // n6.v
    public void setVolume(float f2) {
        if (this.K != f2) {
            this.K = f2;
            g0();
        }
    }

    private r0(f fVar) {
        this.a = fVar.a == null ? null : fVar.a.getApplicationContext();
        this.x = e6.c.i;
        this.b = fVar.c;
        this.c = fVar.d;
        this.j = fVar.e;
        this.k = 0;
        this.u = fVar.h;
        n0 n0Var = new n0();
        this.d = n0Var;
        y0 y0Var = new y0();
        this.e = y0Var;
        this.f = new f6.q();
        this.g = new x0();
        this.h = com.google.common.collect.v0.A(y0Var, n0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new e6.d(0, 0.0f);
        e6.y yVar = e6.y.d;
        this.z = new i(yVar, 0L, 0L);
        this.A = yVar;
        this.B = false;
        this.i = new ArrayDeque<>();
        this.m = new j<>();
        this.n = new j<>();
        this.o = fVar.j;
        this.X = (Build.VERSION.SDK_INT < 34 || fVar.a == null) ? -1 : I(fVar.a);
    }
}
