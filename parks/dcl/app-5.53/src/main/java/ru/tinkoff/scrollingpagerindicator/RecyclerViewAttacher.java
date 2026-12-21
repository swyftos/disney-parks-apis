package ru.tinkoff.scrollingpagerindicator;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Api;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RecyclerViewAttacher implements ScrollingPagerIndicator.PagerAttacher<RecyclerView> {
    private RecyclerView.Adapter<?> attachedAdapter;
    private RecyclerView.AdapterDataObserver dataObserver;
    private ScrollingPagerIndicator indicator;
    private LinearLayoutManager layoutManager;
    private int measuredChildWidth;
    private RecyclerView recyclerView;
    private RecyclerView.OnScrollListener scrollListener;
    private final int currentPageLeftCornerX = 0;
    private final boolean centered = true;

    @Override // ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator.PagerAttacher
    public void attachToPager(final ScrollingPagerIndicator scrollingPagerIndicator, RecyclerView recyclerView) {
        if (!(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            throw new IllegalStateException("Only LinearLayoutManager is supported");
        }
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        this.layoutManager = layoutManager;
        if (layoutManager.getOrientation() != 0) {
            throw new IllegalStateException("Only HORIZONTAL orientation is supported");
        }
        this.recyclerView = recyclerView;
        this.attachedAdapter = recyclerView.getAdapter();
        this.indicator = scrollingPagerIndicator;
        RecyclerView.AdapterDataObserver adapterDataObserver = new RecyclerView.AdapterDataObserver() { // from class: ru.tinkoff.scrollingpagerindicator.RecyclerViewAttacher.1
            public void onChanged() {
                scrollingPagerIndicator.setDotCount(RecyclerViewAttacher.this.attachedAdapter.getItemCount());
                RecyclerViewAttacher.this.updateCurrentOffset();
            }

            public void onItemRangeChanged(int i, int i2) {
                onChanged();
            }

            public void onItemRangeChanged(int i, int i2, Object obj) {
                onChanged();
            }

            public void onItemRangeInserted(int i, int i2) {
                onChanged();
            }

            public void onItemRangeRemoved(int i, int i2) {
                onChanged();
            }

            public void onItemRangeMoved(int i, int i2, int i3) {
                onChanged();
            }
        };
        this.dataObserver = adapterDataObserver;
        this.attachedAdapter.registerAdapterDataObserver(adapterDataObserver);
        scrollingPagerIndicator.setDotCount(this.attachedAdapter.getItemCount());
        updateCurrentOffset();
        RecyclerView.OnScrollListener onScrollListener = new RecyclerView.OnScrollListener() { // from class: ru.tinkoff.scrollingpagerindicator.RecyclerViewAttacher.2
            public void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                int iFindCompletelyVisiblePosition;
                if (i == 0 && RecyclerViewAttacher.this.isInIdleState() && (iFindCompletelyVisiblePosition = RecyclerViewAttacher.this.findCompletelyVisiblePosition()) != -1) {
                    scrollingPagerIndicator.setDotCount(RecyclerViewAttacher.this.attachedAdapter.getItemCount());
                    if (iFindCompletelyVisiblePosition < RecyclerViewAttacher.this.attachedAdapter.getItemCount()) {
                        scrollingPagerIndicator.setCurrentPosition(iFindCompletelyVisiblePosition);
                    }
                }
            }

            public void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                RecyclerViewAttacher.this.updateCurrentOffset();
            }
        };
        this.scrollListener = onScrollListener;
        this.recyclerView.addOnScrollListener(onScrollListener);
    }

    @Override // ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator.PagerAttacher
    public void detachFromPager() {
        this.attachedAdapter.unregisterAdapterDataObserver(this.dataObserver);
        this.recyclerView.removeOnScrollListener(this.scrollListener);
        this.measuredChildWidth = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCurrentOffset() {
        int childAdapterPosition;
        View viewFindFirstVisibleView = findFirstVisibleView();
        if (viewFindFirstVisibleView == null || (childAdapterPosition = this.recyclerView.getChildAdapterPosition(viewFindFirstVisibleView)) == -1) {
            return;
        }
        int itemCount = this.attachedAdapter.getItemCount();
        if (childAdapterPosition >= itemCount && itemCount != 0) {
            childAdapterPosition %= itemCount;
        }
        float currentFrameLeft = (getCurrentFrameLeft() - viewFindFirstVisibleView.getX()) / viewFindFirstVisibleView.getMeasuredWidth();
        if (currentFrameLeft < 0.0f || currentFrameLeft > 1.0f || childAdapterPosition >= itemCount) {
            return;
        }
        this.indicator.onPageScrolled(childAdapterPosition, currentFrameLeft);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int findCompletelyVisiblePosition() {
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder;
        for (int i = 0; i < this.recyclerView.getChildCount(); i++) {
            View childAt = this.recyclerView.getChildAt(i);
            if (childAt.getX() >= getCurrentFrameLeft() && childAt.getX() + childAt.getMeasuredWidth() <= getCurrentFrameRight() && (viewHolderFindContainingViewHolder = this.recyclerView.findContainingViewHolder(childAt)) != null && viewHolderFindContainingViewHolder.getAdapterPosition() != -1) {
                return viewHolderFindContainingViewHolder.getAdapterPosition();
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isInIdleState() {
        return findCompletelyVisiblePosition() != -1;
    }

    private View findFirstVisibleView() {
        int childCount = this.layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int i = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.layoutManager.getChildAt(i2);
            int x = (int) childAt.getX();
            if (childAt.getMeasuredWidth() + x < i && childAt.getMeasuredWidth() + x > getCurrentFrameLeft()) {
                view = childAt;
                i = x;
            }
        }
        return view;
    }

    private float getCurrentFrameLeft() {
        if (this.centered) {
            return (this.recyclerView.getMeasuredWidth() - getChildWidth()) / 2.0f;
        }
        return this.currentPageLeftCornerX;
    }

    private float getCurrentFrameRight() {
        float measuredWidth;
        float childWidth;
        if (this.centered) {
            measuredWidth = (this.recyclerView.getMeasuredWidth() - getChildWidth()) / 2.0f;
            childWidth = getChildWidth();
        } else {
            measuredWidth = this.currentPageLeftCornerX;
            childWidth = getChildWidth();
        }
        return measuredWidth + childWidth;
    }

    private float getChildWidth() {
        if (this.measuredChildWidth == 0) {
            for (int i = 0; i < this.recyclerView.getChildCount(); i++) {
                View childAt = this.recyclerView.getChildAt(i);
                if (childAt.getMeasuredWidth() != 0) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    this.measuredChildWidth = measuredWidth;
                    return measuredWidth;
                }
            }
        }
        return this.measuredChildWidth;
    }
}
