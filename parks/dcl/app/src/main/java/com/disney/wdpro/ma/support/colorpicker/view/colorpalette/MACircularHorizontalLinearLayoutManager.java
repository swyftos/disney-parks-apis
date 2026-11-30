package com.disney.wdpro.ma.support.colorpicker.view.colorpalette;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MACircularHorizontalLinearLayoutManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001J#\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\tJ#\u0010\u000e\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ#\u0010\u0012\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\tJ+\u0010\u0015\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MACircularHorizontalLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "", "distanceToScroll", "Landroidx/recyclerview/widget/RecyclerView$Recycler;", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "", "scrollAndRecycleViewsOutOfScreen", "(ILandroidx/recyclerview/widget/RecyclerView$Recycler;)V", "dx", "addItemViews", "Landroid/view/View;", "lastView", "addItemViewsAtTheEnd", "(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroid/view/View;)V", "firstView", "addItemViewsAtTheStart", "recycleViewsOutOfScreen", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "scrollHorizontallyBy", "(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I", "recyclerView", "position", "smoothScrollToPosition", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;I)V", "itemScrollWidth", "I", "ma-color-picker_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MACircularHorizontalLinearLayoutManager extends LinearLayoutManager {
    private final int itemScrollWidth;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int dx, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        int iAbs = Math.abs(dx / this.itemScrollWidth);
        int i2 = dx % this.itemScrollWidth;
        int i3 = 1;
        if (iAbs >= 1 && 1 <= iAbs) {
            while (true) {
                if (dx > 0) {
                    i = this.itemScrollWidth;
                } else {
                    i = -this.itemScrollWidth;
                }
                scrollAndRecycleViewsOutOfScreen(i, recycler);
                if (i3 == iAbs) {
                    break;
                }
                i3++;
            }
        }
        if (i2 != 0) {
            scrollAndRecycleViewsOutOfScreen(i2, recycler);
        }
        return dx;
    }

    private final void scrollAndRecycleViewsOutOfScreen(int distanceToScroll, RecyclerView.Recycler recycler) {
        addItemViews(distanceToScroll, recycler);
        offsetChildrenHorizontal(-distanceToScroll);
        recycleViewsOutOfScreen(distanceToScroll, recycler);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int position) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(state, "state");
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "recyclerView.context");
        MACenterSmoothScroller mACenterSmoothScroller = new MACenterSmoothScroller(context);
        mACenterSmoothScroller.setTargetPosition(position);
        startSmoothScroll(mACenterSmoothScroller);
    }

    private final void addItemViews(int dx, RecyclerView.Recycler recycler) {
        if (dx > 0) {
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt == null) {
                return;
            }
            addItemViewsAtTheEnd(recycler, childAt);
            return;
        }
        View childAt2 = getChildAt(0);
        if (childAt2 == null) {
            return;
        }
        addItemViewsAtTheStart(recycler, childAt2);
    }

    private final void addItemViewsAtTheEnd(RecyclerView.Recycler recycler, View lastView) {
        View viewForPosition;
        int position = getPosition(lastView);
        if (lastView.getRight() <= getWidth()) {
            if (position == getItemCount() - 1) {
                viewForPosition = recycler.getViewForPosition(0);
            } else {
                viewForPosition = recycler.getViewForPosition(position + 1);
            }
            View view = viewForPosition;
            Intrinsics.checkNotNullExpressionValue(view, "if (lastPos == itemCount…astPos + 1)\n            }");
            addView(view);
            measureChildWithMargins(view, 0, 0);
            int decoratedMeasuredWidth = getDecoratedMeasuredWidth(view);
            int decoratedMeasuredHeight = getDecoratedMeasuredHeight(view);
            int rightDecorationWidth = getRightDecorationWidth(view);
            layoutDecorated(view, lastView.getRight() + rightDecorationWidth, 0, lastView.getRight() + rightDecorationWidth + decoratedMeasuredWidth, decoratedMeasuredHeight);
        }
    }

    private final void addItemViewsAtTheStart(RecyclerView.Recycler recycler, View firstView) {
        View viewForPosition;
        int position = getPosition(firstView);
        if (firstView.getLeft() >= 0) {
            if (position == 0) {
                viewForPosition = recycler.getViewForPosition(getItemCount() - 1);
            } else {
                viewForPosition = recycler.getViewForPosition(position - 1);
            }
            View view = viewForPosition;
            Intrinsics.checkNotNullExpressionValue(view, "if (firstPos == 0) {\n   …rstPos - 1)\n            }");
            addView(view, 0);
            measureChildWithMargins(view, 0, 0);
            layoutDecorated(view, firstView.getLeft() - getDecoratedMeasuredWidth(view), 0, firstView.getLeft(), getDecoratedMeasuredHeight(view));
        }
    }

    private final void recycleViewsOutOfScreen(int dx, RecyclerView.Recycler recycler) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null) {
                if (dx > 0) {
                    if (childAt.getRight() < 0) {
                        removeAndRecycleView(childAt, recycler);
                    }
                } else if (childAt.getLeft() > getWidth()) {
                    removeAndRecycleView(childAt, recycler);
                }
            }
        }
    }
}
