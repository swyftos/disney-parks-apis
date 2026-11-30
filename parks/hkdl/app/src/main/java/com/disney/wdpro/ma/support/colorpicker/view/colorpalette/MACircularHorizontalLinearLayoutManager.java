package com.disney.wdpro.ma.support.colorpicker.view.colorpalette;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00042\n\u0010\u000b\u001a\u00060\tR\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\n\u0010\u000b\u001a\u00060\tR\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ#\u0010\u0013\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\tR\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\tR\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J#\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\n\u0010\u000b\u001a\u00060\tR\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u000eJ+\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\n\u0010\u000b\u001a\u00060\tR\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MACircularHorizontalLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", "context", MMEConstants.EMPTY, "itemScrollWidth", "<init>", "(Landroid/content/Context;I)V", "distanceToScroll", "Landroidx/recyclerview/widget/RecyclerView$x;", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", MMEConstants.EMPTY, "scrollAndRecycleViewsOutOfScreen", "(ILandroidx/recyclerview/widget/RecyclerView$x;)V", "dx", "addItemViews", "Landroid/view/View;", "lastView", "addItemViewsAtTheEnd", "(Landroidx/recyclerview/widget/RecyclerView$x;Landroid/view/View;)V", "firstView", "addItemViewsAtTheStart", "recycleViewsOutOfScreen", "Landroidx/recyclerview/widget/RecyclerView$b0;", "state", "scrollHorizontallyBy", "(ILandroidx/recyclerview/widget/RecyclerView$x;Landroidx/recyclerview/widget/RecyclerView$b0;)I", "recyclerView", "position", "smoothScrollToPosition", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$b0;I)V", "I", "ma-color-picker_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MACircularHorizontalLinearLayoutManager extends LinearLayoutManager {
    private final int itemScrollWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MACircularHorizontalLinearLayoutManager(Context context, int i) {
        super(context, 0, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.itemScrollWidth = i;
    }

    private final void addItemViews(int dx, RecyclerView.x recycler) {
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

    private final void addItemViewsAtTheEnd(RecyclerView.x recycler, View lastView) {
        int position = getPosition(lastView);
        if (lastView.getRight() <= getWidth()) {
            View viewP = position == getItemCount() + (-1) ? recycler.p(0) : recycler.p(position + 1);
            Intrinsics.checkNotNull(viewP);
            addView(viewP);
            measureChildWithMargins(viewP, 0, 0);
            int decoratedMeasuredWidth = getDecoratedMeasuredWidth(viewP);
            int decoratedMeasuredHeight = getDecoratedMeasuredHeight(viewP);
            int rightDecorationWidth = getRightDecorationWidth(viewP);
            layoutDecorated(viewP, lastView.getRight() + rightDecorationWidth, 0, lastView.getRight() + rightDecorationWidth + decoratedMeasuredWidth, decoratedMeasuredHeight);
        }
    }

    private final void addItemViewsAtTheStart(RecyclerView.x recycler, View firstView) {
        int position = getPosition(firstView);
        if (firstView.getLeft() >= 0) {
            View viewP = position == 0 ? recycler.p(getItemCount() - 1) : recycler.p(position - 1);
            Intrinsics.checkNotNull(viewP);
            addView(viewP, 0);
            measureChildWithMargins(viewP, 0, 0);
            layoutDecorated(viewP, firstView.getLeft() - getDecoratedMeasuredWidth(viewP), 0, firstView.getLeft(), getDecoratedMeasuredHeight(viewP));
        }
    }

    private final void recycleViewsOutOfScreen(int dx, RecyclerView.x recycler) {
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

    private final void scrollAndRecycleViewsOutOfScreen(int distanceToScroll, RecyclerView.x recycler) {
        addItemViews(distanceToScroll, recycler);
        offsetChildrenHorizontal(-distanceToScroll);
        recycleViewsOutOfScreen(distanceToScroll, recycler);
    }

    public int scrollHorizontallyBy(int dx, RecyclerView.x recycler, RecyclerView.b0 state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        int iAbs = Math.abs(dx / this.itemScrollWidth);
        int i = dx % this.itemScrollWidth;
        int i2 = 1;
        if (iAbs >= 1 && 1 <= iAbs) {
            while (true) {
                scrollAndRecycleViewsOutOfScreen(dx > 0 ? this.itemScrollWidth : -this.itemScrollWidth, recycler);
                if (i2 == iAbs) {
                    break;
                }
                i2++;
            }
        }
        if (i != 0) {
            scrollAndRecycleViewsOutOfScreen(i, recycler);
        }
        return dx;
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.b0 state, int position) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(state, "state");
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MACenterSmoothScroller mACenterSmoothScroller = new MACenterSmoothScroller(context);
        mACenterSmoothScroller.setTargetPosition(position);
        startSmoothScroll(mACenterSmoothScroller);
    }
}
