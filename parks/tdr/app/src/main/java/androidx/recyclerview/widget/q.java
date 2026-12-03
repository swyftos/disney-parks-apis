package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView.F;
import java.util.List;

/* JADX INFO: compiled from: ListAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class q<T, VH extends RecyclerView.F> extends RecyclerView.h<VH> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final d<T> f12506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.b<T> f12507b;

    /* JADX INFO: compiled from: ListAdapter.java */
    class a implements d.b<T> {
        a() {
        }

        @Override // androidx.recyclerview.widget.d.b
        public void a(List<T> list, List<T> list2) {
            q.this.l(list, list2);
        }
    }

    protected q(h.f<T> fVar) {
        a aVar = new a();
        this.f12507b = aVar;
        d<T> dVar = new d<>(new b(this), new c.a(fVar).a());
        this.f12506a = dVar;
        dVar.a(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.f12506a.b().size();
    }

    public List<T> j() {
        return this.f12506a.b();
    }

    protected T k(int i5) {
        return this.f12506a.b().get(i5);
    }

    public void m(List<T> list) {
        this.f12506a.e(list);
    }

    public void n(List<T> list, Runnable runnable) {
        this.f12506a.f(list, runnable);
    }

    public void l(List<T> list, List<T> list2) {
    }
}
