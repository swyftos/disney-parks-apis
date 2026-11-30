package u80;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
class b {
    private final g adapter;
    private final c headerProvider;
    private final int marginTop;
    private View topView;
    private int topViewOffset;

    public b(g gVar, c cVar) {
        this(gVar, cVar, 0);
    }

    private Rect a(RecyclerView recyclerView, View view, View view2) {
        Rect rectB = a.b(view);
        int iMax = Math.max((view2.getTop() - view.getHeight()) - rectB.bottom, e(recyclerView) + rectB.top);
        int i = rectB.left;
        return new Rect(i, iMax, view.getWidth() + i, view.getHeight() + iMax);
    }

    private View b(RecyclerView recyclerView, View view) {
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            if (!g(recyclerView, childAt, view)) {
                return childAt;
            }
        }
        return null;
    }

    private int e(RecyclerView recyclerView) {
        View view = this.topView;
        int height = view != null ? (int) ((view.getHeight() + this.topView.getY()) - this.topViewOffset) : 0;
        if (recyclerView.getLayoutManager().getClipToPadding()) {
            height += recyclerView.getPaddingTop();
        }
        return Math.max(height, 0);
    }

    private boolean g(RecyclerView recyclerView, View view, View view2) {
        RecyclerView.r layoutParams = view.getLayoutParams();
        Rect rectB = a.b(view2);
        int iX0 = recyclerView.x0(view);
        return iX0 != -1 && this.headerProvider.a(recyclerView, iX0) == view2 && view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin <= (view2.getBottom() + rectB.bottom) + rectB.top;
    }

    private boolean h(RecyclerView recyclerView, View view) {
        int iX0;
        View viewB = b(recyclerView, view);
        if (viewB != null && (iX0 = recyclerView.x0(viewB)) != -1 && this.adapter.isHeader(iX0)) {
            RecyclerView.r layoutParams = viewB.getLayoutParams();
            Rect rectB = a.b(view);
            if (((view.getBottom() + rectB.bottom) + rectB.top) - this.adapter.getNextHeaderOffset() > (viewB.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - e(recyclerView)) {
                return true;
            }
        }
        return false;
    }

    private Rect i(RecyclerView recyclerView, Rect rect, View view, View view2) {
        Rect rect2 = new Rect(rect);
        rect2.top -= (((a.b(view).bottom + view.getHeight()) + e(recyclerView)) - view2.getTop()) - this.adapter.getNextHeaderOffset();
        return rect2;
    }

    public Rect c(RecyclerView recyclerView, View view, View view2, int i) {
        Rect rectA = a(recyclerView, view, view2);
        if (!h(recyclerView, view)) {
            this.headerProvider.c(i);
            return rectA;
        }
        View viewB = b(recyclerView, view);
        if (viewB == null) {
            return rectA;
        }
        this.headerProvider.d(i);
        return i(recyclerView, rectA, view, viewB);
    }

    public c d() {
        return this.headerProvider;
    }

    public boolean f(RecyclerView recyclerView, View view, int i) {
        Rect rectB = a.b(view);
        int top = view.getTop() - rectB.top;
        int bottom = view.getBottom() + rectB.bottom + rectB.top;
        int iE = e(recyclerView);
        if (bottom < iE || this.adapter.getHeaderType(i) == -1) {
            return false;
        }
        if (!this.adapter.isHeader(i) || top > iE) {
            return !this.adapter.isHeader(i) && top <= this.marginTop;
        }
        return true;
    }

    public b(g gVar, c cVar, int i) {
        this.adapter = gVar;
        this.headerProvider = cVar;
        this.marginTop = i;
    }
}
