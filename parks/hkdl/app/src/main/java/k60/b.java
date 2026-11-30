package k60;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import u80.g;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
class b {
    private final g adapter;
    private final a dimensionCalculator;
    private final u80.c headerProvider;
    private View topView;
    private int topViewOffset;

    public b(g gVar, u80.c cVar, a aVar) {
        this.adapter = gVar;
        this.headerProvider = cVar;
        this.dimensionCalculator = aVar;
    }

    private Rect a(RecyclerView recyclerView, View view, View view2) {
        Rect rectB = this.dimensionCalculator.b(view);
        int left = view2.getLeft() + rectB.left;
        int iMax = Math.max((view2.getTop() - view.getHeight()) - rectB.bottom, d(recyclerView) + rectB.top);
        return new Rect(left, iMax, view.getWidth() + left, view.getHeight() + iMax);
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

    private int d(RecyclerView recyclerView) {
        View view = this.topView;
        int height = view != null ? (int) ((view.getHeight() + this.topView.getY()) - this.topViewOffset) : 0;
        RecyclerView.q layoutManager = recyclerView.getLayoutManager();
        Objects.requireNonNull(layoutManager);
        if (layoutManager.getClipToPadding()) {
            height += recyclerView.getPaddingTop();
        }
        return Math.max(height, 0);
    }

    private boolean f(RecyclerView recyclerView, View view) {
        int iX0;
        View viewB = b(recyclerView, view);
        if (viewB != null && (iX0 = recyclerView.x0(viewB)) != -1 && this.adapter.isHeader(iX0)) {
            RecyclerView.r layoutParams = viewB.getLayoutParams();
            Rect rectB = this.dimensionCalculator.b(view);
            if (((view.getBottom() + rectB.bottom) + rectB.top) - this.adapter.getNextHeaderOffset() > (viewB.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - d(recyclerView)) {
                return true;
            }
        }
        return false;
    }

    private boolean g(RecyclerView recyclerView, View view, View view2) {
        RecyclerView.r layoutParams = view.getLayoutParams();
        Rect rectB = this.dimensionCalculator.b(view2);
        int iX0 = recyclerView.x0(view);
        return iX0 != -1 && this.headerProvider.a(recyclerView, iX0) == view2 && view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin <= (view2.getBottom() + rectB.bottom) + rectB.top;
    }

    private Rect h(RecyclerView recyclerView, Rect rect, View view, View view2) {
        Rect rect2 = new Rect(rect);
        rect2.top -= (((this.dimensionCalculator.b(view).bottom + view.getHeight()) + d(recyclerView)) - view2.getTop()) - this.adapter.getNextHeaderOffset();
        return rect2;
    }

    public Rect c(RecyclerView recyclerView, View view, View view2, int i) {
        Rect rectA = a(recyclerView, view, view2);
        if (!f(recyclerView, view)) {
            this.headerProvider.c(i);
            return rectA;
        }
        View viewB = b(recyclerView, view);
        this.headerProvider.d(i);
        return h(recyclerView, rectA, view, viewB);
    }

    public boolean e(RecyclerView recyclerView, View view, int i) {
        int top = view.getTop();
        int bottom = view.getBottom() + this.dimensionCalculator.b(view).bottom;
        int iD = d(recyclerView);
        return bottom >= iD && top <= iD && this.adapter.getHeaderType(i) >= 0;
    }
}
