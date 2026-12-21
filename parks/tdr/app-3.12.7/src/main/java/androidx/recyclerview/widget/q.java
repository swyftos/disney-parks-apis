package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView.F;
import java.util.List;

/* JADX INFO: compiled from: ListAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class q<T, VH extends RecyclerView.F> extends RecyclerView.h<VH> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final d<T> f21858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.b<T> f21859b;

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
        this.f21859b = aVar;
        d<T> dVar = new d<>(new b(this), new c.a(fVar).a());
        this.f21858a = dVar;
        dVar.a(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: getItemCount */
    public int getGlobalSize() {
        return this.f21858a.b().size();
    }

    public List<T> j() {
        return this.f21858a.b();
    }

    protected T k(int i10) {
        return this.f21858a.b().get(i10);
    }

    public void m(List<T> list) {
        this.f21858a.e(list);
    }

    public void n(List<T> list, Runnable runnable) {
        this.f21858a.f(list, runnable);
    }

    public void l(List<T> list, List<T> list2) {
    }
}
