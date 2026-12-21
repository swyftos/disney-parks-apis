package Y;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DependencyNode.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f13486d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f13488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13489g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f13483a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13484b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13485c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f13487e = a.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f13490h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f13491i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f13492j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List<d> f13493k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    List<f> f13494l = new ArrayList();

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
        this.f13486d = pVar;
    }

    @Override // Y.d
    public void a(d dVar) {
        Iterator<f> it = this.f13494l.iterator();
        while (it.hasNext()) {
            if (!it.next().f13492j) {
                return;
            }
        }
        this.f13485c = true;
        d dVar2 = this.f13483a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f13484b) {
            this.f13486d.a(this);
            return;
        }
        f fVar = null;
        int i10 = 0;
        for (f fVar2 : this.f13494l) {
            if (!(fVar2 instanceof g)) {
                i10++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i10 == 1 && fVar.f13492j) {
            g gVar = this.f13491i;
            if (gVar != null) {
                if (!gVar.f13492j) {
                    return;
                } else {
                    this.f13488f = this.f13490h * gVar.f13489g;
                }
            }
            d(fVar.f13489g + this.f13488f);
        }
        d dVar3 = this.f13483a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f13493k.add(dVar);
        if (this.f13492j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f13494l.clear();
        this.f13493k.clear();
        this.f13492j = false;
        this.f13489g = 0;
        this.f13485c = false;
        this.f13484b = false;
    }

    public void d(int i10) {
        if (this.f13492j) {
            return;
        }
        this.f13492j = true;
        this.f13489g = i10;
        for (d dVar : this.f13493k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f13486d.f13537b.r());
        sb2.append(":");
        sb2.append(this.f13487e);
        sb2.append("(");
        sb2.append(this.f13492j ? Integer.valueOf(this.f13489g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f13494l.size());
        sb2.append(":d=");
        sb2.append(this.f13493k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
