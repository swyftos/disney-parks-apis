package Y;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: WidgetGroup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static int f5226g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f5228b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f5230d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<X.e> f5227a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f5229c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<a> f5231e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5232f = -1;

    /* JADX INFO: compiled from: WidgetGroup.java */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference<X.e> f5233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5236d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f5237e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f5238f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f5239g;

        public a(X.e eVar, U.d dVar, int i5) {
            this.f5233a = new WeakReference<>(eVar);
            this.f5234b = dVar.x(eVar.f4805O);
            this.f5235c = dVar.x(eVar.f4806P);
            this.f5236d = dVar.x(eVar.f4807Q);
            this.f5237e = dVar.x(eVar.f4808R);
            this.f5238f = dVar.x(eVar.f4809S);
            this.f5239g = i5;
        }
    }

    public o(int i5) {
        int i6 = f5226g;
        f5226g = i6 + 1;
        this.f5228b = i6;
        this.f5230d = i5;
    }

    private String e() {
        int i5 = this.f5230d;
        if (i5 == 0) {
            return "Horizontal";
        }
        if (i5 == 1) {
            return "Vertical";
        }
        return i5 == 2 ? "Both" : "Unknown";
    }

    private int j(U.d dVar, ArrayList<X.e> arrayList, int i5) {
        int iX;
        int iX2;
        X.f fVar = (X.f) arrayList.get(0).I();
        dVar.D();
        fVar.g(dVar, false);
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            arrayList.get(i6).g(dVar, false);
        }
        if (i5 == 0 && fVar.f4886W0 > 0) {
            X.b.b(fVar, dVar, arrayList, 0);
        }
        if (i5 == 1 && fVar.f4887X0 > 0) {
            X.b.b(fVar, dVar, arrayList, 1);
        }
        try {
            dVar.z();
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        this.f5231e = new ArrayList<>();
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            this.f5231e.add(new a(arrayList.get(i7), dVar, i5));
        }
        if (i5 == 0) {
            iX = dVar.x(fVar.f4805O);
            iX2 = dVar.x(fVar.f4807Q);
            dVar.D();
        } else {
            iX = dVar.x(fVar.f4806P);
            iX2 = dVar.x(fVar.f4808R);
            dVar.D();
        }
        return iX2 - iX;
    }

    public boolean a(X.e eVar) {
        if (this.f5227a.contains(eVar)) {
            return false;
        }
        this.f5227a.add(eVar);
        return true;
    }

    public void b(ArrayList<o> arrayList) {
        int size = this.f5227a.size();
        if (this.f5232f != -1 && size > 0) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                o oVar = arrayList.get(i5);
                if (this.f5232f == oVar.f5228b) {
                    g(this.f5230d, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.f5228b;
    }

    public int d() {
        return this.f5230d;
    }

    public int f(U.d dVar, int i5) {
        if (this.f5227a.size() == 0) {
            return 0;
        }
        return j(dVar, this.f5227a, i5);
    }

    public void g(int i5, o oVar) {
        for (X.e eVar : this.f5227a) {
            oVar.a(eVar);
            if (i5 == 0) {
                eVar.f4798I0 = oVar.c();
            } else {
                eVar.f4800J0 = oVar.c();
            }
        }
        this.f5232f = oVar.f5228b;
    }

    public void h(boolean z4) {
        this.f5229c = z4;
    }

    public void i(int i5) {
        this.f5230d = i5;
    }

    public String toString() {
        String str = e() + " [" + this.f5228b + "] <";
        Iterator<X.e> it = this.f5227a.iterator();
        while (it.hasNext()) {
            str = str + " " + it.next().r();
        }
        return str + " >";
    }
}
