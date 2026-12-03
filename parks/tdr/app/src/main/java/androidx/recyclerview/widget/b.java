package androidx.recyclerview.widget;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: AdapterListUpdateCallback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RecyclerView.h f12266a;

    public b(RecyclerView.h hVar) {
        this.f12266a = hVar;
    }

    @Override // androidx.recyclerview.widget.r
    public void a(int i5, int i6) {
        this.f12266a.notifyItemRangeInserted(i5, i6);
    }

    @Override // androidx.recyclerview.widget.r
    public void b(int i5, int i6) {
        this.f12266a.notifyItemRangeRemoved(i5, i6);
    }

    @Override // androidx.recyclerview.widget.r
    @SuppressLint({"UnknownNullness"})
    public void c(int i5, int i6, Object obj) {
        this.f12266a.notifyItemRangeChanged(i5, i6, obj);
    }

    @Override // androidx.recyclerview.widget.r
    public void d(int i5, int i6) {
        this.f12266a.notifyItemMoved(i5, i6);
    }
}
