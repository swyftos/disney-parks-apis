package androidx.coordinatorlayout.widget;

import androidx.collection.l1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import t4.g;
import t4.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<ArrayList<T>> f7197a = new h(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l1<T, ArrayList<T>> f7198b = new l1<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<T> f7199c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<T> f7200d = new HashSet<>();

    private void e(T t6, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t6)) {
            return;
        }
        if (hashSet.contains(t6)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t6);
        ArrayList<T> arrayList2 = this.f7198b.get(t6);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                e(arrayList2.get(i6), arrayList, hashSet);
            }
        }
        hashSet.remove(t6);
        arrayList.add(t6);
    }

    private ArrayList<T> f() {
        ArrayList<T> arrayListA = this.f7197a.a();
        return arrayListA == null ? new ArrayList<>() : arrayListA;
    }

    private void k(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f7197a.b(arrayList);
    }

    public void a(T t6, T t7) {
        if (!this.f7198b.containsKey(t6) || !this.f7198b.containsKey(t7)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayListF = this.f7198b.get(t6);
        if (arrayListF == null) {
            arrayListF = f();
            this.f7198b.put(t6, arrayListF);
        }
        arrayListF.add(t7);
    }

    public void b(T t6) {
        if (this.f7198b.containsKey(t6)) {
            return;
        }
        this.f7198b.put(t6, null);
    }

    public void c() {
        int size = this.f7198b.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            ArrayList<T> arrayListM = this.f7198b.m(i6);
            if (arrayListM != null) {
                k(arrayListM);
            }
        }
        this.f7198b.clear();
    }

    public boolean d(T t6) {
        return this.f7198b.containsKey(t6);
    }

    public List g(T t6) {
        return this.f7198b.get(t6);
    }

    public List<T> h(T t6) {
        int size = this.f7198b.getSize();
        ArrayList arrayList = null;
        for (int i6 = 0; i6 < size; i6++) {
            ArrayList<T> arrayListM = this.f7198b.m(i6);
            if (arrayListM != null && arrayListM.contains(t6)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f7198b.i(i6));
            }
        }
        return arrayList;
    }

    public ArrayList<T> i() {
        this.f7199c.clear();
        this.f7200d.clear();
        int size = this.f7198b.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            e(this.f7198b.i(i6), this.f7199c, this.f7200d);
        }
        return this.f7199c;
    }

    public boolean j(T t6) {
        int size = this.f7198b.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            ArrayList<T> arrayListM = this.f7198b.m(i6);
            if (arrayListM != null && arrayListM.contains(t6)) {
                return true;
            }
        }
        return false;
    }
}
