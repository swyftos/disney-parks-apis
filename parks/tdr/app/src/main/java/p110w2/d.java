package p110w2;

import java.util.List;
import java.util.Locale;
import p101u2.j;
import p101u2.k;
import p101u2.l;
import p106v2.g;

/* JADX INFO: compiled from: Layer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<p106v2.b> f21005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p072o2.d f21006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f21007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f21008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f21009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f21010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f21011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<g> f21012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l f21013i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f21014j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f21015k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f21016l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f21017m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final float f21018n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f21019o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f21020p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final j f21021q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final k f21022r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p101u2.b f21023s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List<B2.a<Float>> f21024t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final b f21025u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f21026v;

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

    public d(List<p106v2.b> list, p072o2.d dVar, String str, long j5, a aVar, long j6, String str2, List<g> list2, l lVar, int i5, int i6, int i7, float f5, float f6, int i8, int i9, j jVar, k kVar, List<B2.a<Float>> list3, b bVar, p101u2.b bVar2, boolean z4) {
        this.f21005a = list;
        this.f21006b = dVar;
        this.f21007c = str;
        this.f21008d = j5;
        this.f21009e = aVar;
        this.f21010f = j6;
        this.f21011g = str2;
        this.f21012h = list2;
        this.f21013i = lVar;
        this.f21014j = i5;
        this.f21015k = i6;
        this.f21016l = i7;
        this.f21017m = f5;
        this.f21018n = f6;
        this.f21019o = i8;
        this.f21020p = i9;
        this.f21021q = jVar;
        this.f21022r = kVar;
        this.f21024t = list3;
        this.f21025u = bVar;
        this.f21023s = bVar2;
        this.f21026v = z4;
    }

    p072o2.d a() {
        return this.f21006b;
    }

    public long b() {
        return this.f21008d;
    }

    List<B2.a<Float>> c() {
        return this.f21024t;
    }

    public a d() {
        return this.f21009e;
    }

    List<g> e() {
        return this.f21012h;
    }

    b f() {
        return this.f21025u;
    }

    String g() {
        return this.f21007c;
    }

    long h() {
        return this.f21010f;
    }

    int i() {
        return this.f21020p;
    }

    int j() {
        return this.f21019o;
    }

    String k() {
        return this.f21011g;
    }

    List<p106v2.b> l() {
        return this.f21005a;
    }

    int m() {
        return this.f21016l;
    }

    int n() {
        return this.f21015k;
    }

    int o() {
        return this.f21014j;
    }

    float p() {
        return this.f21018n / this.f21006b.e();
    }

    j q() {
        return this.f21021q;
    }

    k r() {
        return this.f21022r;
    }

    p101u2.b s() {
        return this.f21023s;
    }

    float t() {
        return this.f21017m;
    }

    public String toString() {
        return w("");
    }

    l u() {
        return this.f21013i;
    }

    public boolean v() {
        return this.f21026v;
    }

    public String w(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(g());
        sb.append("\n");
        d dVarT = this.f21006b.t(h());
        if (dVarT != null) {
            sb.append("\t\tParents: ");
            sb.append(dVarT.g());
            d dVarT2 = this.f21006b.t(dVarT.h());
            while (dVarT2 != null) {
                sb.append("->");
                sb.append(dVarT2.g());
                dVarT2 = this.f21006b.t(dVarT2.h());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!e().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(e().size());
            sb.append("\n");
        }
        if (o() != 0 && n() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(o()), Integer.valueOf(n()), Integer.valueOf(m())));
        }
        if (!this.f21005a.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (p106v2.b bVar : this.f21005a) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(bVar);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
