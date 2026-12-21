package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: compiled from: SimpleItemAnimator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class x extends RecyclerView.m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f21872g = true;

    @SuppressLint({"UnknownNullness"})
    public abstract boolean A(RecyclerView.F f10);

    @SuppressLint({"UnknownNullness"})
    public final void B(RecyclerView.F f10) {
        J(f10);
        h(f10);
    }

    @SuppressLint({"UnknownNullness"})
    public final void C(RecyclerView.F f10) {
        K(f10);
    }

    @SuppressLint({"UnknownNullness"})
    public final void D(RecyclerView.F f10, boolean z10) {
        L(f10, z10);
        h(f10);
    }

    @SuppressLint({"UnknownNullness"})
    public final void E(RecyclerView.F f10, boolean z10) {
        M(f10, z10);
    }

    @SuppressLint({"UnknownNullness"})
    public final void F(RecyclerView.F f10) {
        N(f10);
        h(f10);
    }

    @SuppressLint({"UnknownNullness"})
    public final void G(RecyclerView.F f10) {
        O(f10);
    }

    @SuppressLint({"UnknownNullness"})
    public final void H(RecyclerView.F f10) {
        P(f10);
        h(f10);
    }

    @SuppressLint({"UnknownNullness"})
    public final void I(RecyclerView.F f10) {
        Q(f10);
    }

    public void R(boolean z10) {
        this.f21872g = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean a(RecyclerView.F f10, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i10;
        int i11;
        return (cVar == null || ((i10 = cVar.f21500a) == (i11 = cVar2.f21500a) && cVar.f21501b == cVar2.f21501b)) ? x(f10) : z(f10, i10, cVar.f21501b, i11, cVar2.f21501b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean b(RecyclerView.F f10, RecyclerView.F f11, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i10;
        int i11;
        int i12 = cVar.f21500a;
        int i13 = cVar.f21501b;
        if (f11.shouldIgnore()) {
            int i14 = cVar.f21500a;
            i11 = cVar.f21501b;
            i10 = i14;
        } else {
            i10 = cVar2.f21500a;
            i11 = cVar2.f21501b;
        }
        return y(f10, f11, i12, i13, i10, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean c(RecyclerView.F f10, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i10 = cVar.f21500a;
        int i11 = cVar.f21501b;
        View view = f10.itemView;
        int left = cVar2 == null ? view.getLeft() : cVar2.f21500a;
        int top = cVar2 == null ? view.getTop() : cVar2.f21501b;
        if (f10.isRemoved() || (i10 == left && i11 == top)) {
            return A(f10);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return z(f10, i10, i11, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean d(RecyclerView.F f10, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i10 = cVar.f21500a;
        int i11 = cVar2.f21500a;
        if (i10 != i11 || cVar.f21501b != cVar2.f21501b) {
            return z(f10, i10, cVar.f21501b, i11, cVar2.f21501b);
        }
        F(f10);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean f(RecyclerView.F f10) {
        return !this.f21872g || f10.isInvalid();
    }

    @SuppressLint({"UnknownNullness"})
    public abstract boolean x(RecyclerView.F f10);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean y(RecyclerView.F f10, RecyclerView.F f11, int i10, int i11, int i12, int i13);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean z(RecyclerView.F f10, int i10, int i11, int i12, int i13);

    @SuppressLint({"UnknownNullness"})
    public void J(RecyclerView.F f10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void K(RecyclerView.F f10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void N(RecyclerView.F f10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void O(RecyclerView.F f10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void P(RecyclerView.F f10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void Q(RecyclerView.F f10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void L(RecyclerView.F f10, boolean z10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void M(RecyclerView.F f10, boolean z10) {
    }
}
