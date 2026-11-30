package androidx.media3.exoplayer;

import android.text.TextUtils;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class d implements j1 {
    public static final com.google.common.collect.v0<String> u = com.google.common.collect.v0.D("file", "content", "data", "android.resource", "rawresource", "asset");
    private final e6.d0.c b;
    private final e6.d0.b c;
    private final f7.g d;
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
    private final com.google.common.collect.x0<String, Integer> r;
    private final ConcurrentHashMap<m6.k2, c> s;
    private long t;

    public static final class a {
        private final HashMap<String, Integer> a;
        private f7.g b;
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
            map.put(m6.k2.d.a, 144179200);
            this.c = 50000;
            this.d = ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT;
            this.e = 50000;
            this.f = 50000;
            this.g = ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT;
            this.h = ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT;
            this.i = 2000;
            this.j = ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT;
            this.k = -1;
            this.l = false;
            this.m = true;
            this.n = 0;
            this.o = false;
        }

        public d a() {
            com.google.common.base.s.y(!this.p);
            this.p = true;
            if (this.b == null) {
                this.b = new f7.g(true, 65536);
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
            com.google.common.base.s.y(!this.p);
            d.o(i3, 0, "bufferForPlaybackMs", "0");
            d.o(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
            d.o(i, i3, "minBufferMs", "bufferForPlaybackMs");
            d.o(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            d.o(i2, i, "maxBufferMs", "minBufferMs");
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
    }

    private final class b implements f7.b {
        private final HashMap<f7.a, m6.k2> a = new HashMap<>();
        private m6.k2 b;

        public b(m6.k2 k2Var) {
            this.b = k2Var;
        }

        private void c(f7.a aVar) {
            c cVar = (c) d.this.s.get((m6.k2) com.google.common.base.s.s(this.a.remove(aVar)));
            if (cVar != null) {
                cVar.a();
            }
        }

        @Override // f7.b
        public synchronized void a(f7.b.a aVar) {
            d.this.d.a(aVar);
            while (aVar != null) {
                c(aVar.a());
                aVar = aVar.next();
            }
        }

        @Override // f7.b
        public synchronized f7.a allocate() {
            f7.a aVarAllocate;
            aVarAllocate = d.this.d.allocate();
            this.a.put(aVarAllocate, this.b);
            c cVar = (c) d.this.s.get(this.b);
            if (cVar != null) {
                cVar.c();
            }
            return aVarAllocate;
        }

        @Override // f7.b
        public synchronized void b(f7.a aVar) {
            d.this.d.b(aVar);
            c(aVar);
        }

        @Override // f7.b
        public synchronized int getIndividualAllocationLength() {
            return d.this.d.getIndividualAllocationLength();
        }

        @Override // f7.b
        public synchronized void trim() {
            d.this.d.trim();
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
        this(new f7.g(true, 65536), 50000, ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT, 50000, 50000, ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT, ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT, 2000, ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT, -1, false, true, 0, false);
    }

    private boolean A(j1.a aVar) {
        e6.r.h hVar = aVar.b.n(aVar.b.h(aVar.c.a, this.c).c, this.b).c.b;
        if (hVar == null) {
            return false;
        }
        String scheme = hVar.a.getScheme();
        return TextUtils.isEmpty(scheme) || u.contains(scheme);
    }

    private boolean B(boolean z) {
        return z ? this.o : this.n;
    }

    private void C(m6.k2 k2Var) {
        c cVar = this.s.get(k2Var);
        if (cVar != null) {
            int i = cVar.a - 1;
            cVar.a = i;
            if (i == 0) {
                this.s.remove(k2Var);
                E();
            }
        }
    }

    private void D(m6.k2 k2Var) {
        c cVar = (c) com.google.common.base.s.s(this.s.get(k2Var));
        int iY = y(k2Var);
        if (iY == -1) {
            iY = 13107200;
        }
        cVar.c = iY;
        cVar.b = false;
    }

    private void E() {
        if (this.s.isEmpty()) {
            this.d.c();
        } else {
            this.d.d(r());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o(int i, int i2, String str, String str2) {
        com.google.common.base.s.n(i >= i2, "%s cannot be less than %s", str, str2);
    }

    private long s(boolean z) {
        return z ? this.l : this.k;
    }

    private long t(boolean z) {
        return z ? this.j : this.i;
    }

    private static int u(int i, boolean z) {
        switch (i) {
            case androidx.viewpager.widget.a.POSITION_NONE /* -2 */:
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
                return 131072;
            case 4:
                return 26214400;
            case 5:
            case 6:
                return 131072;
            default:
                throw new IllegalArgumentException();
        }
    }

    private long v(boolean z) {
        return z ? this.h : this.g;
    }

    private long w(boolean z) {
        return z ? this.f : this.e;
    }

    private int x(m6.k2 k2Var) {
        return ((c) com.google.common.base.s.s(this.s.get(k2Var))).c;
    }

    private int y(m6.k2 k2Var) {
        Integer num = (Integer) this.r.get(k2Var.a);
        return (num == null || num.intValue() == -1) ? this.m : num.intValue();
    }

    private int z(m6.k2 k2Var) {
        return ((c) com.google.common.base.s.s(this.s.get(k2Var))).b() * this.d.getIndividualAllocationLength();
    }

    @Override // androidx.media3.exoplayer.j1
    public void a(m6.k2 k2Var) {
        C(k2Var);
    }

    @Override // androidx.media3.exoplayer.j1
    public f7.b b(m6.k2 k2Var) {
        return new b(k2Var);
    }

    @Override // androidx.media3.exoplayer.j1
    public boolean c(j1.a aVar) {
        m6.k2 k2Var = aVar.a;
        c cVar = (c) com.google.common.base.s.s(this.s.get(k2Var));
        boolean z = z(k2Var) >= x(k2Var);
        if (k2Var.equals(m6.k2.d)) {
            return !z;
        }
        boolean zA = A(aVar);
        long jW = w(zA);
        long jV = v(zA);
        float f = aVar.f;
        if (f > 1.0f) {
            jW = Math.min(h6.q0.i0(jW, f), jV);
        }
        long jMax = Math.max(jW, 500000L);
        long j = aVar.e;
        if (j < jMax) {
            boolean z2 = B(zA) || !z;
            cVar.b = z2;
            if (!z2 && aVar.e < 500000) {
                h6.t.h("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j >= jV || z) {
            cVar.b = false;
        }
        return cVar.b;
    }

    @Override // androidx.media3.exoplayer.j1
    public long d(m6.k2 k2Var) {
        return this.p;
    }

    @Override // androidx.media3.exoplayer.j1
    public void e(m6.k2 k2Var) {
        long id = Thread.currentThread().getId();
        long j = this.t;
        com.google.common.base.s.z(j == -1 || j == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.t = id;
        c cVar = this.s.get(k2Var);
        if (cVar == null) {
            this.s.put(k2Var, new c());
        } else {
            cVar.a++;
        }
        D(k2Var);
    }

    @Override // androidx.media3.exoplayer.j1
    public boolean f(j1.a aVar) {
        boolean zA = A(aVar);
        long jO0 = h6.q0.o0(aVar.e, aVar.f);
        long jS = aVar.h ? s(zA) : t(zA);
        long j = aVar.i;
        if (j != -9223372036854775807L) {
            jS = Math.min(j / 2, jS);
        }
        if (jS <= 0 || jO0 >= jS) {
            return true;
        }
        return !B(zA) && z(aVar.a) >= x(aVar.a);
    }

    @Override // androidx.media3.exoplayer.j1
    public void g(j1.a aVar, b7.l1 l1Var, e7.r[] rVarArr) {
        int iY = y(aVar.a);
        c cVar = (c) com.google.common.base.s.s(this.s.get(aVar.a));
        if (iY == -1) {
            iY = p(aVar, rVarArr);
        }
        cVar.c = iY;
        E();
    }

    @Override // androidx.media3.exoplayer.j1
    public void h(m6.k2 k2Var) {
        C(k2Var);
        if (this.s.isEmpty()) {
            this.t = -1L;
        }
    }

    @Override // androidx.media3.exoplayer.j1
    public boolean j(m6.k2 k2Var, e6.d0 d0Var, b7.d0.b bVar, long j) {
        Iterator<c> it = this.s.values().iterator();
        while (it.hasNext()) {
            if (it.next().b) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.j1
    public boolean k(m6.k2 k2Var) {
        return this.q;
    }

    protected int p(j1.a aVar, e7.r[] rVarArr) {
        int iQ = q(rVarArr);
        if (iQ != -1) {
            return iQ;
        }
        boolean zA = A(aVar);
        int iU = 0;
        for (e7.r rVar : rVarArr) {
            if (rVar != null) {
                iU += u(rVar.getTrackGroup().c, zA);
            }
        }
        return h6.q0.o(iU, 13107200, 210239488);
    }

    @Deprecated
    protected int q(e7.r[] rVarArr) {
        return -1;
    }

    int r() {
        Iterator<c> it = this.s.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().c;
        }
        return i;
    }

    protected d(f7.g gVar, int i, int i2, int i3, int i4, int i5, int i10, int i11, int i12, int i13, boolean z, boolean z2, int i14, boolean z3, Map<String, Integer> map) {
        o(i5, 0, "bufferForPlaybackMs", "0");
        o(i10, 0, "bufferForPlaybackForLocalPlaybackMs", "0");
        o(i11, 0, "bufferForPlaybackAfterRebufferMs", "0");
        o(i12, 0, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", "0");
        o(i, i5, "minBufferMs", "bufferForPlaybackMs");
        o(i2, i10, "minBufferForLocalPlaybackMs", "bufferForPlaybackForLocalPlaybackMs");
        o(i, i11, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        o(i2, i12, "minBufferForLocalPlaybackMs", "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        o(i3, i, "maxBufferMs", "minBufferMs");
        o(i4, i2, "maxBufferForLocalPlaybackMs", "minBufferForLocalPlaybackMs");
        o(i14, 0, "backBufferDurationMs", "0");
        this.b = new e6.d0.c();
        this.c = new e6.d0.b();
        this.d = gVar;
        this.e = h6.q0.U0(i);
        this.f = h6.q0.U0(i2);
        this.g = h6.q0.U0(i3);
        this.h = h6.q0.U0(i4);
        this.i = h6.q0.U0(i5);
        this.j = h6.q0.U0(i10);
        this.k = h6.q0.U0(i11);
        this.l = h6.q0.U0(i12);
        this.m = i13;
        this.n = z;
        this.o = z2;
        this.p = h6.q0.U0(i14);
        this.q = z3;
        this.s = new ConcurrentHashMap<>();
        this.r = com.google.common.collect.x0.e(map);
        this.t = -1L;
    }

    protected d(f7.g gVar, int i, int i2, int i3, int i4, int i5, int i10, int i11, int i12, int i13, boolean z, boolean z2, int i14, boolean z3) {
        this(gVar, i, i2, i3, i4, i5, i10, i11, i12, i13, z, z2, i14, z3, com.google.common.collect.x0.p());
    }
}
