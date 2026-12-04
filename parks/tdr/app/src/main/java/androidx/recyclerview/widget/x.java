package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: compiled from: SimpleItemAnimator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class x extends RecyclerView.m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f12520g = true;

    @SuppressLint({"UnknownNullness"})
    public abstract boolean A(RecyclerView.F f5);

    @SuppressLint({"UnknownNullness"})
    public final void B(RecyclerView.F f5) {
        J(f5);
        h(f5);
    }

    @SuppressLint({"UnknownNullness"})
    public final void C(RecyclerView.F f5) {
        K(f5);
    }

    @SuppressLint({"UnknownNullness"})
    public final void D(RecyclerView.F f5, boolean z4) {
        L(f5, z4);
        h(f5);
    }

    @SuppressLint({"UnknownNullness"})
    public final void E(RecyclerView.F f5, boolean z4) {
        M(f5, z4);
    }

    @SuppressLint({"UnknownNullness"})
    public final void F(RecyclerView.F f5) {
        N(f5);
        h(f5);
    }

    @SuppressLint({"UnknownNullness"})
    public final void G(RecyclerView.F f5) {
        O(f5);
    }

    @SuppressLint({"UnknownNullness"})
    public final void H(RecyclerView.F f5) {
        P(f5);
        h(f5);
    }

    @SuppressLint({"UnknownNullness"})
    public final void I(RecyclerView.F f5) {
        Q(f5);
    }

    public void R(boolean z4) {
        this.f12520g = z4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean a(RecyclerView.F f5, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i5;
        int i6;
        return (cVar == null || ((i5 = cVar.f12148a) == (i6 = cVar2.f12148a) && cVar.f12149b == cVar2.f12149b)) ? x(f5) : z(f5, i5, cVar.f12149b, i6, cVar2.f12149b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean b(RecyclerView.F f5, RecyclerView.F f6, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i5;
        int i6;
        int i7 = cVar.f12148a;
        int i8 = cVar.f12149b;
        if (f6.shouldIgnore()) {
            int i9 = cVar.f12148a;
            i6 = cVar.f12149b;
            i5 = i9;
        } else {
            i5 = cVar2.f12148a;
            i6 = cVar2.f12149b;
        }
        return y(f5, f6, i7, i8, i5, i6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean c(RecyclerView.F f5, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i5 = cVar.f12148a;
        int i6 = cVar.f12149b;
        View view = f5.itemView;
        int left = cVar2 == null ? view.getLeft() : cVar2.f12148a;
        int top = cVar2 == null ? view.getTop() : cVar2.f12149b;
        if (f5.isRemoved() || (i5 == left && i6 == top)) {
            return A(f5);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return z(f5, i5, i6, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean d(RecyclerView.F f5, RecyclerView.m.c cVar, RecyclerView.m.c cVar2) {
        int i5 = cVar.f12148a;
        int i6 = cVar2.f12148a;
        if (i5 != i6 || cVar.f12149b != cVar2.f12149b) {
            return z(f5, i5, cVar.f12149b, i6, cVar2.f12149b);
        }
        F(f5);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean f(RecyclerView.F f5) {
        return !this.f12520g || f5.isInvalid();
    }

    @SuppressLint({"UnknownNullness"})
    public abstract boolean x(RecyclerView.F f5);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean y(RecyclerView.F f5, RecyclerView.F f6, int i5, int i6, int i7, int i8);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean z(RecyclerView.F f5, int i5, int i6, int i7, int i8);

    @SuppressLint({"UnknownNullness"})
    public void J(RecyclerView.F f5) {
    }

    @SuppressLint({"UnknownNullness"})
    public void K(RecyclerView.F f5) {
    }

    @SuppressLint({"UnknownNullness"})
    public void N(RecyclerView.F f5) {
    }

    @SuppressLint({"UnknownNullness"})
    public void O(RecyclerView.F f5) {
    }

    @SuppressLint({"UnknownNullness"})
    public void P(RecyclerView.F f5) {
    }

    @SuppressLint({"UnknownNullness"})
    public void Q(RecyclerView.F f5) {
    }

    @SuppressLint({"UnknownNullness"})
    public void L(RecyclerView.F f5, boolean z4) {
    }

    @SuppressLint({"UnknownNullness"})
    public void M(RecyclerView.F f5, boolean z4) {
    }
}
