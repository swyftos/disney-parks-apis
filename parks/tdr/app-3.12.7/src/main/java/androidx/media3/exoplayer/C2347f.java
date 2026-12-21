package androidx.media3.exoplayer;

import M0.C1466a;
import R0.u1;
import com.densowave.qrdecodelib.BuildConfig;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.media3.exoplayer.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultLoadControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C2347f implements S {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p002a1.f f20061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f20062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f20063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f20064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f20065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f20066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f20067h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f20068i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f20069j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HashMap<u1, b> f20070k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f20071l;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.f$b */
    /* JADX INFO: compiled from: DefaultLoadControl.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f20072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20073b;

        private b() {
        }
    }

    public C2347f() {
        this(new p002a1.f(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    private static void t(int i10, int i11, String str, String str2) {
        C1466a.b(i10 >= i11, str + " cannot be less than " + str2);
    }

    private static int w(int i10) {
        switch (i10) {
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
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return 131072;
        }
    }

    private void x(u1 u1Var) {
        if (this.f20070k.remove(u1Var) != null) {
            z();
        }
    }

    private void y(u1 u1Var) {
        b bVar = (b) C1466a.e(this.f20070k.get(u1Var));
        int i10 = this.f20066g;
        if (i10 == -1) {
            i10 = 13107200;
        }
        bVar.f20073b = i10;
        bVar.f20072a = false;
    }

    private void z() {
        if (this.f20070k.isEmpty()) {
            this.f20061b.g();
        } else {
            this.f20061b.h(v());
        }
    }

    @Override // androidx.media3.exoplayer.S
    public boolean a(S.a aVar) {
        long jG0 = M0.G.g0(aVar.f19563e, aVar.f19564f);
        long jMin = aVar.f19566h ? this.f20065f : this.f20064e;
        long j10 = aVar.f19567i;
        if (j10 != -9223372036854775807L) {
            jMin = Math.min(j10 / 2, jMin);
        }
        if (jMin <= 0 || jG0 >= jMin) {
            return true;
        }
        return !this.f20067h && this.f20061b.f() >= v();
    }

    @Override // androidx.media3.exoplayer.S
    public void c(u1 u1Var) {
        x(u1Var);
        if (this.f20070k.isEmpty()) {
            this.f20071l = -1L;
        }
    }

    @Override // androidx.media3.exoplayer.S
    public void d(u1 u1Var) {
        x(u1Var);
    }

    @Override // androidx.media3.exoplayer.S
    public void e(u1 u1Var, J0.E e10, androidx.media3.exoplayer.source.r.b bVar, p0[] p0VarArr, X0.v vVar, Z0.x[] xVarArr) {
        b bVar2 = (b) C1466a.e(this.f20070k.get(u1Var));
        int iU = this.f20066g;
        if (iU == -1) {
            iU = u(p0VarArr, xVarArr);
        }
        bVar2.f20073b = iU;
        z();
    }

    @Override // androidx.media3.exoplayer.S
    public void h(u1 u1Var) {
        long id = Thread.currentThread().getId();
        long j10 = this.f20071l;
        C1466a.h(j10 == -1 || j10 == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.f20071l = id;
        if (!this.f20070k.containsKey(u1Var)) {
            this.f20070k.put(u1Var, new b());
        }
        y(u1Var);
    }

    @Override // androidx.media3.exoplayer.S
    public p002a1.b k() {
        return this.f20061b;
    }

    @Override // androidx.media3.exoplayer.S
    public boolean m(S.a aVar) {
        b bVar = (b) C1466a.e(this.f20070k.get(aVar.f19559a));
        boolean z10 = true;
        boolean z11 = this.f20061b.f() >= v();
        long jMin = this.f20062c;
        float f10 = aVar.f19564f;
        if (f10 > 1.0f) {
            jMin = Math.min(M0.G.b0(jMin, f10), this.f20063d);
        }
        long jMax = Math.max(jMin, 500000L);
        long j10 = aVar.f19563e;
        if (j10 < jMax) {
            if (!this.f20067h && z11) {
                z10 = false;
            }
            bVar.f20072a = z10;
            if (!z10 && j10 < 500000) {
                M0.m.h("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j10 >= this.f20063d || z11) {
            bVar.f20072a = false;
        }
        return bVar.f20072a;
    }

    @Override // androidx.media3.exoplayer.S
    public long n(u1 u1Var) {
        return this.f20068i;
    }

    @Override // androidx.media3.exoplayer.S
    public boolean q(u1 u1Var) {
        return this.f20069j;
    }

    protected int u(p0[] p0VarArr, Z0.x[] xVarArr) {
        int iW = 0;
        for (int i10 = 0; i10 < p0VarArr.length; i10++) {
            if (xVarArr[i10] != null) {
                iW += w(p0VarArr[i10].h());
            }
        }
        return Math.max(13107200, iW);
    }

    int v() {
        Iterator<b> it = this.f20070k.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += it.next().f20073b;
        }
        return i10;
    }

    protected C2347f(p002a1.f fVar, int i10, int i11, int i12, int i13, int i14, boolean z10, int i15, boolean z11) {
        t(i12, 0, "bufferForPlaybackMs", "0");
        t(i13, 0, "bufferForPlaybackAfterRebufferMs", "0");
        t(i10, i12, "minBufferMs", "bufferForPlaybackMs");
        t(i10, i13, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        t(i11, i10, "maxBufferMs", "minBufferMs");
        t(i15, 0, "backBufferDurationMs", "0");
        this.f20061b = fVar;
        this.f20062c = M0.G.L0(i10);
        this.f20063d = M0.G.L0(i11);
        this.f20064e = M0.G.L0(i12);
        this.f20065f = M0.G.L0(i13);
        this.f20066g = i14;
        this.f20067h = z10;
        this.f20068i = M0.G.L0(i15);
        this.f20069j = z11;
        this.f20070k = new HashMap<>();
        this.f20071l = -1L;
    }
}
