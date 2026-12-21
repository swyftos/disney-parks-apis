package androidx.coordinatorlayout.widget;

import S.k;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p146l0.e;
import p146l0.f;

/* JADX INFO: compiled from: DirectedAcyclicGraph.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e<ArrayList<T>> f17701a = new f(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k<T, ArrayList<T>> f17702b = new k<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<T> f17703c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<T> f17704d = new HashSet<>();

    private void e(T t10, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t10)) {
            return;
        }
        if (hashSet.contains(t10)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t10);
        ArrayList<T> arrayList2 = this.f17702b.get(t10);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                e(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(t10);
        arrayList.add(t10);
    }

    private ArrayList<T> f() {
        ArrayList<T> arrayListB = this.f17701a.b();
        return arrayListB == null ? new ArrayList<>() : arrayListB;
    }

    private void k(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f17701a.a(arrayList);
    }

    public void a(T t10, T t11) {
        if (!this.f17702b.containsKey(t10) || !this.f17702b.containsKey(t11)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayListF = this.f17702b.get(t10);
        if (arrayListF == null) {
            arrayListF = f();
            this.f17702b.put(t10, arrayListF);
        }
        arrayListF.add(t11);
    }

    public void b(T t10) {
        if (this.f17702b.containsKey(t10)) {
            return;
        }
        this.f17702b.put(t10, null);
    }

    public void c() {
        int size = this.f17702b.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> arrayListJ = this.f17702b.j(i10);
            if (arrayListJ != null) {
                k(arrayListJ);
            }
        }
        this.f17702b.clear();
    }

    public boolean d(T t10) {
        return this.f17702b.containsKey(t10);
    }

    public List g(T t10) {
        return this.f17702b.get(t10);
    }

    public List<T> h(T t10) {
        int size = this.f17702b.getSize();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> arrayListJ = this.f17702b.j(i10);
            if (arrayListJ != null && arrayListJ.contains(t10)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f17702b.f(i10));
            }
        }
        return arrayList;
    }

    public ArrayList<T> i() {
        this.f17703c.clear();
        this.f17704d.clear();
        int size = this.f17702b.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            e(this.f17702b.f(i10), this.f17703c, this.f17704d);
        }
        return this.f17703c;
    }

    public boolean j(T t10) {
        int size = this.f17702b.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> arrayListJ = this.f17702b.j(i10);
            if (arrayListJ != null && arrayListJ.contains(t10)) {
                return true;
            }
        }
        return false;
    }
}
