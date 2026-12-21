package com.sothree.slidinguppanel;

import android.view.View;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class ScrollableViewHelper {
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:30:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x008e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    public int getScrollableViewScrollPosition(View view, boolean z) {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        int childLayoutPosition;
        int decoratedTop;
        if (view == null) {
            return 0;
        }
        if (view instanceof ScrollView) {
            if (z) {
                return view.getScrollY();
            }
            ScrollView scrollView = (ScrollView) view;
            return scrollView.getChildAt(0).getBottom() - (scrollView.getHeight() + scrollView.getScrollY());
        }
        if (!(view instanceof ListView)) {
            if (view instanceof RecyclerView) {
                recyclerView = (RecyclerView) view;
                if (recyclerView.getChildCount() > 0) {
                    layoutManager = recyclerView.getLayoutManager();
                    if (recyclerView.getAdapter() == null) {
                        return 0;
                    }
                    if (z) {
                        View childAt = recyclerView.getChildAt(0);
                        childLayoutPosition = recyclerView.getChildLayoutPosition(childAt) * layoutManager.getDecoratedMeasuredHeight(childAt);
                        decoratedTop = layoutManager.getDecoratedTop(childAt);
                    } else {
                        View childAt2 = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                        return (((recyclerView.getAdapter().getItemCount() - 1) * layoutManager.getDecoratedMeasuredHeight(childAt2)) + layoutManager.getDecoratedBottom(childAt2)) - recyclerView.getBottom();
                    }
                }
            }
            return 0;
        }
        ListView listView = (ListView) view;
        if (listView.getChildCount() > 0) {
            if (listView.getAdapter() == null) {
                return 0;
            }
            if (z) {
                View childAt3 = listView.getChildAt(0);
                childLayoutPosition = listView.getFirstVisiblePosition() * childAt3.getHeight();
                decoratedTop = childAt3.getTop();
            } else {
                View childAt4 = listView.getChildAt(listView.getChildCount() - 1);
                childLayoutPosition = (((listView.getAdapter().getCount() - listView.getLastVisiblePosition()) - 1) * childAt4.getHeight()) + childAt4.getBottom();
                decoratedTop = listView.getBottom();
            }
        } else {
            if (view instanceof RecyclerView) {
                recyclerView = (RecyclerView) view;
                if (recyclerView.getChildCount() > 0) {
                    layoutManager = recyclerView.getLayoutManager();
                    if (recyclerView.getAdapter() == null) {
                        return 0;
                    }
                    if (z) {
                        View childAt5 = recyclerView.getChildAt(0);
                        childLayoutPosition = recyclerView.getChildLayoutPosition(childAt5) * layoutManager.getDecoratedMeasuredHeight(childAt5);
                        decoratedTop = layoutManager.getDecoratedTop(childAt5);
                    } else {
                        View childAt6 = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                        return (((recyclerView.getAdapter().getItemCount() - 1) * layoutManager.getDecoratedMeasuredHeight(childAt6)) + layoutManager.getDecoratedBottom(childAt6)) - recyclerView.getBottom();
                    }
                }
            }
            return 0;
        }
        return childLayoutPosition - decoratedTop;
    }
}
