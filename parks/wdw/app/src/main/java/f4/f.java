package f4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f11214d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f11216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11217g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f11211a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11212b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11213c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f11215e = a.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f11218h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f11219i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11220j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List<d> f11221k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    List<f> f11222l = new ArrayList();

    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public f(p pVar) {
        this.f11214d = pVar;
    }

    @Override // f4.d
    public void a(d dVar) {
        Iterator<f> it = this.f11222l.iterator();
        while (it.hasNext()) {
            if (!it.next().f11220j) {
                return;
            }
        }
        this.f11213c = true;
        d dVar2 = this.f11211a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f11212b) {
            this.f11214d.a(this);
            return;
        }
        f fVar = null;
        int i6 = 0;
        for (f fVar2 : this.f11222l) {
            if (!(fVar2 instanceof g)) {
                i6++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i6 == 1 && fVar.f11220j) {
            g gVar = this.f11219i;
            if (gVar != null) {
                if (!gVar.f11220j) {
                    return;
                } else {
                    this.f11216f = this.f11218h * gVar.f11217g;
                }
            }
            d(fVar.f11217g + this.f11216f);
        }
        d dVar3 = this.f11211a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f11221k.add(dVar);
        if (this.f11220j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f11222l.clear();
        this.f11221k.clear();
        this.f11220j = false;
        this.f11217g = 0;
        this.f11213c = false;
        this.f11212b = false;
    }

    public void d(int i6) {
        if (this.f11220j) {
            return;
        }
        this.f11220j = true;
        this.f11217g = i6;
        for (d dVar : this.f11221k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11214d.f11256b.v());
        sb.append(":");
        sb.append(this.f11215e);
        sb.append("(");
        sb.append(this.f11220j ? Integer.valueOf(this.f11217g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f11222l.size());
        sb.append(":d=");
        sb.append(this.f11221k.size());
        sb.append(">");
        return sb.toString();
    }
}
