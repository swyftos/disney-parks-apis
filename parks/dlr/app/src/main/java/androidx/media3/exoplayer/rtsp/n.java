package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.exoplayer.k1;
import b7.a1;
import b7.b1;
import b7.l1;
import com.google.common.collect.v0;
import h6.q0;
import j7.n0;
import j7.u0;
import java.io.IOException;
import java.net.BindException;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class n implements b7.c0 {
    private final f7.b a;
    private final Handler b = q0.z();
    private final c c;
    private final j d;
    private final List<f> e;
    private final List<e> f;
    private final d g;
    private final androidx.media3.exoplayer.rtsp.b.a h;
    private b7.c0.a i;
    private v0<e6.e0> j;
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
    final class b implements j7.s {
        private final u0 a;

        @Override // j7.s
        public void e(n0 n0Var) {
        }

        @Override // j7.s
        public void endTracks() {
            Handler handler = n.this.b;
            final n nVar = n.this;
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.rtsp.o
                @Override // java.lang.Runnable
                public final void run() {
                    nVar.K();
                }
            });
        }

        @Override // j7.s
        public u0 track(int i, int i2) {
            return this.a;
        }

        private b(u0 u0Var) {
            this.a = u0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c implements f7.m.b<androidx.media3.exoplayer.rtsp.d>, a1.d, j.f, j.e {
        private c() {
        }

        @Override // androidx.media3.exoplayer.rtsp.j.f
        public void a(String str, Throwable th2) {
            n.this.k = th2 == null ? new IOException(str) : new IOException(str, th2);
        }

        @Override // androidx.media3.exoplayer.rtsp.j.e
        public void b() {
            long jA1;
            if (n.this.n != -9223372036854775807L) {
                jA1 = q0.A1(n.this.n);
            } else {
                jA1 = n.this.o != -9223372036854775807L ? q0.A1(n.this.o) : 0L;
            }
            n.this.d.y1(jA1);
        }

        @Override // androidx.media3.exoplayer.rtsp.j.f
        public void c(z zVar, v0<r> v0Var) {
            for (int i = 0; i < v0Var.size(); i++) {
                r rVar = (r) v0Var.get(i);
                n nVar = n.this;
                f fVar = nVar.new f(rVar, i, nVar.h);
                n.this.e.add(fVar);
                fVar.k();
            }
            n.this.g.b(zVar);
        }

        @Override // androidx.media3.exoplayer.rtsp.j.e
        public void e(long j, v0<b0> v0Var) {
            ArrayList arrayList = new ArrayList(v0Var.size());
            for (int i = 0; i < v0Var.size(); i++) {
                arrayList.add((String) com.google.common.base.s.s(((b0) v0Var.get(i)).c.getPath()));
            }
            for (int i2 = 0; i2 < n.this.f.size(); i2++) {
                if (!arrayList.contains(((e) n.this.f.get(i2)).c().getPath())) {
                    n.this.g.a();
                    if (n.this.J()) {
                        n.this.q = true;
                        n.this.n = -9223372036854775807L;
                        n.this.m = -9223372036854775807L;
                        n.this.o = -9223372036854775807L;
                    }
                }
            }
            for (int i3 = 0; i3 < v0Var.size(); i3++) {
                b0 b0Var = (b0) v0Var.get(i3);
                androidx.media3.exoplayer.rtsp.d dVarH = n.this.H(b0Var.c);
                if (dVarH != null) {
                    dVarH.e(b0Var.a);
                    dVarH.d(b0Var.b);
                    if (n.this.J() && n.this.n == n.this.m) {
                        dVarH.c(j, b0Var.a);
                    }
                }
            }
            if (!n.this.J()) {
                if (n.this.o == -9223372036854775807L || !n.this.v) {
                    return;
                }
                n nVar = n.this;
                nVar.seekToUs(nVar.o);
                n.this.o = -9223372036854775807L;
                return;
            }
            if (n.this.n == n.this.m) {
                n.this.n = -9223372036854775807L;
                n.this.m = -9223372036854775807L;
            } else {
                n.this.n = -9223372036854775807L;
                n nVar2 = n.this;
                nVar2.seekToUs(nVar2.m);
            }
        }

        @Override // androidx.media3.exoplayer.rtsp.j.e
        public void g(RtspMediaSource.c cVar) {
            if (!(cVar instanceof RtspMediaSource.d) || n.this.v) {
                n.this.l = cVar;
            } else {
                n.this.O();
            }
        }

        @Override // b7.a1.d
        public void h(androidx.media3.common.a aVar) {
            Handler handler = n.this.b;
            final n nVar = n.this;
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.rtsp.p
                @Override // java.lang.Runnable
                public final void run() {
                    nVar.K();
                }
            });
        }

        @Override // f7.m.b
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void f(androidx.media3.exoplayer.rtsp.d dVar, long j, long j2, boolean z) {
        }

        @Override // f7.m.b
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void n(androidx.media3.exoplayer.rtsp.d dVar, long j, long j2) {
            if (n.this.getBufferedPositionUs() == 0) {
                if (n.this.v) {
                    return;
                }
                n.this.O();
                return;
            }
            for (int i = 0; i < n.this.e.size(); i++) {
                f fVar = (f) n.this.e.get(i);
                if (fVar.a.b == dVar) {
                    fVar.c();
                    break;
                }
            }
            n.this.d.t1();
        }

        @Override // f7.m.b
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public f7.m.c d(androidx.media3.exoplayer.rtsp.d dVar, long j, long j2, IOException iOException, int i) {
            if (!n.this.s) {
                n.this.k = iOException;
            } else if (!(iOException.getCause() instanceof BindException)) {
                n.this.l = new RtspMediaSource.c(dVar.b.b.toString(), iOException);
            } else if (n.f(n.this) < 3) {
                return f7.m.d;
            }
            return f7.m.f;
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
            s.b bVarE = bVar.e();
            if (bVarE != null) {
                n.this.d.m1(bVar.getLocalPort(), bVarE);
                n.this.v = true;
            }
            n.this.L();
        }

        public Uri c() {
            return this.b.b.b;
        }

        public String d() {
            com.google.common.base.s.s(this.c);
            return this.c;
        }

        public boolean e() {
            return this.c != null;
        }
    }

    private final class f {
        public final e a;
        private final f7.m b;
        private final a1 c;
        private boolean d;
        private boolean e;

        public f(r rVar, int i, androidx.media3.exoplayer.rtsp.b.a aVar) {
            this.b = new f7.m("ExoPlayer:RtspMediaPeriod:RtspLoaderWrapper " + i);
            a1 a1VarM = a1.m(n.this.a);
            this.c = a1VarM;
            this.a = n.this.new e(rVar, i, a1VarM, aVar);
            a1VarM.f0(n.this.c);
        }

        public void c() {
            if (this.d) {
                return;
            }
            this.a.b.cancelLoad();
            this.d = true;
            n.this.S();
        }

        public long d() {
            return this.c.C();
        }

        public boolean e() {
            return this.c.N(this.d);
        }

        public int f(l6.w wVar, k6.f fVar, int i) {
            return this.c.U(wVar, fVar, i, this.d);
        }

        public void g() {
            if (this.e) {
                return;
            }
            this.b.k();
            this.c.V();
            this.e = true;
        }

        public void h() {
            com.google.common.base.s.y(this.d);
            this.d = false;
            n.this.S();
            k();
        }

        public void i(long j) {
            if (this.d) {
                return;
            }
            this.a.b.b();
            this.c.X();
            this.c.d0(j);
        }

        public int j(long j) throws Throwable {
            int iH = this.c.H(j, this.d);
            this.c.g0(iH);
            return iH;
        }

        public void k() {
            this.b.m(this.a.b, n.this.c, 0);
        }
    }

    private final class g implements b1 {
        private final int a;

        public g(int i) {
            this.a = i;
        }

        @Override // b7.b1
        public int e(l6.w wVar, k6.f fVar, int i) {
            return n.this.M(this.a, wVar, fVar, i);
        }

        @Override // b7.b1
        public boolean isReady() {
            return n.this.I(this.a);
        }

        @Override // b7.b1
        public void maybeThrowError() throws RtspMediaSource.c {
            if (n.this.l != null) {
                throw n.this.l;
            }
        }

        @Override // b7.b1
        public int skipData(long j) {
            return n.this.Q(this.a, j);
        }
    }

    public n(f7.b bVar, androidx.media3.exoplayer.rtsp.b.a aVar, Uri uri, d dVar, String str, SocketFactory socketFactory, boolean z) {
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

    private static v0<e6.e0> G(v0<f> v0Var) {
        v0.a aVar = new v0.a();
        for (int i = 0; i < v0Var.size(); i++) {
            aVar.i(new e6.e0(Integer.toString(i), (androidx.media3.common.a) com.google.common.base.s.s(((f) v0Var.get(i)).c.I())));
        }
        return aVar.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public androidx.media3.exoplayer.rtsp.d H(Uri uri) {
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
    public boolean J() {
        return this.n != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        if (this.r || this.s) {
            return;
        }
        for (int i = 0; i < this.e.size(); i++) {
            if (this.e.get(i).c.I() == null) {
                return;
            }
        }
        this.s = true;
        this.j = G(v0.r(this.e));
        ((b7.c0.a) com.google.common.base.s.s(this.i)).f(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        boolean zE = true;
        for (int i = 0; i < this.f.size(); i++) {
            zE &= this.f.get(i).e();
        }
        if (zE && this.t) {
            this.d.r1(this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        this.v = true;
        this.d.n1();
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
        v0 v0VarR = v0.r(this.e);
        this.e.clear();
        this.e.addAll(arrayList);
        this.f.clear();
        this.f.addAll(arrayList2);
        for (int i2 = 0; i2 < v0VarR.size(); i2++) {
            ((f) v0VarR.get(i2)).c();
        }
    }

    private boolean P(long j) {
        for (int i = 0; i < this.e.size(); i++) {
            if (!this.e.get(i).c.b0(j, this.p)) {
                return false;
            }
        }
        return true;
    }

    private boolean R() {
        return this.q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        this.p = true;
        for (int i = 0; i < this.e.size(); i++) {
            this.p &= this.e.get(i).d;
        }
    }

    static /* synthetic */ int f(n nVar) {
        int i = nVar.u;
        nVar.u = i + 1;
        return i;
    }

    boolean I(int i) {
        return !R() && this.e.get(i).e();
    }

    int M(int i, l6.w wVar, k6.f fVar, int i2) {
        if (R()) {
            return -3;
        }
        return this.e.get(i).f(wVar, fVar, i2);
    }

    public void N() {
        for (int i = 0; i < this.e.size(); i++) {
            this.e.get(i).g();
        }
        q0.m(this.d);
        this.r = true;
    }

    int Q(int i, long j) {
        if (R()) {
            return -3;
        }
        return this.e.get(i).j(j);
    }

    @Override // b7.c0
    public long a(long j, l6.d0 d0Var) {
        return j;
    }

    @Override // b7.c0, b7.c1
    public boolean b(k1 k1Var) {
        return isLoading();
    }

    @Override // b7.c0
    public void c(b7.c0.a aVar, long j) {
        this.i = aVar;
        try {
            this.d.v1();
        } catch (IOException e2) {
            this.k = e2;
            q0.m(this.d);
        }
    }

    @Override // b7.c0
    public void discardBuffer(long j, boolean z) {
        if (J()) {
            return;
        }
        for (int i = 0; i < this.e.size(); i++) {
            f fVar = this.e.get(i);
            if (!fVar.d) {
                fVar.c.r(j, z, true);
            }
        }
    }

    @Override // b7.c0
    public long g(e7.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < rVarArr.length; i++) {
            if (b1VarArr[i] != null && (rVarArr[i] == null || !zArr[i])) {
                b1VarArr[i] = null;
            }
        }
        this.f.clear();
        for (int i2 = 0; i2 < rVarArr.length; i2++) {
            e7.r rVar = rVarArr[i2];
            if (rVar != null) {
                e6.e0 trackGroup = rVar.getTrackGroup();
                int iIndexOf = ((v0) com.google.common.base.s.s(this.j)).indexOf(trackGroup);
                this.f.add(((f) com.google.common.base.s.s(this.e.get(iIndexOf))).a);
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
        L();
        return j;
    }

    @Override // b7.c0, b7.c1
    public long getBufferedPositionUs() {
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

    @Override // b7.c0, b7.c1
    public long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // b7.c0
    public l1 getTrackGroups() {
        com.google.common.base.s.y(this.s);
        return new l1((e6.e0[]) ((v0) com.google.common.base.s.s(this.j)).toArray(new e6.e0[0]));
    }

    @Override // b7.c0, b7.c1
    public boolean isLoading() {
        if (this.p) {
            return false;
        }
        return this.d.c1() == 2 || this.d.c1() == 1;
    }

    @Override // b7.c0
    public void maybeThrowPrepareError() throws IOException {
        IOException iOException = this.k;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // b7.c0
    public long readDiscontinuity() {
        if (!this.q) {
            return -9223372036854775807L;
        }
        this.q = false;
        return 0L;
    }

    @Override // b7.c0, b7.c1
    public void reevaluateBuffer(long j) {
    }

    @Override // b7.c0
    public long seekToUs(long j) {
        if (getBufferedPositionUs() == 0 && !this.v) {
            this.o = j;
            return j;
        }
        discardBuffer(j, false);
        this.m = j;
        if (J()) {
            int iC1 = this.d.c1();
            if (iC1 != 1) {
                if (iC1 != 2) {
                    throw new IllegalStateException();
                }
                this.n = j;
                this.d.p1(j);
                return j;
            }
        } else if (!P(j)) {
            this.n = j;
            if (this.p) {
                for (int i = 0; i < this.e.size(); i++) {
                    this.e.get(i).h();
                }
                if (this.v) {
                    this.d.y1(q0.A1(j));
                } else {
                    this.d.p1(j);
                }
            } else {
                this.d.p1(j);
            }
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                this.e.get(i2).i(j);
            }
        }
        return j;
    }
}
