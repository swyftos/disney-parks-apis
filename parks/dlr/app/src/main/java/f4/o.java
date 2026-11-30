package f4;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static int f11478g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f11480b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f11482d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<e4.e> f11479a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f11481c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<a> f11483e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11484f = -1;

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference<e4.e> f11485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f11486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f11487c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f11488d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f11489e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f11490f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f11491g;

        public a(e4.e eVar, b4.d dVar, int i6) {
            this.f11485a = new WeakReference<>(eVar);
            this.f11486b = dVar.y(eVar.Q);
            this.f11487c = dVar.y(eVar.R);
            this.f11488d = dVar.y(eVar.S);
            this.f11489e = dVar.y(eVar.T);
            this.f11490f = dVar.y(eVar.U);
            this.f11491g = i6;
        }
    }

    public o(int i6) {
        int i7 = f11478g;
        f11478g = i7 + 1;
        this.f11480b = i7;
        this.f11482d = i6;
    }

    private String e() {
        int i6 = this.f11482d;
        if (i6 == 0) {
            return "Horizontal";
        }
        if (i6 == 1) {
            return "Vertical";
        }
        return i6 == 2 ? "Both" : "Unknown";
    }

    private int j(b4.d dVar, ArrayList<e4.e> arrayList, int i6) {
        int iY;
        int iY2;
        e4.f fVar = (e4.f) arrayList.get(0).M();
        dVar.E();
        fVar.g(dVar, false);
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            arrayList.get(i7).g(dVar, false);
        }
        if (i6 == 0 && fVar.f11262g1 > 0) {
            e4.b.b(fVar, dVar, arrayList, 0);
        }
        if (i6 == 1 && fVar.f11263h1 > 0) {
            e4.b.b(fVar, dVar, arrayList, 1);
        }
        try {
            dVar.A();
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        this.f11483e = new ArrayList<>();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            this.f11483e.add(new a(arrayList.get(i8), dVar, i6));
        }
        if (i6 == 0) {
            iY = dVar.y(fVar.Q);
            iY2 = dVar.y(fVar.S);
            dVar.E();
        } else {
            iY = dVar.y(fVar.R);
            iY2 = dVar.y(fVar.T);
            dVar.E();
        }
        return iY2 - iY;
    }

    public boolean a(e4.e eVar) {
        if (this.f11479a.contains(eVar)) {
            return false;
        }
        this.f11479a.add(eVar);
        return true;
    }

    public void b(ArrayList<o> arrayList) {
        int size = this.f11479a.size();
        if (this.f11484f != -1 && size > 0) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                o oVar = arrayList.get(i6);
                if (this.f11484f == oVar.f11480b) {
                    g(this.f11482d, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.f11480b;
    }

    public int d() {
        return this.f11482d;
    }

    public int f(b4.d dVar, int i6) {
        if (this.f11479a.size() == 0) {
            return 0;
        }
        return j(dVar, this.f11479a, i6);
    }

    public void g(int i6, o oVar) {
        for (e4.e eVar : this.f11479a) {
            oVar.a(eVar);
            if (i6 == 0) {
                eVar.S0 = oVar.c();
            } else {
                eVar.T0 = oVar.c();
            }
        }
        this.f11484f = oVar.f11480b;
    }

    public void h(boolean z5) {
        this.f11481c = z5;
    }

    public void i(int i6) {
        this.f11482d = i6;
    }

    public String toString() {
        String str = e() + " [" + this.f11480b + "] <";
        Iterator<e4.e> it = this.f11479a.iterator();
        while (it.hasNext()) {
            str = str + " " + it.next().v();
        }
        return str + " >";
    }
}
