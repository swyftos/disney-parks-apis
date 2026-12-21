package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: compiled from: PagerSnapHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class u extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t f21865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private t f21866e;

    /* JADX INFO: compiled from: PagerSnapHelper.java */
    class a extends p {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.p, androidx.recyclerview.widget.RecyclerView.A
        protected void o(View view, RecyclerView.B b10, RecyclerView.A.a aVar) {
            u uVar = u.this;
            int[] iArrC = uVar.c(uVar.f21873a.getLayoutManager(), view);
            int i10 = iArrC[0];
            int i11 = iArrC[1];
            int iW = w(Math.max(Math.abs(i10), Math.abs(i11)));
            if (iW > 0) {
                aVar.d(i10, i11, iW, this.f21851j);
            }
        }

        @Override // androidx.recyclerview.widget.p
        protected float v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.p
        protected int x(int i10) {
            return Math.min(100, super.x(i10));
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
        int i10 = Integer.MAX_VALUE;
        for (int i11 = 0; i11 < iU; i11++) {
            View viewT = pVar.T(i11);
            int iAbs = Math.abs((tVar.g(viewT) + (tVar.e(viewT) / 2)) - iM);
            if (iAbs < i10) {
                view = viewT;
                i10 = iAbs;
            }
        }
        return view;
    }

    private t m(RecyclerView.p pVar) {
        t tVar = this.f21866e;
        if (tVar == null || tVar.f21862a != pVar) {
            this.f21866e = t.a(pVar);
        }
        return this.f21866e;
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
        t tVar = this.f21865d;
        if (tVar == null || tVar.f21862a != pVar) {
            this.f21865d = t.c(pVar);
        }
        return this.f21865d;
    }

    private boolean p(RecyclerView.p pVar, int i10, int i11) {
        if (pVar.v()) {
            return i10 > 0;
        }
        return i11 > 0;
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
            return new a(this.f21873a.getContext());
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
    public int g(RecyclerView.p pVar, int i10, int i11) {
        t tVarN;
        int iJ0 = pVar.j0();
        if (iJ0 == 0 || (tVarN = n(pVar)) == null) {
            return -1;
        }
        int iU = pVar.U();
        View view = null;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i14 = 0; i14 < iU; i14++) {
            View viewT = pVar.T(i14);
            if (viewT != null) {
                int iK = k(viewT, tVarN);
                if (iK <= 0 && iK > i13) {
                    view2 = viewT;
                    i13 = iK;
                }
                if (iK >= 0 && iK < i12) {
                    view = viewT;
                    i12 = iK;
                }
            }
        }
        boolean zP = p(pVar, i10, i11);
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
