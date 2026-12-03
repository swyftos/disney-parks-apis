package androidx.media3.exoplayer;

import N0.C0574a;
import S0.u1;
import com.densowave.qrdecodelib.BuildConfig;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.media3.exoplayer.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultLoadControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0874f implements S {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p008b1.f f10709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f10711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f10712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f10713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f10714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f10715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f10716i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f10717j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HashMap<u1, b> f10718k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f10719l;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.f$b */
    /* JADX INFO: compiled from: DefaultLoadControl.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10721b;

        private b() {
        }
    }

    public C0874f() {
        this(new p008b1.f(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    private static void t(int i5, int i6, String str, String str2) {
        C0574a.b(i5 >= i6, str + " cannot be less than " + str2);
    }

    private static int w(int i5) {
        switch (i5) {
            case -2:
                return 0;
            case BuildConfig.VERSION_CODE /* -1 */:
            default:
                throw new IllegalArgumentException();
            case 0:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return 131072000;
            case 3:
            case 4:
            case 5:
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return 131072;
        }
    }

    private void x(u1 u1Var) {
        if (this.f10718k.remove(u1Var) != null) {
            z();
        }
    }

    private void y(u1 u1Var) {
        b bVar = (b) C0574a.e(this.f10718k.get(u1Var));
        int i5 = this.f10714g;
        if (i5 == -1) {
            i5 = 13107200;
        }
        bVar.f10721b = i5;
        bVar.f10720a = false;
    }

    private void z() {
        if (this.f10718k.isEmpty()) {
            this.f10709b.g();
        } else {
            this.f10709b.h(v());
        }
    }

    @Override // androidx.media3.exoplayer.S
    public boolean a(S.a aVar) {
        long jG0 = N0.G.g0(aVar.f10211e, aVar.f10212f);
        long jMin = aVar.f10214h ? this.f10713f : this.f10712e;
        long j5 = aVar.f10215i;
        if (j5 != -9223372036854775807L) {
            jMin = Math.min(j5 / 2, jMin);
        }
        if (jMin <= 0 || jG0 >= jMin) {
            return true;
        }
        return !this.f10715h && this.f10709b.f() >= v();
    }

    @Override // androidx.media3.exoplayer.S
    public long b(u1 u1Var) {
        return this.f10716i;
    }

    @Override // androidx.media3.exoplayer.S
    public void d(u1 u1Var, K0.E e5, androidx.media3.exoplayer.source.r.b bVar, p0[] p0VarArr, Y0.v vVar, p002a1.x[] xVarArr) {
        b bVar2 = (b) C0574a.e(this.f10718k.get(u1Var));
        int iU = this.f10714g;
        if (iU == -1) {
            iU = u(p0VarArr, xVarArr);
        }
        bVar2.f10721b = iU;
        z();
    }

    @Override // androidx.media3.exoplayer.S
    public boolean e(u1 u1Var) {
        return this.f10717j;
    }

    @Override // androidx.media3.exoplayer.S
    public p008b1.b i() {
        return this.f10709b;
    }

    @Override // androidx.media3.exoplayer.S
    public void k(u1 u1Var) {
        x(u1Var);
    }

    @Override // androidx.media3.exoplayer.S
    public boolean l(S.a aVar) {
        b bVar = (b) C0574a.e(this.f10718k.get(aVar.f10207a));
        boolean z4 = true;
        boolean z5 = this.f10709b.f() >= v();
        long jMin = this.f10710c;
        float f5 = aVar.f10212f;
        if (f5 > 1.0f) {
            jMin = Math.min(N0.G.b0(jMin, f5), this.f10711d);
        }
        long jMax = Math.max(jMin, 500000L);
        long j5 = aVar.f10211e;
        if (j5 < jMax) {
            if (!this.f10715h && z5) {
                z4 = false;
            }
            bVar.f10720a = z4;
            if (!z4 && j5 < 500000) {
                N0.m.h("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j5 >= this.f10711d || z5) {
            bVar.f10720a = false;
        }
        return bVar.f10720a;
    }

    @Override // androidx.media3.exoplayer.S
    public void q(u1 u1Var) {
        long id = Thread.currentThread().getId();
        long j5 = this.f10719l;
        C0574a.h(j5 == -1 || j5 == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.f10719l = id;
        if (!this.f10718k.containsKey(u1Var)) {
            this.f10718k.put(u1Var, new b());
        }
        y(u1Var);
    }

    @Override // androidx.media3.exoplayer.S
    public void s(u1 u1Var) {
        x(u1Var);
        if (this.f10718k.isEmpty()) {
            this.f10719l = -1L;
        }
    }

    protected int u(p0[] p0VarArr, p002a1.x[] xVarArr) {
        int iW = 0;
        for (int i5 = 0; i5 < p0VarArr.length; i5++) {
            if (xVarArr[i5] != null) {
                iW += w(p0VarArr[i5].h());
            }
        }
        return Math.max(13107200, iW);
    }

    int v() {
        Iterator<b> it = this.f10718k.values().iterator();
        int i5 = 0;
        while (it.hasNext()) {
            i5 += it.next().f10721b;
        }
        return i5;
    }

    protected C0874f(p008b1.f fVar, int i5, int i6, int i7, int i8, int i9, boolean z4, int i10, boolean z5) {
        t(i7, 0, "bufferForPlaybackMs", "0");
        t(i8, 0, "bufferForPlaybackAfterRebufferMs", "0");
        t(i5, i7, "minBufferMs", "bufferForPlaybackMs");
        t(i5, i8, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        t(i6, i5, "maxBufferMs", "minBufferMs");
        t(i10, 0, "backBufferDurationMs", "0");
        this.f10709b = fVar;
        this.f10710c = N0.G.L0(i5);
        this.f10711d = N0.G.L0(i6);
        this.f10712e = N0.G.L0(i7);
        this.f10713f = N0.G.L0(i8);
        this.f10714g = i9;
        this.f10715h = z4;
        this.f10716i = N0.G.L0(i10);
        this.f10717j = z5;
        this.f10718k = new HashMap<>();
        this.f10719l = -1L;
    }
}
