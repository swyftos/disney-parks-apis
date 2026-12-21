package Y;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: WidgetGroup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static int f13521g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f13523b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f13525d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<X.e> f13522a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f13524c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<a> f13526e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13527f = -1;

    /* JADX INFO: compiled from: WidgetGroup.java */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference<X.e> f13528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f13529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f13530c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f13531d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f13532e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f13533f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f13534g;

        public a(X.e eVar, U.d dVar, int i10) {
            this.f13528a = new WeakReference<>(eVar);
            this.f13529b = dVar.x(eVar.f12887O);
            this.f13530c = dVar.x(eVar.f12888P);
            this.f13531d = dVar.x(eVar.f12889Q);
            this.f13532e = dVar.x(eVar.f12890R);
            this.f13533f = dVar.x(eVar.f12891S);
            this.f13534g = i10;
        }
    }

    public o(int i10) {
        int i11 = f13521g;
        f13521g = i11 + 1;
        this.f13523b = i11;
        this.f13525d = i10;
    }

    private String e() {
        int i10 = this.f13525d;
        if (i10 == 0) {
            return "Horizontal";
        }
        if (i10 == 1) {
            return "Vertical";
        }
        return i10 == 2 ? "Both" : "Unknown";
    }

    private int j(U.d dVar, ArrayList<X.e> arrayList, int i10) {
        int iX;
        int iX2;
        X.f fVar = (X.f) arrayList.get(0).I();
        dVar.D();
        fVar.g(dVar, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList.get(i11).g(dVar, false);
        }
        if (i10 == 0 && fVar.f12968W0 > 0) {
            X.b.b(fVar, dVar, arrayList, 0);
        }
        if (i10 == 1 && fVar.f12969X0 > 0) {
            X.b.b(fVar, dVar, arrayList, 1);
        }
        try {
            dVar.z();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f13526e = new ArrayList<>();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            this.f13526e.add(new a(arrayList.get(i12), dVar, i10));
        }
        if (i10 == 0) {
            iX = dVar.x(fVar.f12887O);
            iX2 = dVar.x(fVar.f12889Q);
            dVar.D();
        } else {
            iX = dVar.x(fVar.f12888P);
            iX2 = dVar.x(fVar.f12890R);
            dVar.D();
        }
        return iX2 - iX;
    }

    public boolean a(X.e eVar) {
        if (this.f13522a.contains(eVar)) {
            return false;
        }
        this.f13522a.add(eVar);
        return true;
    }

    public void b(ArrayList<o> arrayList) {
        int size = this.f13522a.size();
        if (this.f13527f != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                o oVar = arrayList.get(i10);
                if (this.f13527f == oVar.f13523b) {
                    g(this.f13525d, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.f13523b;
    }

    public int d() {
        return this.f13525d;
    }

    public int f(U.d dVar, int i10) {
        if (this.f13522a.size() == 0) {
            return 0;
        }
        return j(dVar, this.f13522a, i10);
    }

    public void g(int i10, o oVar) {
        for (X.e eVar : this.f13522a) {
            oVar.a(eVar);
            if (i10 == 0) {
                eVar.f12880I0 = oVar.c();
            } else {
                eVar.f12882J0 = oVar.c();
            }
        }
        this.f13527f = oVar.f13523b;
    }

    public void h(boolean z10) {
        this.f13524c = z10;
    }

    public void i(int i10) {
        this.f13525d = i10;
    }

    public String toString() {
        String str = e() + " [" + this.f13523b + "] <";
        Iterator<X.e> it = this.f13522a.iterator();
        while (it.hasNext()) {
            str = str + " " + it.next().r();
        }
        return str + " >";
    }
}
