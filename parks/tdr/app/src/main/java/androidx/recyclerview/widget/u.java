package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: compiled from: PagerSnapHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class u extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t f12513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private t f12514e;

    /* JADX INFO: compiled from: PagerSnapHelper.java */
    class a extends p {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.p, androidx.recyclerview.widget.RecyclerView.A
        protected void o(View view, RecyclerView.B b5, RecyclerView.A.a aVar) {
            u uVar = u.this;
            int[] iArrC = uVar.c(uVar.f12521a.getLayoutManager(), view);
            int i5 = iArrC[0];
            int i6 = iArrC[1];
            int iW = w(Math.max(Math.abs(i5), Math.abs(i6)));
            if (iW > 0) {
                aVar.d(i5, i6, iW, this.f12499j);
            }
        }

        @Override // androidx.recyclerview.widget.p
        protected float v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.p
        protected int x(int i5) {
            return Math.min(100, super.x(i5));
        }
    }

    private int k(View view, t tVar) {
        return (tVar.g(view) + (tVar.e(view) / 2)) - (tVar.m() + (tVar.n() / 2));
    }

    private View l(RecyclerView.p pVar, t tVar) {
        int iU = pVar.U();
        View view = null;
        if (iU == 0) {
            return null;
        }
        int iM = tVar.m() + (tVar.n() / 2);
        int i5 = Integer.MAX_VALUE;
        for (int i6 = 0; i6 < iU; i6++) {
            View viewT = pVar.T(i6);
            int iAbs = Math.abs((tVar.g(viewT) + (tVar.e(viewT) / 2)) - iM);
            if (iAbs < i5) {
                view = viewT;
                i5 = iAbs;
            }
        }
        return view;
    }

    private t m(RecyclerView.p pVar) {
        t tVar = this.f12514e;
        if (tVar == null || tVar.f12510a != pVar) {
            this.f12514e = t.a(pVar);
        }
        return this.f12514e;
    }

    private t n(RecyclerView.p pVar) {
        if (pVar.w()) {
            return o(pVar);
        }
        if (pVar.v()) {
            return m(pVar);
        }
        return null;
    }

    private t o(RecyclerView.p pVar) {
        t tVar = this.f12513d;
        if (tVar == null || tVar.f12510a != pVar) {
            this.f12513d = t.c(pVar);
        }
        return this.f12513d;
    }

    private boolean p(RecyclerView.p pVar, int i5, int i6) {
        if (pVar.v()) {
            return i5 > 0;
        }
        return i6 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean q(RecyclerView.p pVar) {
        PointF pointFA;
        int iJ0 = pVar.j0();
        if (!(pVar instanceof RecyclerView.A.b) || (pointFA = ((RecyclerView.A.b) pVar).a(iJ0 - 1)) == null) {
            return false;
        }
        return pointFA.x < 0.0f || pointFA.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.y
    public int[] c(RecyclerView.p pVar, View view) {
        int[] iArr = new int[2];
        if (pVar.v()) {
            iArr[0] = k(view, m(pVar));
        } else {
            iArr[0] = 0;
        }
        if (pVar.w()) {
            iArr[1] = k(view, o(pVar));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.y
    protected RecyclerView.A d(RecyclerView.p pVar) {
        if (pVar instanceof RecyclerView.A.b) {
            return new a(this.f12521a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.y
    @SuppressLint({"UnknownNullness"})
    public View f(RecyclerView.p pVar) {
        if (pVar.w()) {
            return l(pVar, o(pVar));
        }
        if (pVar.v()) {
            return l(pVar, m(pVar));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.y
    @SuppressLint({"UnknownNullness"})
    public int g(RecyclerView.p pVar, int i5, int i6) {
        t tVarN;
        int iJ0 = pVar.j0();
        if (iJ0 == 0 || (tVarN = n(pVar)) == null) {
            return -1;
        }
        int iU = pVar.U();
        View view = null;
        int i7 = Integer.MAX_VALUE;
        int i8 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i9 = 0; i9 < iU; i9++) {
            View viewT = pVar.T(i9);
            if (viewT != null) {
                int iK = k(viewT, tVarN);
                if (iK <= 0 && iK > i8) {
                    view2 = viewT;
                    i8 = iK;
                }
                if (iK >= 0 && iK < i7) {
                    view = viewT;
                    i7 = iK;
                }
            }
        }
        boolean zP = p(pVar, i5, i6);
        if (zP && view != null) {
            return pVar.o0(view);
        }
        if (!zP && view2 != null) {
            return pVar.o0(view2);
        }
        if (zP) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int iO0 = pVar.o0(view) + (q(pVar) == zP ? -1 : 1);
        if (iO0 < 0 || iO0 >= iJ0) {
            return -1;
        }
        return iO0;
    }
}
