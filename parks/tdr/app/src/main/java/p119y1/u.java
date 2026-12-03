package p119y1;

import N0.v;
import java.io.IOException;
import p023e1.InterfaceC1162q;

/* JADX INFO: compiled from: TrackFragment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f21649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f21650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f21651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f21652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21654f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f21660l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public t f21662n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f21664p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f21665q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f21666r;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f21655g = new long[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f21656h = new int[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f21657i = new int[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long[] f21658j = new long[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean[] f21659k = new boolean[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean[] f21661m = new boolean[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final v f21663o = new v();

    public void a(v vVar) {
        vVar.l(this.f21663o.e(), 0, this.f21663o.g());
        this.f21663o.U(0);
        this.f21664p = false;
    }

    public void b(InterfaceC1162q interfaceC1162q) throws IOException {
        interfaceC1162q.readFully(this.f21663o.e(), 0, this.f21663o.g());
        this.f21663o.U(0);
        this.f21664p = false;
    }

    public long c(int i5) {
        return this.f21658j[i5];
    }

    public void d(int i5) {
        this.f21663o.Q(i5);
        this.f21660l = true;
        this.f21664p = true;
    }

    public void e(int i5, int i6) {
        this.f21653e = i5;
        this.f21654f = i6;
        if (this.f21656h.length < i5) {
            this.f21655g = new long[i5];
            this.f21656h = new int[i5];
        }
        if (this.f21657i.length < i6) {
            int i7 = (i6 * 125) / 100;
            this.f21657i = new int[i7];
            this.f21658j = new long[i7];
            this.f21659k = new boolean[i7];
            this.f21661m = new boolean[i7];
        }
    }

    public void f() {
        this.f21653e = 0;
        this.f21665q = 0L;
        this.f21666r = false;
        this.f21660l = false;
        this.f21664p = false;
        this.f21662n = null;
    }

    public boolean g(int i5) {
        return this.f21660l && this.f21661m[i5];
    }
}
