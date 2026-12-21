package G1;

import android.text.Layout;

/* JADX INFO: compiled from: TtmlStyle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2290e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f2296k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f2297l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Layout.Alignment f2300o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Layout.Alignment f2301p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f2303r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2291f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2292g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2293h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2294i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2295j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2298m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2299n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2302q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f2304s = Float.MAX_VALUE;

    private g r(g gVar, boolean z10) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f2288c && gVar.f2288c) {
                w(gVar.f2287b);
            }
            if (this.f2293h == -1) {
                this.f2293h = gVar.f2293h;
            }
            if (this.f2294i == -1) {
                this.f2294i = gVar.f2294i;
            }
            if (this.f2286a == null && (str = gVar.f2286a) != null) {
                this.f2286a = str;
            }
            if (this.f2291f == -1) {
                this.f2291f = gVar.f2291f;
            }
            if (this.f2292g == -1) {
                this.f2292g = gVar.f2292g;
            }
            if (this.f2299n == -1) {
                this.f2299n = gVar.f2299n;
            }
            if (this.f2300o == null && (alignment2 = gVar.f2300o) != null) {
                this.f2300o = alignment2;
            }
            if (this.f2301p == null && (alignment = gVar.f2301p) != null) {
                this.f2301p = alignment;
            }
            if (this.f2302q == -1) {
                this.f2302q = gVar.f2302q;
            }
            if (this.f2295j == -1) {
                this.f2295j = gVar.f2295j;
                this.f2296k = gVar.f2296k;
            }
            if (this.f2303r == null) {
                this.f2303r = gVar.f2303r;
            }
            if (this.f2304s == Float.MAX_VALUE) {
                this.f2304s = gVar.f2304s;
            }
            if (z10 && !this.f2290e && gVar.f2290e) {
                u(gVar.f2289d);
            }
            if (z10 && this.f2298m == -1 && (i10 = gVar.f2298m) != -1) {
                this.f2298m = i10;
            }
        }
        return this;
    }

    public g A(String str) {
        this.f2297l = str;
        return this;
    }

    public g B(boolean z10) {
        this.f2294i = z10 ? 1 : 0;
        return this;
    }

    public g C(boolean z10) {
        this.f2291f = z10 ? 1 : 0;
        return this;
    }

    public g D(Layout.Alignment alignment) {
        this.f2301p = alignment;
        return this;
    }

    public g E(int i10) {
        this.f2299n = i10;
        return this;
    }

    public g F(int i10) {
        this.f2298m = i10;
        return this;
    }

    public g G(float f10) {
        this.f2304s = f10;
        return this;
    }

    public g H(Layout.Alignment alignment) {
        this.f2300o = alignment;
        return this;
    }

    public g I(boolean z10) {
        this.f2302q = z10 ? 1 : 0;
        return this;
    }

    public g J(b bVar) {
        this.f2303r = bVar;
        return this;
    }

    public g K(boolean z10) {
        this.f2292g = z10 ? 1 : 0;
        return this;
    }

    public g a(g gVar) {
        return r(gVar, true);
    }

    public int b() {
        if (this.f2290e) {
            return this.f2289d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public int c() {
        if (this.f2288c) {
            return this.f2287b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    public String d() {
        return this.f2286a;
    }

    public float e() {
        return this.f2296k;
    }

    public int f() {
        return this.f2295j;
    }

    public String g() {
        return this.f2297l;
    }

    public Layout.Alignment h() {
        return this.f2301p;
    }

    public int i() {
        return this.f2299n;
    }

    public int j() {
        return this.f2298m;
    }

    public float k() {
        return this.f2304s;
    }

    public int l() {
        int i10 = this.f2293h;
        if (i10 == -1 && this.f2294i == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f2294i == 1 ? 2 : 0);
    }

    public Layout.Alignment m() {
        return this.f2300o;
    }

    public boolean n() {
        return this.f2302q == 1;
    }

    public b o() {
        return this.f2303r;
    }

    public boolean p() {
        return this.f2290e;
    }

    public boolean q() {
        return this.f2288c;
    }

    public boolean s() {
        return this.f2291f == 1;
    }

    public boolean t() {
        return this.f2292g == 1;
    }

    public g u(int i10) {
        this.f2289d = i10;
        this.f2290e = true;
        return this;
    }

    public g v(boolean z10) {
        this.f2293h = z10 ? 1 : 0;
        return this;
    }

    public g w(int i10) {
        this.f2287b = i10;
        this.f2288c = true;
        return this;
    }

    public g x(String str) {
        this.f2286a = str;
        return this;
    }

    public g y(float f10) {
        this.f2296k = f10;
        return this;
    }

    public g z(int i10) {
        this.f2295j = i10;
        return this;
    }
}
