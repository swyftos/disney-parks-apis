package b4;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static int f10005g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f10007b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f10009d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<a4.e> f10006a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f10008c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<a> f10010e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10011f = -1;

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference<a4.e> f10012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f10013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f10014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f10015d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f10016e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f10017f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f10018g;

        public a(a4.e eVar, x3.d dVar, int i6) {
            this.f10012a = new WeakReference<>(eVar);
            this.f10013b = dVar.y(eVar.Q);
            this.f10014c = dVar.y(eVar.R);
            this.f10015d = dVar.y(eVar.S);
            this.f10016e = dVar.y(eVar.T);
            this.f10017f = dVar.y(eVar.U);
            this.f10018g = i6;
        }
    }

    public o(int i6) {
        int i7 = f10005g;
        f10005g = i7 + 1;
        this.f10007b = i7;
        this.f10009d = i6;
    }

    private String e() {
        int i6 = this.f10009d;
        if (i6 == 0) {
            return "Horizontal";
        }
        if (i6 == 1) {
            return "Vertical";
        }
        return i6 == 2 ? "Both" : "Unknown";
    }

    private int j(x3.d dVar, ArrayList<a4.e> arrayList, int i6) {
        int iY;
        int iY2;
        a4.f fVar = (a4.f) arrayList.get(0).M();
        dVar.E();
        fVar.g(dVar, false);
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            arrayList.get(i7).g(dVar, false);
        }
        if (i6 == 0 && fVar.f480g1 > 0) {
            a4.b.b(fVar, dVar, arrayList, 0);
        }
        if (i6 == 1 && fVar.f481h1 > 0) {
            a4.b.b(fVar, dVar, arrayList, 1);
        }
        try {
            dVar.A();
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        this.f10010e = new ArrayList<>();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            this.f10010e.add(new a(arrayList.get(i8), dVar, i6));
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

    public boolean a(a4.e eVar) {
        if (this.f10006a.contains(eVar)) {
            return false;
        }
        this.f10006a.add(eVar);
        return true;
    }

    public void b(ArrayList<o> arrayList) {
        int size = this.f10006a.size();
        if (this.f10011f != -1 && size > 0) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                o oVar = arrayList.get(i6);
                if (this.f10011f == oVar.f10007b) {
                    g(this.f10009d, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.f10007b;
    }

    public int d() {
        return this.f10009d;
    }

    public int f(x3.d dVar, int i6) {
        if (this.f10006a.size() == 0) {
            return 0;
        }
        return j(dVar, this.f10006a, i6);
    }

    public void g(int i6, o oVar) {
        for (a4.e eVar : this.f10006a) {
            oVar.a(eVar);
            if (i6 == 0) {
                eVar.S0 = oVar.c();
            } else {
                eVar.T0 = oVar.c();
            }
        }
        this.f10011f = oVar.f10007b;
    }

    public void h(boolean z6) {
        this.f10008c = z6;
    }

    public void i(int i6) {
        this.f10009d = i6;
    }

    public String toString() {
        String str = e() + " [" + this.f10007b + "] <";
        Iterator<a4.e> it = this.f10006a.iterator();
        while (it.hasNext()) {
            str = str + " " + it.next().v();
        }
        return str + " >";
    }
}
