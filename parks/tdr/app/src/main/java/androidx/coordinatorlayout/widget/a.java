package androidx.coordinatorlayout.widget;

import S.k;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p062m0.e;
import p062m0.f;

/* JADX INFO: compiled from: DirectedAcyclicGraph.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e<ArrayList<T>> f8349a = new f(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k<T, ArrayList<T>> f8350b = new k<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<T> f8351c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<T> f8352d = new HashSet<>();

    private void e(T t5, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t5)) {
            return;
        }
        if (hashSet.contains(t5)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t5);
        ArrayList<T> arrayList2 = this.f8350b.get(t5);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i5 = 0; i5 < size; i5++) {
                e(arrayList2.get(i5), arrayList, hashSet);
            }
        }
        hashSet.remove(t5);
        arrayList.add(t5);
    }

    private ArrayList<T> f() {
        ArrayList<T> arrayListB = this.f8349a.b();
        return arrayListB == null ? new ArrayList<>() : arrayListB;
    }

    private void k(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f8349a.a(arrayList);
    }

    public void a(T t5, T t6) {
        if (!this.f8350b.containsKey(t5) || !this.f8350b.containsKey(t6)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayListF = this.f8350b.get(t5);
        if (arrayListF == null) {
            arrayListF = f();
            this.f8350b.put(t5, arrayListF);
        }
        arrayListF.add(t6);
    }

    public void b(T t5) {
        if (this.f8350b.containsKey(t5)) {
            return;
        }
        this.f8350b.put(t5, null);
    }

    public void c() {
        int size = this.f8350b.getSize();
        for (int i5 = 0; i5 < size; i5++) {
            ArrayList<T> arrayListK = this.f8350b.k(i5);
            if (arrayListK != null) {
                k(arrayListK);
            }
        }
        this.f8350b.clear();
    }

    public boolean d(T t5) {
        return this.f8350b.containsKey(t5);
    }

    public List g(T t5) {
        return this.f8350b.get(t5);
    }

    public List<T> h(T t5) {
        int size = this.f8350b.getSize();
        ArrayList arrayList = null;
        for (int i5 = 0; i5 < size; i5++) {
            ArrayList<T> arrayListK = this.f8350b.k(i5);
            if (arrayListK != null && arrayListK.contains(t5)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f8350b.f(i5));
            }
        }
        return arrayList;
    }

    public ArrayList<T> i() {
        this.f8351c.clear();
        this.f8352d.clear();
        int size = this.f8350b.getSize();
        for (int i5 = 0; i5 < size; i5++) {
            e(this.f8350b.f(i5), this.f8351c, this.f8352d);
        }
        return this.f8351c;
    }

    public boolean j(T t5) {
        int size = this.f8350b.getSize();
        for (int i5 = 0; i5 < size; i5++) {
            ArrayList<T> arrayListK = this.f8350b.k(i5);
            if (arrayListK != null && arrayListK.contains(t5)) {
                return true;
            }
        }
        return false;
    }
}
