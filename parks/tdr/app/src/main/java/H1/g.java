package H1;

import android.text.Layout;

/* JADX INFO: compiled from: TtmlStyle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1226e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f1232k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f1233l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Layout.Alignment f1236o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Layout.Alignment f1237p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f1239r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1227f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1228g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1229h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1230i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1231j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1234m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1235n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1238q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f1240s = Float.MAX_VALUE;

    private g r(g gVar, boolean z4) {
        int i5;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f1224c && gVar.f1224c) {
                w(gVar.f1223b);
            }
            if (this.f1229h == -1) {
                this.f1229h = gVar.f1229h;
            }
            if (this.f1230i == -1) {
                this.f1230i = gVar.f1230i;
            }
            if (this.f1222a == null && (str = gVar.f1222a) != null) {
                this.f1222a = str;
            }
            if (this.f1227f == -1) {
                this.f1227f = gVar.f1227f;
            }
            if (this.f1228g == -1) {
                this.f1228g = gVar.f1228g;
            }
            if (this.f1235n == -1) {
                this.f1235n = gVar.f1235n;
            }
            if (this.f1236o == null && (alignment2 = gVar.f1236o) != null) {
                this.f1236o = alignment2;
            }
            if (this.f1237p == null && (alignment = gVar.f1237p) != null) {
                this.f1237p = alignment;
            }
            if (this.f1238q == -1) {
                this.f1238q = gVar.f1238q;
            }
            if (this.f1231j == -1) {
                this.f1231j = gVar.f1231j;
                this.f1232k = gVar.f1232k;
            }
            if (this.f1239r == null) {
                this.f1239r = gVar.f1239r;
            }
            if (this.f1240s == Float.MAX_VALUE) {
                this.f1240s = gVar.f1240s;
            }
            if (z4 && !this.f1226e && gVar.f1226e) {
                u(gVar.f1225d);
            }
            if (z4 && this.f1234m == -1 && (i5 = gVar.f1234m) != -1) {
                this.f1234m = i5;
            }
        }
        return this;
    }

    public g A(String str) {
        this.f1233l = str;
        return this;
    }

    public g B(boolean z4) {
        this.f1230i = z4 ? 1 : 0;
        return this;
    }

    public g C(boolean z4) {
        this.f1227f = z4 ? 1 : 0;
        return this;
    }

    public g D(Layout.Alignment alignment) {
        this.f1237p = alignment;
        return this;
    }

    public g E(int i5) {
        this.f1235n = i5;
        return this;
    }

    public g F(int i5) {
        this.f1234m = i5;
        return this;
    }

    public g G(float f5) {
        this.f1240s = f5;
        return this;
    }

    public g H(Layout.Alignment alignment) {
        this.f1236o = alignment;
        return this;
    }

    public g I(boolean z4) {
        this.f1238q = z4 ? 1 : 0;
        return this;
    }

    public g J(b bVar) {
        this.f1239r = bVar;
        return this;
    }

    public g K(boolean z4) {
        this.f1228g = z4 ? 1 : 0;
        return this;
    }

    public g a(g gVar) {
        return r(gVar, true);
    }

    public int b() {
        if (this.f1226e) {
            return this.f1225d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public int c() {
        if (this.f1224c) {
            return this.f1223b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    public String d() {
        return this.f1222a;
    }

    public float e() {
        return this.f1232k;
    }

    public int f() {
        return this.f1231j;
    }

    public String g() {
        return this.f1233l;
    }

    public Layout.Alignment h() {
        return this.f1237p;
    }

    public int i() {
        return this.f1235n;
    }

    public int j() {
        return this.f1234m;
    }

    public float k() {
        return this.f1240s;
    }

    public int l() {
        int i5 = this.f1229h;
        if (i5 == -1 && this.f1230i == -1) {
            return -1;
        }
        return (i5 == 1 ? 1 : 0) | (this.f1230i == 1 ? 2 : 0);
    }

    public Layout.Alignment m() {
        return this.f1236o;
    }

    public boolean n() {
        return this.f1238q == 1;
    }

    public b o() {
        return this.f1239r;
    }

    public boolean p() {
        return this.f1226e;
    }

    public boolean q() {
        return this.f1224c;
    }

    public boolean s() {
        return this.f1227f == 1;
    }

    public boolean t() {
        return this.f1228g == 1;
    }

    public g u(int i5) {
        this.f1225d = i5;
        this.f1226e = true;
        return this;
    }

    public g v(boolean z4) {
        this.f1229h = z4 ? 1 : 0;
        return this;
    }

    public g w(int i5) {
        this.f1223b = i5;
        this.f1224c = true;
        return this;
    }

    public g x(String str) {
        this.f1222a = str;
        return this;
    }

    public g y(float f5) {
        this.f1232k = f5;
        return this;
    }

    public g z(int i5) {
        this.f1231j = i5;
        return this;
    }
}
