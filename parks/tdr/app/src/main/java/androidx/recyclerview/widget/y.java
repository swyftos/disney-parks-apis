package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;

/* JADX INFO: compiled from: SnapHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class y extends RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    RecyclerView f12521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Scroller f12522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecyclerView.u f12523c = new a();

    /* JADX INFO: compiled from: SnapHelper.java */
    class a extends RecyclerView.u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f12524a = false;

        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void a(RecyclerView recyclerView, int i5) {
            super.a(recyclerView, i5);
            if (i5 == 0 && this.f12524a) {
                this.f12524a = false;
                y.this.j();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void b(RecyclerView recyclerView, int i5, int i6) {
            if (i5 == 0 && i6 == 0) {
                return;
            }
            this.f12524a = true;
        }
    }

    private void e() {
        this.f12521a.t1(this.f12523c);
        this.f12521a.setOnFlingListener(null);
    }

    private void h() throws IllegalStateException {
        if (this.f12521a.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f12521a.r(this.f12523c);
        this.f12521a.setOnFlingListener(this);
    }

    private boolean i(RecyclerView.p pVar, int i5, int i6) {
        RecyclerView.A aD;
        int iG;
        if (!(pVar instanceof RecyclerView.A.b) || (aD = d(pVar)) == null || (iG = g(pVar, i5, i6)) == -1) {
            return false;
        }
        aD.p(iG);
        pVar.S1(aD);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public boolean a(int i5, int i6) {
        RecyclerView.p layoutManager = this.f12521a.getLayoutManager();
        if (layoutManager == null || this.f12521a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f12521a.getMinFlingVelocity();
        return (Math.abs(i6) > minFlingVelocity || Math.abs(i5) > minFlingVelocity) && i(layoutManager, i5, i6);
    }

    public void b(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f12521a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            e();
        }
        this.f12521a = recyclerView;
        if (recyclerView != null) {
            h();
            this.f12522b = new Scroller(this.f12521a.getContext(), new DecelerateInterpolator());
            j();
        }
    }

    public abstract int[] c(RecyclerView.p pVar, View view);

    protected abstract RecyclerView.A d(RecyclerView.p pVar);

    @SuppressLint({"UnknownNullness"})
    public abstract View f(RecyclerView.p pVar);

    @SuppressLint({"UnknownNullness"})
    public abstract int g(RecyclerView.p pVar, int i5, int i6);

    void j() {
        RecyclerView.p layoutManager;
        View viewF;
        RecyclerView recyclerView = this.f12521a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewF = f(layoutManager)) == null) {
            return;
        }
        int[] iArrC = c(layoutManager, viewF);
        int i5 = iArrC[0];
        if (i5 == 0 && iArrC[1] == 0) {
            return;
        }
        this.f12521a.H1(i5, iArrC[1]);
    }
}
