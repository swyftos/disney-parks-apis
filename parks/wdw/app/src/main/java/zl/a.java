package zl;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.sticky_header.l;

/* JADX INFO: loaded from: classes33.dex */
class a {
    private final l adapter;
    private final yl.a dimensionCalculator;
    private final b headerProvider;
    private View topView;
    private int topViewOffset;

    public a(l lVar, b bVar, yl.a aVar) {
        this.adapter = lVar;
        this.headerProvider = bVar;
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
        if (recyclerView.getLayoutManager().getClipToPadding()) {
            height += recyclerView.getPaddingTop();
        }
        return Math.max(height, 0);
    }

    private boolean f(RecyclerView recyclerView, View view) {
        int childAdapterPosition;
        View viewB = b(recyclerView, view);
        if (viewB != null && (childAdapterPosition = recyclerView.getChildAdapterPosition(viewB)) != -1 && this.adapter.isHeader(childAdapterPosition)) {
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
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        return childAdapterPosition != -1 && this.headerProvider.a(recyclerView, childAdapterPosition) == view2 && view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin <= (view2.getBottom() + rectB.bottom) + rectB.top;
    }

    private Rect i(RecyclerView recyclerView, Rect rect, View view, View view2) {
        Rect rect2 = new Rect(rect);
        rect2.top -= (((this.dimensionCalculator.b(view).bottom + view.getHeight()) + d(recyclerView)) - view2.getTop()) - this.adapter.getNextHeaderOffset();
        return rect2;
    }

    public Rect c(RecyclerView recyclerView, View view, View view2, int i) {
        Rect rectA = a(recyclerView, view, view2);
        if (!f(recyclerView, view)) {
            this.headerProvider.b(i);
            return rectA;
        }
        View viewB = b(recyclerView, view);
        this.headerProvider.c(i);
        return i(recyclerView, rectA, view, viewB);
    }

    public boolean e(RecyclerView recyclerView, View view, int i) {
        int top = view.getTop();
        int bottom = view.getBottom() + this.dimensionCalculator.b(view).bottom;
        int iD = d(recyclerView);
        return bottom >= iD && top <= iD && this.adapter.getHeaderType(i) >= 0;
    }

    public void h(View view) {
        this.topView = view;
    }
}
