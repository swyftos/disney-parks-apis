package p277v2;

import java.util.List;
import java.util.Locale;
import p251t2.j;
import p251t2.k;
import p251t2.l;
import p264u2.g;

/* JADX INFO: compiled from: Layer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<p264u2.b> f57235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p173n2.d f57236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f57237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f57238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f57239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f57240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f57241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<g> f57242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l f57243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f57244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f57245k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f57246l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f57247m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final float f57248n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f57249o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f57250p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final j f57251q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final k f57252r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p251t2.b f57253s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List<A2.a<Float>> f57254t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final b f57255u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f57256v;

    /* JADX INFO: compiled from: Layer.java */
    public enum a {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    /* JADX INFO: compiled from: Layer.java */
    public enum b {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public d(List<p264u2.b> list, p173n2.d dVar, String str, long j10, a aVar, long j11, String str2, List<g> list2, l lVar, int i10, int i11, int i12, float f10, float f11, int i13, int i14, j jVar, k kVar, List<A2.a<Float>> list3, b bVar, p251t2.b bVar2, boolean z10) {
        this.f57235a = list;
        this.f57236b = dVar;
        this.f57237c = str;
        this.f57238d = j10;
        this.f57239e = aVar;
        this.f57240f = j11;
        this.f57241g = str2;
        this.f57242h = list2;
        this.f57243i = lVar;
        this.f57244j = i10;
        this.f57245k = i11;
        this.f57246l = i12;
        this.f57247m = f10;
        this.f57248n = f11;
        this.f57249o = i13;
        this.f57250p = i14;
        this.f57251q = jVar;
        this.f57252r = kVar;
        this.f57254t = list3;
        this.f57255u = bVar;
        this.f57253s = bVar2;
        this.f57256v = z10;
    }

    p173n2.d a() {
        return this.f57236b;
    }

    public long b() {
        return this.f57238d;
    }

    List<A2.a<Float>> c() {
        return this.f57254t;
    }

    public a d() {
        return this.f57239e;
    }

    List<g> e() {
        return this.f57242h;
    }

    b f() {
        return this.f57255u;
    }

    String g() {
        return this.f57237c;
    }

    long h() {
        return this.f57240f;
    }

    int i() {
        return this.f57250p;
    }

    int j() {
        return this.f57249o;
    }

    String k() {
        return this.f57241g;
    }

    List<p264u2.b> l() {
        return this.f57235a;
    }

    int m() {
        return this.f57246l;
    }

    int n() {
        return this.f57245k;
    }

    int o() {
        return this.f57244j;
    }

    float p() {
        return this.f57248n / this.f57236b.e();
    }

    j q() {
        return this.f57251q;
    }

    k r() {
        return this.f57252r;
    }

    p251t2.b s() {
        return this.f57253s;
    }

    float t() {
        return this.f57247m;
    }

    public String toString() {
        return w("");
    }

    l u() {
        return this.f57243i;
    }

    public boolean v() {
        return this.f57256v;
    }

    public String w(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(g());
        sb2.append("\n");
        d dVarT = this.f57236b.t(h());
        if (dVarT != null) {
            sb2.append("\t\tParents: ");
            sb2.append(dVarT.g());
            d dVarT2 = this.f57236b.t(dVarT.h());
            while (dVarT2 != null) {
                sb2.append("->");
                sb2.append(dVarT2.g());
                dVarT2 = this.f57236b.t(dVarT2.h());
            }
            sb2.append(str);
            sb2.append("\n");
        }
        if (!e().isEmpty()) {
            sb2.append(str);
            sb2.append("\tMasks: ");
            sb2.append(e().size());
            sb2.append("\n");
        }
        if (o() != 0 && n() != 0) {
            sb2.append(str);
            sb2.append("\tBackground: ");
            sb2.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(o()), Integer.valueOf(n()), Integer.valueOf(m())));
        }
        if (!this.f57235a.isEmpty()) {
            sb2.append(str);
            sb2.append("\tShapes:\n");
            for (p264u2.b bVar : this.f57235a) {
                sb2.append(str);
                sb2.append("\t\t");
                sb2.append(bVar);
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }
}
