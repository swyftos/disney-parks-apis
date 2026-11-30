package androidx.media3.exoplayer;

import android.text.TextUtils;
import com.baidu.mapapi.UIMsg;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class d implements j1 {
    public static final com.google.common.collect.j0<String> u = com.google.common.collect.j0.C("file", "content", "data", "android.resource", "rawresource", "asset");
    private final x5.d0.c b;
    private final x5.d0.b c;
    private final androidx.media3.exoplayer.upstream.g d;
    private final long e;
    private final long f;
    private final long g;
    private final long h;
    private final long i;
    private final long j;
    private final long k;
    private final long l;
    private final int m;
    private final boolean n;
    private final boolean o;
    private final long p;
    private final boolean q;
    private final com.google.common.collect.l0<String, Integer> r;
    private final ConcurrentHashMap<g6.k2, c> s;
    private long t;

    public static final class a {
        private final HashMap<String, Integer> a;
        private androidx.media3.exoplayer.upstream.g b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;
        private int j;
        private int k;
        private boolean l;
        private boolean m;
        private int n;
        private boolean o;
        private boolean p;
        private Boolean q;

        public a() {
            HashMap<String, Integer> map = new HashMap<>();
            this.a = map;
            map.put(g6.k2.d.a, 144179200);
            this.c = 50000;
            this.d = 1000;
            this.e = 50000;
            this.f = 50000;
            this.g = 1000;
            this.h = 1000;
            this.i = 2000;
            this.j = 1000;
            this.k = -1;
            this.l = false;
            this.m = true;
            this.n = 0;
            this.o = false;
        }

        public d a() {
            com.google.common.base.p.y(!this.p);
            this.p = true;
            if (this.b == null) {
                this.b = new androidx.media3.exoplayer.upstream.g(true, 65536);
            }
            Boolean bool = this.q;
            if (bool != null && bool.booleanValue()) {
                this.d = this.c;
                this.f = this.e;
                this.h = this.g;
                this.j = this.i;
                this.m = this.l;
            }
            return new d(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.a);
        }

        public a b(int i, int i2, int i3, int i4) {
            com.google.common.base.p.y(!this.p);
            d.v(i3, 0, "bufferForPlaybackMs", "0");
            d.v(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
            d.v(i, i3, "minBufferMs", "bufferForPlaybackMs");
            d.v(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            d.v(i2, i, "maxBufferMs", "minBufferMs");
            this.c = i;
            this.e = i2;
            this.g = i3;
            this.i = i4;
            this.d = i;
            this.f = i2;
            this.h = i3;
            this.j = i4;
            if (this.q == null) {
                this.q = Boolean.TRUE;
            }
            return this;
        }

        public a c(boolean z) {
            com.google.common.base.p.y(!this.p);
            this.l = z;
            this.m = z;
            if (this.q == null) {
                this.q = Boolean.TRUE;
            }
            return this;
        }
    }

    private final class b implements androidx.media3.exoplayer.upstream.b {
        private final HashMap<androidx.media3.exoplayer.upstream.a, g6.k2> a = new HashMap<>();
        private g6.k2 b;

        public b(g6.k2 k2Var) {
            this.b = k2Var;
        }

        private void f(androidx.media3.exoplayer.upstream.a aVar) {
            c cVar = (c) d.this.s.get((g6.k2) com.google.common.base.p.s(this.a.remove(aVar)));
            if (cVar != null) {
                cVar.a();
            }
        }

        @Override // androidx.media3.exoplayer.upstream.b
        public synchronized void a(androidx.media3.exoplayer.upstream.b.a aVar) {
            d.this.d.a(aVar);
            while (aVar != null) {
                f(aVar.a());
                aVar = aVar.next();
            }
        }

        @Override // androidx.media3.exoplayer.upstream.b
        public synchronized void b() {
            d.this.d.b();
        }

        @Override // androidx.media3.exoplayer.upstream.b
        public synchronized androidx.media3.exoplayer.upstream.a c() {
            androidx.media3.exoplayer.upstream.a aVarC;
            aVarC = d.this.d.c();
            this.a.put(aVarC, this.b);
            c cVar = (c) d.this.s.get(this.b);
            if (cVar != null) {
                cVar.c();
            }
            return aVarC;
        }

        @Override // androidx.media3.exoplayer.upstream.b
        public synchronized void d(androidx.media3.exoplayer.upstream.a aVar) {
            d.this.d.d(aVar);
            f(aVar);
        }

        @Override // androidx.media3.exoplayer.upstream.b
        public synchronized int e() {
            return d.this.d.e();
        }
    }

    private static class c {
        public int a = 1;
        public boolean b;
        public int c;
        private int d;

        public synchronized void a() {
            this.d--;
        }

        public synchronized int b() {
            return this.d;
        }

        public synchronized void c() {
            this.d++;
        }
    }

    public d() {
        this(new androidx.media3.exoplayer.upstream.g(true, 65536), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, -1, false, true, 0, false);
    }

    private long A(boolean z) {
        return z ? this.j : this.i;
    }

    private static int B(int i, boolean z) {
        switch (i) {
            case -2:
                return 0;
            case -1:
                return 13107200;
            case 0:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return z ? 19660800 : 131072000;
            case 3:
                return UIMsg.m_AppUI.MSG_CLOUD_SEARCH_RETURN_RESULT;
            case 4:
                return 26214400;
            case 5:
            case 6:
                return UIMsg.m_AppUI.MSG_CLOUD_SEARCH_RETURN_RESULT;
            default:
                throw new IllegalArgumentException();
        }
    }

    private long C(boolean z) {
        return z ? this.h : this.g;
    }

    private long D(boolean z) {
        return z ? this.f : this.e;
    }

    private int E(g6.k2 k2Var) {
        return ((c) com.google.common.base.p.s(this.s.get(k2Var))).c;
    }

    private int F(g6.k2 k2Var) {
        Integer num = (Integer) this.r.get(k2Var.a);
        return (num == null || num.intValue() == -1) ? this.m : num.intValue();
    }

    private int G(g6.k2 k2Var) {
        return ((c) com.google.common.base.p.s(this.s.get(k2Var))).b() * this.d.e();
    }

    private boolean H(j1.a aVar) {
        x5.r.h hVar = aVar.b.n(aVar.b.h(aVar.c.a, this.c).c, this.b).c.b;
        if (hVar == null) {
            return false;
        }
        String scheme = hVar.a.getScheme();
        return TextUtils.isEmpty(scheme) || u.contains(scheme);
    }

    private boolean I(boolean z) {
        return z ? this.o : this.n;
    }

    private void J(g6.k2 k2Var) {
        c cVar = this.s.get(k2Var);
        if (cVar != null) {
            int i = cVar.a - 1;
            cVar.a = i;
            if (i == 0) {
                this.s.remove(k2Var);
                L();
            }
        }
    }

    private void K(g6.k2 k2Var) {
        c cVar = (c) com.google.common.base.p.s(this.s.get(k2Var));
        int iF = F(k2Var);
        if (iF == -1) {
            iF = 13107200;
        }
        cVar.c = iF;
        cVar.b = false;
    }

    private void L() {
        if (this.s.isEmpty()) {
            this.d.f();
        } else {
            this.d.g(y());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void v(int i, int i2, String str, String str2) {
        com.google.common.base.p.n(i >= i2, "%s cannot be less than %s", str, str2);
    }

    private long z(boolean z) {
        return z ? this.l : this.k;
    }

    @Override // androidx.media3.exoplayer.j1
    public androidx.media3.exoplayer.upstream.b d(g6.k2 k2Var) {
        return new b(k2Var);
    }

    @Override // androidx.media3.exoplayer.j1
    public boolean e(g6.k2 k2Var) {
        return this.q;
    }

    @Override // androidx.media3.exoplayer.j1
    public boolean f(j1.a aVar) {
        g6.k2 k2Var = aVar.a;
        c cVar = (c) com.google.common.base.p.s(this.s.get(k2Var));
        boolean z = G(k2Var) >= E(k2Var);
        if (k2Var.equals(g6.k2.d)) {
            return !z;
        }
        boolean zH = H(aVar);
        long jD = D(zH);
        long jC = C(zH);
        float f = aVar.f;
        if (f > 1.0f) {
            jD = Math.min(z5.t0.i0(jD, f), jC);
        }
        long jMax = Math.max(jD, 500000L);
        long j = aVar.e;
        if (j < jMax) {
            boolean z2 = I(zH) || !z;
            cVar.b = z2;
            if (!z2 && aVar.e < 500000) {
                z5.v.h("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j >= jC || z) {
            cVar.b = false;
        }
        return cVar.b;
    }

    @Override // androidx.media3.exoplayer.j1
    public void g(j1.a aVar, z6.l1 l1Var, androidx.media3.exoplayer.trackselection.r[] rVarArr) {
        int iF = F(aVar.a);
        c cVar = (c) com.google.common.base.p.s(this.s.get(aVar.a));
        if (iF == -1) {
            iF = w(aVar, rVarArr);
        }
        cVar.c = iF;
        L();
    }

    @Override // androidx.media3.exoplayer.j1
    public void h(g6.k2 k2Var) {
        J(k2Var);
    }

    @Override // androidx.media3.exoplayer.j1
    public boolean j(j1.a aVar) {
        boolean zH = H(aVar);
        long jO0 = z5.t0.o0(aVar.e, aVar.f);
        long jZ = aVar.h ? z(zH) : A(zH);
        long j = aVar.i;
        if (j != -9223372036854775807L) {
            jZ = Math.min(j / 2, jZ);
        }
        if (jZ <= 0 || jO0 >= jZ) {
            return true;
        }
        return !I(zH) && G(aVar.a) >= E(aVar.a);
    }

    @Override // androidx.media3.exoplayer.j1
    public boolean k(g6.k2 k2Var, x5.d0 d0Var, z6.d0.b bVar, long j) {
        Iterator<c> it = this.s.values().iterator();
        while (it.hasNext()) {
            if (it.next().b) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.j1
    public long m(g6.k2 k2Var) {
        return this.p;
    }

    @Override // androidx.media3.exoplayer.j1
    public void q(g6.k2 k2Var) {
        J(k2Var);
        if (this.s.isEmpty()) {
            this.t = -1L;
        }
    }

    @Override // androidx.media3.exoplayer.j1
    public void r(g6.k2 k2Var) {
        long id = Thread.currentThread().getId();
        long j = this.t;
        com.google.common.base.p.z(j == -1 || j == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.t = id;
        c cVar = this.s.get(k2Var);
        if (cVar == null) {
            this.s.put(k2Var, new c());
        } else {
            cVar.a++;
        }
        K(k2Var);
    }

    protected int w(j1.a aVar, androidx.media3.exoplayer.trackselection.r[] rVarArr) {
        int iX = x(rVarArr);
        if (iX != -1) {
            return iX;
        }
        boolean zH = H(aVar);
        int iB = 0;
        for (androidx.media3.exoplayer.trackselection.r rVar : rVarArr) {
            if (rVar != null) {
                iB += B(rVar.getTrackGroup().c, zH);
            }
        }
        return z5.t0.o(iB, 13107200, 210239488);
    }

    @Deprecated
    protected int x(androidx.media3.exoplayer.trackselection.r[] rVarArr) {
        return -1;
    }

    int y() {
        Iterator<c> it = this.s.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().c;
        }
        return i;
    }

    protected d(androidx.media3.exoplayer.upstream.g gVar, int i, int i2, int i3, int i4, int i5, int i10, int i11, int i12, int i13, boolean z, boolean z2, int i14, boolean z3, Map<String, Integer> map) {
        v(i5, 0, "bufferForPlaybackMs", "0");
        v(i10, 0, "bufferForPlaybackForLocalPlaybackMs", "0");
        v(i11, 0, "bufferForPlaybackAfterRebufferMs", "0");
        v(i12, 0, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", "0");
        v(i, i5, "minBufferMs", "bufferForPlaybackMs");
        v(i2, i10, "minBufferForLocalPlaybackMs", "bufferForPlaybackForLocalPlaybackMs");
        v(i, i11, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        v(i2, i12, "minBufferForLocalPlaybackMs", "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        v(i3, i, "maxBufferMs", "minBufferMs");
        v(i4, i2, "maxBufferForLocalPlaybackMs", "minBufferForLocalPlaybackMs");
        v(i14, 0, "backBufferDurationMs", "0");
        this.b = new x5.d0.c();
        this.c = new x5.d0.b();
        this.d = gVar;
        this.e = z5.t0.U0(i);
        this.f = z5.t0.U0(i2);
        this.g = z5.t0.U0(i3);
        this.h = z5.t0.U0(i4);
        this.i = z5.t0.U0(i5);
        this.j = z5.t0.U0(i10);
        this.k = z5.t0.U0(i11);
        this.l = z5.t0.U0(i12);
        this.m = i13;
        this.n = z;
        this.o = z2;
        this.p = z5.t0.U0(i14);
        this.q = z3;
        this.s = new ConcurrentHashMap<>();
        this.r = com.google.common.collect.l0.f(map);
        this.t = -1L;
    }

    protected d(androidx.media3.exoplayer.upstream.g gVar, int i, int i2, int i3, int i4, int i5, int i10, int i11, int i12, int i13, boolean z, boolean z2, int i14, boolean z3) {
        this(gVar, i, i2, i3, i4, i5, i10, i11, i12, i13, z, z2, i14, z3, com.google.common.collect.l0.n());
    }
}
