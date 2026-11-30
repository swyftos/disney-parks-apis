package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class o {
    int b;
    int c;
    int d;
    int e;
    boolean h;
    boolean i;
    boolean a = true;
    int f = 0;
    int g = 0;

    o() {
    }

    boolean a(RecyclerView.c0 c0Var) {
        int i = this.c;
        return i >= 0 && i < c0Var.b();
    }

    View b(RecyclerView.x xVar) {
        View viewP = xVar.p(this.c);
        this.c += this.d;
        return viewP;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.b + ", mCurrentPosition=" + this.c + ", mItemDirection=" + this.d + ", mLayoutDirection=" + this.e + ", mStartLine=" + this.f + ", mEndLine=" + this.g + '}';
    }
}
