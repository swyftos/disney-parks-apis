package com.disney.wdpro.support.sticky_header;

import android.graphics.Canvas;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dlog.DLog;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class PinnedHeaderItemDecoration extends RecyclerView.ItemDecoration {
    private RecyclerView.Adapter mAdapter;
    private PinnedHeaderAdapter mPinnedHeaderAdapter;
    private View mPinnedHeaderView;
    private int mStickyHeaderHeight;
    private int mHeaderPosition = -1;
    private final SparseBooleanArray mPinnedViewTypes = new SparseBooleanArray();

    public interface PinnedHeaderAdapter {
        boolean isPinnedViewType(int viewType);
    }

    public PinnedHeaderItemDecoration() {
    }

    public PinnedHeaderItemDecoration(PinnedHeaderAdapter mPinnedHeaderAdapter) {
        this.mPinnedHeaderAdapter = mPinnedHeaderAdapter;
    }

    public void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        createPinnedHeader(parent);
    }

    public void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
        super.onDrawOver(c, parent, state);
        if (this.mPinnedHeaderView != null) {
            int top = 0;
            View childAt = parent.getChildAt(0);
            if (childAt == null || parent.getChildAdapterPosition(childAt) == -1) {
                return;
            }
            int iFindFirstHeaderPosition = findFirstHeaderPosition();
            fixLayoutSize(parent, this.mPinnedHeaderView);
            View childInContact = getChildInContact(parent, this.mPinnedHeaderView.getBottom(), iFindFirstHeaderPosition);
            if (childInContact != null && isHeaderView(parent, childInContact)) {
                top = childInContact.getTop() - this.mPinnedHeaderView.getHeight();
            }
            drawHeader(c, this.mPinnedHeaderView, top);
        }
    }

    private void drawHeader(Canvas c, View currentHeader, int nextHeaderPos) {
        c.save();
        c.translate(0.0f, nextHeaderPos);
        currentHeader.draw(c);
        c.restore();
    }

    private PinnedHeaderAdapter getPinnedHeaderAdapter() {
        PinnedHeaderAdapter pinnedHeaderAdapter = this.mPinnedHeaderAdapter;
        if (pinnedHeaderAdapter != null) {
            return pinnedHeaderAdapter;
        }
        PinnedHeaderAdapter pinnedHeaderAdapter2 = this.mAdapter;
        if (pinnedHeaderAdapter2 instanceof PinnedHeaderAdapter) {
            return pinnedHeaderAdapter2;
        }
        return null;
    }

    private View getChildInContact(RecyclerView parent, int contactPoint, int currentHeaderPos) {
        int bottom;
        int i = 0;
        while (i < parent.getChildCount()) {
            View childAt = parent.getChildAt(i);
            int height = (currentHeaderPos == i || !isHeaderView(parent, childAt)) ? 0 : this.mStickyHeaderHeight - childAt.getHeight();
            if (childAt.getTop() > 0) {
                bottom = childAt.getBottom() + height;
            } else {
                bottom = childAt.getBottom();
            }
            if (bottom > contactPoint && childAt.getTop() <= contactPoint) {
                return childAt;
            }
            i++;
        }
        return null;
    }

    private void fixLayoutSize(ViewGroup parent, View view) {
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(parent.getWidth(), 1073741824), parent.getPaddingLeft() + parent.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(parent.getHeight(), 0), parent.getPaddingTop() + parent.getPaddingBottom(), view.getLayoutParams().height));
        this.mStickyHeaderHeight = view.getMeasuredHeight();
        view.layout(0, 0, view.getMeasuredWidth(), this.mStickyHeaderHeight);
    }

    private void createPinnedHeader(RecyclerView parent) {
        setAdapter(parent);
        LinearLayoutManager layoutManager = parent.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            int iFindFirstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();
            int iFindPinnedHeaderPosition = findPinnedHeaderPosition(iFindFirstVisibleItemPosition);
            int iFindFirstHeaderPosition = findFirstHeaderPosition();
            if (iFindFirstHeaderPosition == -1 || iFindPinnedHeaderPosition < iFindFirstHeaderPosition || this.mHeaderPosition == iFindPinnedHeaderPosition) {
                if (iFindFirstVisibleItemPosition < iFindFirstHeaderPosition) {
                    this.mPinnedHeaderView = null;
                    this.mHeaderPosition = -1;
                    return;
                }
                return;
            }
            this.mHeaderPosition = iFindPinnedHeaderPosition;
            RecyclerView.ViewHolder viewHolderCreateViewHolder = this.mAdapter.createViewHolder(parent, this.mAdapter.getItemViewType(iFindPinnedHeaderPosition));
            this.mAdapter.bindViewHolder(viewHolderCreateViewHolder, iFindPinnedHeaderPosition);
            View view = viewHolderCreateViewHolder.itemView;
            this.mPinnedHeaderView = view;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -2);
                this.mPinnedHeaderView.setLayoutParams(layoutParams);
            }
            int mode = View.MeasureSpec.getMode(layoutParams.height);
            int size = View.MeasureSpec.getSize(layoutParams.height);
            if (mode == 0) {
                mode = 1073741824;
            }
            int height = (parent.getHeight() - parent.getPaddingTop()) - parent.getPaddingBottom();
            if (size > height) {
                size = height;
            }
            this.mPinnedHeaderView.measure(View.MeasureSpec.makeMeasureSpec((parent.getWidth() - parent.getPaddingLeft()) - parent.getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec(size, mode));
            View view2 = this.mPinnedHeaderView;
            view2.layout(0, 0, view2.getMeasuredWidth(), this.mPinnedHeaderView.getMeasuredHeight());
        }
    }

    private int findFirstHeaderPosition() {
        for (int i = 0; i < this.mAdapter.getItemCount(); i++) {
            if (isPinnedViewType(this.mAdapter.getItemViewType(i))) {
                return i;
            }
        }
        return -1;
    }

    private int findPinnedHeaderPosition(int fromPosition) {
        if (fromPosition > this.mAdapter.getItemCount()) {
            return -1;
        }
        while (fromPosition >= 0) {
            if (isPinnedViewType(this.mAdapter.getItemViewType(fromPosition))) {
                return fromPosition;
            }
            fromPosition--;
        }
        return -1;
    }

    private boolean isPinnedViewType(int viewType) {
        if (!this.mPinnedViewTypes.get(viewType)) {
            try {
                this.mPinnedViewTypes.put(viewType, getPinnedHeaderAdapter().isPinnedViewType(viewType));
            } catch (NullPointerException e) {
                DLog.e(e, "please provide a valid PinnedHeaderAdapter implementation", new Object[0]);
            }
        }
        return this.mPinnedViewTypes.get(viewType);
    }

    private boolean isHeaderView(RecyclerView parent, View v) {
        int childAdapterPosition = parent.getChildAdapterPosition(v);
        if (childAdapterPosition == -1) {
            return false;
        }
        return isPinnedViewType(this.mAdapter.getItemViewType(childAdapterPosition));
    }

    private void setAdapter(RecyclerView parent) {
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (this.mAdapter != adapter) {
            resetPinnedHeaderView();
            this.mAdapter = adapter;
        }
    }

    private void resetPinnedHeaderView() {
        this.mPinnedHeaderView = null;
        this.mHeaderPosition = -1;
        this.mPinnedViewTypes.clear();
    }
}
