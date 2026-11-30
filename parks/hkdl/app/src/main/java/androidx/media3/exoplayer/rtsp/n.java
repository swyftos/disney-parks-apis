package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.k1;
import com.google.common.collect.j0;
import e7.n0;
import e7.u0;
import f6.l0;
import java.io.IOException;
import java.net.BindException;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;
import z5.t0;
import z6.a1;
import z6.b1;
import z6.l1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class n implements z6.c0 {
    private final androidx.media3.exoplayer.upstream.b a;
    private final Handler b = t0.z();
    private final c c;
    private final j d;
    private final List<f> e;
    private final List<e> f;
    private final d g;
    private final androidx.media3.exoplayer.rtsp.b.a h;
    private z6.c0.a i;
    private j0<x5.e0> j;
    private IOException k;
    private RtspMediaSource.c l;
    private long m;
    private long n;
    private long o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private int u;
    private boolean v;

    /* JADX INFO: Access modifiers changed from: private */
    final class b implements e7.s {
        private final u0 a;

        @Override // e7.s
        public u0 d(int i, int i2) {
            return this.a;
        }

        @Override // e7.s
        public void k(n0 n0Var) {
        }

        @Override // e7.s
        public void p() {
            Handler handler = n.this.b;
            final n nVar = n.this;
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.rtsp.o
                @Override // java.lang.Runnable
                public final void run() {
                    nVar.V();
                }
            });
        }

        private b(u0 u0Var) {
            this.a = u0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c implements androidx.media3.exoplayer.upstream.m.b<androidx.media3.exoplayer.rtsp.d>, a1.d, j.f, j.e {
        private c() {
        }

        @Override // androidx.media3.exoplayer.rtsp.j.f
        public void a(String str, Throwable th2) {
            n.this.k = th2 == null ? new IOException(str) : new IOException(str, th2);
        }

        @Override // androidx.media3.exoplayer.rtsp.j.e
        public void b() {
            long jF1;
            if (n.this.n != -9223372036854775807L) {
                jF1 = t0.F1(n.this.n);
            } else {
                jF1 = n.this.o != -9223372036854775807L ? t0.F1(n.this.o) : 0L;
            }
            n.this.d.m1(jF1);
        }

        @Override // androidx.media3.exoplayer.rtsp.j.f
        public void c(z zVar, j0<r> j0Var) {
            for (int i = 0; i < j0Var.size(); i++) {
                r rVar = (r) j0Var.get(i);
                n nVar = n.this;
                f fVar = nVar.new f(rVar, i, nVar.h);
                n.this.e.add(fVar);
                fVar.k();
            }
            n.this.g.b(zVar);
        }

        @Override // androidx.media3.exoplayer.rtsp.j.e
        public void d(long j, j0<b0> j0Var) {
            ArrayList arrayList = new ArrayList(j0Var.size());
            for (int i = 0; i < j0Var.size(); i++) {
                arrayList.add((String) com.google.common.base.p.s(((b0) j0Var.get(i)).c.getPath()));
            }
            for (int i2 = 0; i2 < n.this.f.size(); i2++) {
                if (!arrayList.contains(((e) n.this.f.get(i2)).c().getPath())) {
                    n.this.g.a();
                    if (n.this.U()) {
                        n.this.q = true;
                        n.this.n = -9223372036854775807L;
                        n.this.m = -9223372036854775807L;
                        n.this.o = -9223372036854775807L;
                    }
                }
            }
            for (int i3 = 0; i3 < j0Var.size(); i3++) {
                b0 b0Var = (b0) j0Var.get(i3);
                androidx.media3.exoplayer.rtsp.d dVarR = n.this.R(b0Var.c);
                if (dVarR != null) {
                    dVarR.g(b0Var.a);
                    dVarR.f(b0Var.b);
                    if (n.this.U() && n.this.n == n.this.m) {
                        dVarR.e(j, b0Var.a);
                    }
                }
            }
            if (!n.this.U()) {
                if (n.this.o == -9223372036854775807L || !n.this.v) {
                    return;
                }
                n nVar = n.this;
                nVar.l(nVar.o);
                n.this.o = -9223372036854775807L;
                return;
            }
            if (n.this.n == n.this.m) {
                n.this.n = -9223372036854775807L;
                n.this.m = -9223372036854775807L;
            } else {
                n.this.n = -9223372036854775807L;
                n nVar2 = n.this;
                nVar2.l(nVar2.m);
            }
        }

        @Override // androidx.media3.exoplayer.rtsp.j.e
        public void e(RtspMediaSource.c cVar) {
            if (!(cVar instanceof RtspMediaSource.d) || n.this.v) {
                n.this.l = cVar;
            } else {
                n.this.Z();
            }
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void r(androidx.media3.exoplayer.rtsp.d dVar, long j, long j2, boolean z) {
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void v(androidx.media3.exoplayer.rtsp.d dVar, long j, long j2) {
            if (n.this.e() == 0) {
                if (n.this.v) {
                    return;
                }
                n.this.Z();
                return;
            }
            for (int i = 0; i < n.this.e.size(); i++) {
                f fVar = (f) n.this.e.get(i);
                if (fVar.a.b == dVar) {
                    fVar.c();
                    break;
                }
            }
            n.this.d.j1();
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public androidx.media3.exoplayer.upstream.m.c i(androidx.media3.exoplayer.rtsp.d dVar, long j, long j2, IOException iOException, int i) {
            if (!n.this.s) {
                n.this.k = iOException;
            } else if (!(iOException.getCause() instanceof BindException)) {
                n.this.l = new RtspMediaSource.c(dVar.b.b.toString(), iOException);
            } else if (n.i(n.this) < 3) {
                return androidx.media3.exoplayer.upstream.m.d;
            }
            return androidx.media3.exoplayer.upstream.m.f;
        }

        @Override // z6.a1.d
        public void t(androidx.media3.common.a aVar) {
            Handler handler = n.this.b;
            final n nVar = n.this;
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.rtsp.p
                @Override // java.lang.Runnable
                public final void run() {
                    nVar.V();
                }
            });
        }
    }

    interface d {
        default void a() {
        }

        void b(z zVar);
    }

    final class e {
        public final r a;
        private final androidx.media3.exoplayer.rtsp.d b;
        private String c;

        public e(r rVar, int i, u0 u0Var, androidx.media3.exoplayer.rtsp.b.a aVar) {
            this.a = rVar;
            this.b = new androidx.media3.exoplayer.rtsp.d(i, rVar, new androidx.media3.exoplayer.rtsp.d.a() { // from class: androidx.media3.exoplayer.rtsp.q
                @Override // androidx.media3.exoplayer.rtsp.d.a
                public final void a(String str, b bVar) {
                    n.e.a(this.a, str, bVar);
                }
            }, new b(u0Var), aVar);
        }

        public static /* synthetic */ void a(e eVar, String str, androidx.media3.exoplayer.rtsp.b bVar) {
            eVar.c = str;
            s.b bVarM = bVar.m();
            if (bVarM != null) {
                n.this.d.T0(bVar.b(), bVarM);
                n.this.v = true;
            }
            n.this.W();
        }

        public Uri c() {
            return this.b.b.b;
        }

        public String d() {
            com.google.common.base.p.s(this.c);
            return this.c;
        }

        public boolean e() {
            return this.c != null;
        }
    }

    private final class f {
        public final e a;
        private final androidx.media3.exoplayer.upstream.m b;
        private final a1 c;
        private boolean d;
        private boolean e;

        public f(r rVar, int i, androidx.media3.exoplayer.rtsp.b.a aVar) {
            this.b = new androidx.media3.exoplayer.upstream.m("ExoPlayer:RtspMediaPeriod:RtspLoaderWrapper " + i);
            a1 a1VarM = a1.m(n.this.a);
            this.c = a1VarM;
            this.a = n.this.new e(rVar, i, a1VarM, aVar);
            a1VarM.f0(n.this.c);
        }

        public void c() {
            if (this.d) {
                return;
            }
            this.a.b.c();
            this.d = true;
            n.this.d0();
        }

        public long d() {
            return this.c.C();
        }

        public boolean e() {
            return this.c.N(this.d);
        }

        public int f(f6.d0 d0Var, e6.f fVar, int i) {
            return this.c.U(d0Var, fVar, i, this.d);
        }

        public void g() {
            if (this.e) {
                return;
            }
            this.b.l();
            this.c.V();
            this.e = true;
        }

        public void h() {
            com.google.common.base.p.y(this.d);
            this.d = false;
            n.this.d0();
            k();
        }

        public void i(long j) {
            if (this.d) {
                return;
            }
            this.a.b.d();
            this.c.X();
            this.c.d0(j);
        }

        public int j(long j) throws Throwable {
            int iH = this.c.H(j, this.d);
            this.c.g0(iH);
            return iH;
        }

        public void k() {
            this.b.n(this.a.b, n.this.c, 0);
        }
    }

    private final class g implements b1 {
        private final int a;

        public g(int i) {
            this.a = i;
        }

        @Override // z6.b1
        public void a() throws RtspMediaSource.c {
            if (n.this.l != null) {
                throw n.this.l;
            }
        }

        @Override // z6.b1
        public int d(f6.d0 d0Var, e6.f fVar, int i) {
            return n.this.X(this.a, d0Var, fVar, i);
        }

        @Override // z6.b1
        public boolean isReady() {
            return n.this.T(this.a);
        }

        @Override // z6.b1
        public int k(long j) {
            return n.this.b0(this.a, j);
        }
    }

    public n(androidx.media3.exoplayer.upstream.b bVar, androidx.media3.exoplayer.rtsp.b.a aVar, Uri uri, d dVar, String str, SocketFactory socketFactory, boolean z) {
        this.a = bVar;
        this.h = aVar;
        this.g = dVar;
        c cVar = new c();
        this.c = cVar;
        this.d = new j(cVar, cVar, str, uri, socketFactory, z);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.n = -9223372036854775807L;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    private static j0<x5.e0> Q(j0<f> j0Var) {
        j0.a aVar = new j0.a();
        for (int i = 0; i < j0Var.size(); i++) {
            aVar.i(new x5.e0(Integer.toString(i), new androidx.media3.common.a[]{(androidx.media3.common.a) com.google.common.base.p.s(((f) j0Var.get(i)).c.I())}));
        }
        return aVar.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public androidx.media3.exoplayer.rtsp.d R(Uri uri) {
        for (int i = 0; i < this.e.size(); i++) {
            if (!this.e.get(i).d) {
                e eVar = this.e.get(i).a;
                if (eVar.c().equals(uri)) {
                    return eVar.b;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean U() {
        return this.n != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        if (this.r || this.s) {
            return;
        }
        for (int i = 0; i < this.e.size(); i++) {
            if (this.e.get(i).c.I() == null) {
                return;
            }
        }
        this.s = true;
        this.j = Q(j0.q(this.e));
        ((z6.c0.a) com.google.common.base.p.s(this.i)).i(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        boolean zE = true;
        for (int i = 0; i < this.f.size(); i++) {
            zE &= this.f.get(i).e();
        }
        if (zE && this.t) {
            this.d.i1(this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        this.v = true;
        this.d.V0();
        androidx.media3.exoplayer.rtsp.b.a aVarA = this.h.a();
        if (aVarA == null) {
            this.l = new RtspMediaSource.c("No fallback data channel factory for TCP retry");
            return;
        }
        ArrayList arrayList = new ArrayList(this.e.size());
        ArrayList arrayList2 = new ArrayList(this.f.size());
        for (int i = 0; i < this.e.size(); i++) {
            f fVar = this.e.get(i);
            if (fVar.d) {
                arrayList.add(fVar);
            } else {
                f fVar2 = new f(fVar.a.a, i, aVarA);
                arrayList.add(fVar2);
                fVar2.k();
                if (this.f.contains(fVar.a)) {
                    arrayList2.add(fVar2.a);
                }
            }
        }
        j0 j0VarQ = j0.q(this.e);
        this.e.clear();
        this.e.addAll(arrayList);
        this.f.clear();
        this.f.addAll(arrayList2);
        for (int i2 = 0; i2 < j0VarQ.size(); i2++) {
            ((f) j0VarQ.get(i2)).c();
        }
    }

    private boolean a0(long j) {
        for (int i = 0; i < this.e.size(); i++) {
            if (!this.e.get(i).c.b0(j, this.p)) {
                return false;
            }
        }
        return true;
    }

    private boolean c0() {
        return this.q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        this.p = true;
        for (int i = 0; i < this.e.size(); i++) {
            this.p &= this.e.get(i).d;
        }
    }

    static /* synthetic */ int i(n nVar) {
        int i = nVar.u;
        nVar.u = i + 1;
        return i;
    }

    @Override // z6.c0
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public j0<StreamKey> j(List<androidx.media3.exoplayer.trackselection.r> list) {
        return j0.w();
    }

    boolean T(int i) {
        return !c0() && this.e.get(i).e();
    }

    int X(int i, f6.d0 d0Var, e6.f fVar, int i2) {
        if (c0()) {
            return -3;
        }
        return this.e.get(i).f(d0Var, fVar, i2);
    }

    public void Y() {
        for (int i = 0; i < this.e.size(); i++) {
            this.e.get(i).g();
        }
        t0.m(this.d);
        this.r = true;
    }

    @Override // z6.c0, z6.c1
    public boolean b() {
        if (this.p) {
            return false;
        }
        return this.d.K0() == 2 || this.d.K0() == 1;
    }

    int b0(int i, long j) {
        if (c0()) {
            return -3;
        }
        return this.e.get(i).j(j);
    }

    @Override // z6.c0
    public long c(long j, l0 l0Var) {
        return j;
    }

    @Override // z6.c0, z6.c1
    public long e() {
        if (this.p || this.e.isEmpty()) {
            return Long.MIN_VALUE;
        }
        long j = this.m;
        if (j != -9223372036854775807L) {
            return j;
        }
        boolean z = true;
        long jMin = Long.MAX_VALUE;
        for (int i = 0; i < this.e.size(); i++) {
            f fVar = this.e.get(i);
            if (!fVar.d) {
                jMin = Math.min(jMin, fVar.d());
                z = false;
            }
        }
        if (z || jMin == Long.MIN_VALUE) {
            return 0L;
        }
        return jMin;
    }

    @Override // z6.c0, z6.c1
    public void f(long j) {
    }

    @Override // z6.c0, z6.c1
    public boolean g(k1 k1Var) {
        return b();
    }

    @Override // z6.c0, z6.c1
    public long h() {
        return e();
    }

    @Override // z6.c0
    public long l(long j) {
        if (e() == 0 && !this.v) {
            this.o = j;
            return j;
        }
        x(j, false);
        this.m = j;
        if (U()) {
            int iK0 = this.d.K0();
            if (iK0 != 1) {
                if (iK0 != 2) {
                    throw new IllegalStateException();
                }
                this.n = j;
                this.d.f1(j);
                return j;
            }
        } else if (!a0(j)) {
            this.n = j;
            if (this.p) {
                for (int i = 0; i < this.e.size(); i++) {
                    this.e.get(i).h();
                }
                if (this.v) {
                    this.d.m1(t0.F1(j));
                } else {
                    this.d.f1(j);
                }
            } else {
                this.d.f1(j);
            }
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                this.e.get(i2).i(j);
            }
        }
        return j;
    }

    @Override // z6.c0
    public long m() {
        if (!this.q) {
            return -9223372036854775807L;
        }
        this.q = false;
        return 0L;
    }

    @Override // z6.c0
    public l1 q() {
        com.google.common.base.p.y(this.s);
        return new l1((x5.e0[]) ((j0) com.google.common.base.p.s(this.j)).toArray(new x5.e0[0]));
    }

    @Override // z6.c0
    public void s(z6.c0.a aVar, long j) {
        this.i = aVar;
        try {
            this.d.k1();
        } catch (IOException e2) {
            this.k = e2;
            t0.m(this.d);
        }
    }

    @Override // z6.c0
    public void u() throws IOException {
        IOException iOException = this.k;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // z6.c0
    public long w(androidx.media3.exoplayer.trackselection.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < rVarArr.length; i++) {
            if (b1VarArr[i] != null && (rVarArr[i] == null || !zArr[i])) {
                b1VarArr[i] = null;
            }
        }
        this.f.clear();
        for (int i2 = 0; i2 < rVarArr.length; i2++) {
            androidx.media3.exoplayer.trackselection.r rVar = rVarArr[i2];
            if (rVar != null) {
                x5.e0 trackGroup = rVar.getTrackGroup();
                int iIndexOf = ((j0) com.google.common.base.p.s(this.j)).indexOf(trackGroup);
                this.f.add(((f) com.google.common.base.p.s(this.e.get(iIndexOf))).a);
                if (this.j.contains(trackGroup) && b1VarArr[i2] == null) {
                    b1VarArr[i2] = new g(iIndexOf);
                    zArr2[i2] = true;
                }
            }
        }
        for (int i3 = 0; i3 < this.e.size(); i3++) {
            f fVar = this.e.get(i3);
            if (!this.f.contains(fVar.a)) {
                fVar.c();
            }
        }
        this.t = true;
        if (j != 0) {
            this.m = j;
            this.n = j;
            this.o = j;
        }
        W();
        return j;
    }

    @Override // z6.c0
    public void x(long j, boolean z) {
        if (U()) {
            return;
        }
        for (int i = 0; i < this.e.size(); i++) {
            f fVar = this.e.get(i);
            if (!fVar.d) {
                fVar.c.r(j, z, true);
            }
        }
    }
}
