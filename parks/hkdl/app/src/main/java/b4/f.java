package b4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f9979d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f9981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9982g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f9976a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9977b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9978c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f9980e = a.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f9983h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f9984i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9985j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List<d> f9986k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    List<f> f9987l = new ArrayList();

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
        this.f9979d = pVar;
    }

    @Override // b4.d
    public void a(d dVar) {
        Iterator<f> it = this.f9987l.iterator();
        while (it.hasNext()) {
            if (!it.next().f9985j) {
                return;
            }
        }
        this.f9978c = true;
        d dVar2 = this.f9976a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f9977b) {
            this.f9979d.a(this);
            return;
        }
        f fVar = null;
        int i6 = 0;
        for (f fVar2 : this.f9987l) {
            if (!(fVar2 instanceof g)) {
                i6++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i6 == 1 && fVar.f9985j) {
            g gVar = this.f9984i;
            if (gVar != null) {
                if (!gVar.f9985j) {
                    return;
                } else {
                    this.f9981f = this.f9983h * gVar.f9982g;
                }
            }
            d(fVar.f9982g + this.f9981f);
        }
        d dVar3 = this.f9976a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f9986k.add(dVar);
        if (this.f9985j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f9987l.clear();
        this.f9986k.clear();
        this.f9985j = false;
        this.f9982g = 0;
        this.f9978c = false;
        this.f9977b = false;
    }

    public void d(int i6) {
        if (this.f9985j) {
            return;
        }
        this.f9985j = true;
        this.f9982g = i6;
        for (d dVar : this.f9986k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9979d.f10021b.v());
        sb.append(":");
        sb.append(this.f9980e);
        sb.append("(");
        sb.append(this.f9985j ? Integer.valueOf(this.f9982g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f9987l.size());
        sb.append(":d=");
        sb.append(this.f9986k.size());
        sb.append(">");
        return sb.toString();
    }
}
