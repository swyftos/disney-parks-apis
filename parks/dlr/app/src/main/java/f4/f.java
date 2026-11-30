package f4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f11452d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f11454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11455g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f11449a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11450b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11451c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f11453e = a.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f11456h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f11457i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11458j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List<d> f11459k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    List<f> f11460l = new ArrayList();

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
        this.f11452d = pVar;
    }

    @Override // f4.d
    public void a(d dVar) {
        Iterator<f> it = this.f11460l.iterator();
        while (it.hasNext()) {
            if (!it.next().f11458j) {
                return;
            }
        }
        this.f11451c = true;
        d dVar2 = this.f11449a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f11450b) {
            this.f11452d.a(this);
            return;
        }
        f fVar = null;
        int i6 = 0;
        for (f fVar2 : this.f11460l) {
            if (!(fVar2 instanceof g)) {
                i6++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i6 == 1 && fVar.f11458j) {
            g gVar = this.f11457i;
            if (gVar != null) {
                if (!gVar.f11458j) {
                    return;
                } else {
                    this.f11454f = this.f11456h * gVar.f11455g;
                }
            }
            d(fVar.f11455g + this.f11454f);
        }
        d dVar3 = this.f11449a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f11459k.add(dVar);
        if (this.f11458j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f11460l.clear();
        this.f11459k.clear();
        this.f11458j = false;
        this.f11455g = 0;
        this.f11451c = false;
        this.f11450b = false;
    }

    public void d(int i6) {
        if (this.f11458j) {
            return;
        }
        this.f11458j = true;
        this.f11455g = i6;
        for (d dVar : this.f11459k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11452d.f11494b.v());
        sb.append(":");
        sb.append(this.f11453e);
        sb.append("(");
        sb.append(this.f11458j ? Integer.valueOf(this.f11455g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f11460l.size());
        sb.append(":d=");
        sb.append(this.f11459k.size());
        sb.append(">");
        return sb.toString();
    }
}
