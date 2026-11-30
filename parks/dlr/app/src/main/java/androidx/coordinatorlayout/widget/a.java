package androidx.coordinatorlayout.widget;

import androidx.collection.l1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import x4.g;
import x4.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<ArrayList<T>> f7265a = new h(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l1<T, ArrayList<T>> f7266b = new l1<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<T> f7267c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<T> f7268d = new HashSet<>();

    private void e(T t5, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t5)) {
            return;
        }
        if (hashSet.contains(t5)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t5);
        ArrayList<T> arrayList2 = this.f7266b.get(t5);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                e(arrayList2.get(i6), arrayList, hashSet);
            }
        }
        hashSet.remove(t5);
        arrayList.add(t5);
    }

    private ArrayList<T> f() {
        ArrayList<T> arrayListAcquire = this.f7265a.acquire();
        return arrayListAcquire == null ? new ArrayList<>() : arrayListAcquire;
    }

    private void k(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f7265a.a(arrayList);
    }

    public void a(T t5, T t6) {
        if (!this.f7266b.containsKey(t5) || !this.f7266b.containsKey(t6)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayListF = this.f7266b.get(t5);
        if (arrayListF == null) {
            arrayListF = f();
            this.f7266b.put(t5, arrayListF);
        }
        arrayListF.add(t6);
    }

    public void b(T t5) {
        if (this.f7266b.containsKey(t5)) {
            return;
        }
        this.f7266b.put(t5, null);
    }

    public void c() {
        int size = this.f7266b.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            ArrayList<T> arrayListM = this.f7266b.m(i6);
            if (arrayListM != null) {
                k(arrayListM);
            }
        }
        this.f7266b.clear();
    }

    public boolean d(T t5) {
        return this.f7266b.containsKey(t5);
    }

    public List g(T t5) {
        return this.f7266b.get(t5);
    }

    public List<T> h(T t5) {
        int size = this.f7266b.getSize();
        ArrayList arrayList = null;
        for (int i6 = 0; i6 < size; i6++) {
            ArrayList<T> arrayListM = this.f7266b.m(i6);
            if (arrayListM != null && arrayListM.contains(t5)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f7266b.i(i6));
            }
        }
        return arrayList;
    }

    public ArrayList<T> i() {
        this.f7267c.clear();
        this.f7268d.clear();
        int size = this.f7266b.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            e(this.f7266b.i(i6), this.f7267c, this.f7268d);
        }
        return this.f7267c;
    }

    public boolean j(T t5) {
        int size = this.f7266b.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            ArrayList<T> arrayListM = this.f7266b.m(i6);
            if (arrayListM != null && arrayListM.contains(t5)) {
                return true;
            }
        }
        return false;
    }
}
