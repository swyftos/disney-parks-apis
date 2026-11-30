package le;

import be.j;
import java.util.List;
import java.util.Locale;
import je.k;
import je.n;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class e {
    private final List<ke.c> a;
    private final j b;
    private final String c;
    private final long d;
    private final a e;
    private final long f;
    private final String g;
    private final List<ke.i> h;
    private final n i;
    private final int j;
    private final int k;
    private final int l;
    private final float m;
    private final float n;
    private final float o;
    private final float p;
    private final je.j q;
    private final k r;
    private final je.b s;
    private final List<qe.a<Float>> t;
    private final b u;
    private final boolean v;
    private final ke.a w;
    private final ne.j x;
    private final ke.h y;

    public enum a {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum b {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public e(List<ke.c> list, j jVar, String str, long j, a aVar, long j2, String str2, List<ke.i> list2, n nVar, int i, int i2, int i3, float f, float f2, float f3, float f4, je.j jVar2, k kVar, List<qe.a<Float>> list3, b bVar, je.b bVar2, boolean z, ke.a aVar2, ne.j jVar3, ke.h hVar) {
        this.a = list;
        this.b = jVar;
        this.c = str;
        this.d = j;
        this.e = aVar;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = nVar;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = f;
        this.n = f2;
        this.o = f3;
        this.p = f4;
        this.q = jVar2;
        this.r = kVar;
        this.t = list3;
        this.u = bVar;
        this.s = bVar2;
        this.v = z;
        this.w = aVar2;
        this.x = jVar3;
        this.y = hVar;
    }

    public ke.h a() {
        return this.y;
    }

    public ke.a b() {
        return this.w;
    }

    j c() {
        return this.b;
    }

    public ne.j d() {
        return this.x;
    }

    public long e() {
        return this.d;
    }

    List<qe.a<Float>> f() {
        return this.t;
    }

    public a g() {
        return this.e;
    }

    List<ke.i> h() {
        return this.h;
    }

    b i() {
        return this.u;
    }

    public String j() {
        return this.c;
    }

    long k() {
        return this.f;
    }

    float l() {
        return this.p;
    }

    float m() {
        return this.o;
    }

    public String n() {
        return this.g;
    }

    List<ke.c> o() {
        return this.a;
    }

    int p() {
        return this.l;
    }

    int q() {
        return this.k;
    }

    int r() {
        return this.j;
    }

    float s() {
        return this.n / this.b.e();
    }

    je.j t() {
        return this.q;
    }

    public String toString() {
        return z("");
    }

    k u() {
        return this.r;
    }

    je.b v() {
        return this.s;
    }

    float w() {
        return this.m;
    }

    n x() {
        return this.i;
    }

    public boolean y() {
        return this.v;
    }

    public String z(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(j());
        sb2.append("\n");
        e eVarV = this.b.v(k());
        if (eVarV != null) {
            sb2.append("\t\tParents: ");
            sb2.append(eVarV.j());
            e eVarV2 = this.b.v(eVarV.k());
            while (eVarV2 != null) {
                sb2.append("->");
                sb2.append(eVarV2.j());
                eVarV2 = this.b.v(eVarV2.k());
            }
            sb2.append(str);
            sb2.append("\n");
        }
        if (!h().isEmpty()) {
            sb2.append(str);
            sb2.append("\tMasks: ");
            sb2.append(h().size());
            sb2.append("\n");
        }
        if (r() != 0 && q() != 0) {
            sb2.append(str);
            sb2.append("\tBackground: ");
            sb2.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(r()), Integer.valueOf(q()), Integer.valueOf(p())));
        }
        if (!this.a.isEmpty()) {
            sb2.append(str);
            sb2.append("\tShapes:\n");
            for (ke.c cVar : this.a) {
                sb2.append(str);
                sb2.append("\t\t");
                sb2.append(cVar);
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }
}
