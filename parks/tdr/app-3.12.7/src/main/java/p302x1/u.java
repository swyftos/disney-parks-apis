package p302x1;

import M0.v;
import java.io.IOException;
import p042d1.InterfaceC3282q;

/* JADX INFO: compiled from: TrackFragment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f60293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f60294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f60295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f60296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f60297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f60298f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f60304l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public t f60306n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f60308p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f60309q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f60310r;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f60299g = new long[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f60300h = new int[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f60301i = new int[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long[] f60302j = new long[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean[] f60303k = new boolean[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean[] f60305m = new boolean[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final v f60307o = new v();

    public void a(v vVar) {
        vVar.l(this.f60307o.e(), 0, this.f60307o.g());
        this.f60307o.U(0);
        this.f60308p = false;
    }

    public void b(InterfaceC3282q interfaceC3282q) throws IOException {
        interfaceC3282q.readFully(this.f60307o.e(), 0, this.f60307o.g());
        this.f60307o.U(0);
        this.f60308p = false;
    }

    public long c(int i10) {
        return this.f60302j[i10];
    }

    public void d(int i10) {
        this.f60307o.Q(i10);
        this.f60304l = true;
        this.f60308p = true;
    }

    public void e(int i10, int i11) {
        this.f60297e = i10;
        this.f60298f = i11;
        if (this.f60300h.length < i10) {
            this.f60299g = new long[i10];
            this.f60300h = new int[i10];
        }
        if (this.f60301i.length < i11) {
            int i12 = (i11 * 125) / 100;
            this.f60301i = new int[i12];
            this.f60302j = new long[i12];
            this.f60303k = new boolean[i12];
            this.f60305m = new boolean[i12];
        }
    }

    public void f() {
        this.f60297e = 0;
        this.f60309q = 0L;
        this.f60310r = false;
        this.f60304l = false;
        this.f60308p = false;
        this.f60306n = null;
    }

    public boolean g(int i10) {
        return this.f60304l && this.f60305m[i10];
    }
}
