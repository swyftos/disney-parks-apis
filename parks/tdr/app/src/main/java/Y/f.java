package Y;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DependencyNode.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f5191d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f5193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5194g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f5188a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5189b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5190c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f5192e = a.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f5195h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f5196i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5197j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List<d> f5198k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    List<f> f5199l = new ArrayList();

    /* JADX INFO: compiled from: DependencyNode.java */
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
        this.f5191d = pVar;
    }

    @Override // Y.d
    public void a(d dVar) {
        Iterator<f> it = this.f5199l.iterator();
        while (it.hasNext()) {
            if (!it.next().f5197j) {
                return;
            }
        }
        this.f5190c = true;
        d dVar2 = this.f5188a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f5189b) {
            this.f5191d.a(this);
            return;
        }
        f fVar = null;
        int i5 = 0;
        for (f fVar2 : this.f5199l) {
            if (!(fVar2 instanceof g)) {
                i5++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i5 == 1 && fVar.f5197j) {
            g gVar = this.f5196i;
            if (gVar != null) {
                if (!gVar.f5197j) {
                    return;
                } else {
                    this.f5193f = this.f5195h * gVar.f5194g;
                }
            }
            d(fVar.f5194g + this.f5193f);
        }
        d dVar3 = this.f5188a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f5198k.add(dVar);
        if (this.f5197j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f5199l.clear();
        this.f5198k.clear();
        this.f5197j = false;
        this.f5194g = 0;
        this.f5190c = false;
        this.f5189b = false;
    }

    public void d(int i5) {
        if (this.f5197j) {
            return;
        }
        this.f5197j = true;
        this.f5194g = i5;
        for (d dVar : this.f5198k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5191d.f5242b.r());
        sb.append(":");
        sb.append(this.f5192e);
        sb.append("(");
        sb.append(this.f5197j ? Integer.valueOf(this.f5194g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f5199l.size());
        sb.append(":d=");
        sb.append(this.f5198k.size());
        sb.append(">");
        return sb.toString();
    }
}
