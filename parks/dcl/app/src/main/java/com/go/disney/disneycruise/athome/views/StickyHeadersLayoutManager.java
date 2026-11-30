package com.go.disney.disneycruise.athome.views;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.manager.StickyHeaderNotifiers;
import com.go.disney.disneycruise.athome.manager.StickyHeadersManager;
import com.go.disney.disneycruise.athome.utils.Utils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class StickyHeadersLayoutManager<T extends RecyclerView.Adapter & StickyHeadersManager> extends LinearLayoutManager {
    private T adapter;
    private List<Integer> headerPositions;
    private RecyclerView.AdapterDataObserver headerPositionsObserver;
    private int pendingScrollOffset;
    private int pendingScrollPosition;
    private View stickyHeader;
    private int stickyHeaderPosition;

    public StickyHeadersLayoutManager(Context context) {
        super(context);
        this.headerPositions = new ArrayList(0);
        this.headerPositionsObserver = new HeaderPositionsAdapterDataObserver();
        this.stickyHeaderPosition = -1;
        this.pendingScrollPosition = -1;
        this.pendingScrollOffset = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView view) {
        super.onAttachedToWindow(view);
        setAdapter(view.getAdapter());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter oldAdapter, RecyclerView.Adapter newAdapter) {
        super.onAdapterChanged(oldAdapter, newAdapter);
        setAdapter(newAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setAdapter(RecyclerView.Adapter adapter) {
        T t = this.adapter;
        if (t != null) {
            t.unregisterAdapterDataObserver(this.headerPositionsObserver);
        }
        if (adapter instanceof StickyHeadersManager) {
            this.adapter = adapter;
            adapter.registerAdapterDataObserver(this.headerPositionsObserver);
            this.headerPositionsObserver.onChanged();
        } else {
            this.adapter = null;
            this.headerPositions.clear();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.superState = super.onSaveInstanceState();
        savedState.pendingScrollPosition = this.pendingScrollPosition;
        savedState.pendingScrollOffset = this.pendingScrollOffset;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable state) {
        if (state instanceof SavedState) {
            SavedState savedState = (SavedState) state;
            this.pendingScrollPosition = savedState.pendingScrollPosition;
            this.pendingScrollOffset = savedState.pendingScrollOffset;
            state = savedState.superState;
        }
        super.onRestoreInstanceState(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int dy, RecyclerView.Recycler recycler, RecyclerView.State state) {
        detachStickyHeader();
        int iScrollVerticallyBy = super.scrollVerticallyBy(dy, recycler, state);
        attachStickyHeader();
        if (iScrollVerticallyBy != 0) {
            updateStickyHeader(recycler, false);
        }
        return iScrollVerticallyBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        detachStickyHeader();
        super.onLayoutChildren(recycler, state);
        attachStickyHeader();
        if (state.isPreLayout()) {
            return;
        }
        updateStickyHeader(recycler, true);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int position) {
        scrollToPositionWithOffset(position, Integer.MIN_VALUE);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void scrollToPositionWithOffset(int position, int offset) {
        scrollToPositionWithOffset(position, offset, true);
    }

    private void scrollToPositionWithOffset(int position, int offset, boolean adjustForStickyHeader) {
        setPendingScroll(-1, Integer.MIN_VALUE);
        if (!adjustForStickyHeader) {
            super.scrollToPositionWithOffset(position, offset);
            return;
        }
        int iFindHeaderIndexOrBefore = findHeaderIndexOrBefore(position);
        if (iFindHeaderIndexOrBefore == -1 || findHeaderIndex(position) != -1) {
            super.scrollToPositionWithOffset(position, offset);
            return;
        }
        int i = position - 1;
        if (findHeaderIndex(i) != -1) {
            super.scrollToPositionWithOffset(i, offset);
            return;
        }
        if (this.stickyHeader != null && iFindHeaderIndexOrBefore == findHeaderIndex(this.stickyHeaderPosition)) {
            if (offset == Integer.MIN_VALUE) {
                offset = 0;
            }
            super.scrollToPositionWithOffset(position, offset + this.stickyHeader.getHeight());
        } else {
            setPendingScroll(position, offset);
            super.scrollToPositionWithOffset(position, offset);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        detachStickyHeader();
        int iComputeVerticalScrollExtent = super.computeVerticalScrollExtent(state);
        attachStickyHeader();
        return iComputeVerticalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        detachStickyHeader();
        int iComputeVerticalScrollOffset = super.computeVerticalScrollOffset(state);
        attachStickyHeader();
        return iComputeVerticalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        detachStickyHeader();
        int iComputeVerticalScrollRange = super.computeVerticalScrollRange(state);
        attachStickyHeader();
        return iComputeVerticalScrollRange;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int targetPosition) {
        detachStickyHeader();
        PointF pointFComputeScrollVectorForPosition = super.computeScrollVectorForPosition(targetPosition);
        attachStickyHeader();
        return pointFComputeScrollVectorForPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View focused, int focusDirection, RecyclerView.Recycler recycler, RecyclerView.State state) {
        detachStickyHeader();
        View viewOnFocusSearchFailed = super.onFocusSearchFailed(focused, focusDirection, recycler, state);
        attachStickyHeader();
        return viewOnFocusSearchFailed;
    }

    private void detachStickyHeader() {
        View view = this.stickyHeader;
        if (view != null) {
            detachView(view);
        }
    }

    private void attachStickyHeader() {
        View view = this.stickyHeader;
        if (view != null) {
            view.setClickable(true);
            attachView(this.stickyHeader);
        }
    }

    private void updateStickyHeader(RecyclerView.Recycler recycler, boolean layout) {
        View view;
        View childAt;
        int viewAdapterPosition;
        View childAt2;
        int size = this.headerPositions.size();
        int childCount = getChildCount();
        if (size > 0 && childCount > 0) {
            int i = 0;
            while (true) {
                view = null;
                if (i >= childCount) {
                    childAt = null;
                    viewAdapterPosition = -1;
                    i = -1;
                    break;
                } else {
                    childAt = getChildAt(i);
                    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                    if (isViewValidAnchor(childAt, layoutParams)) {
                        viewAdapterPosition = layoutParams.getViewAdapterPosition();
                        break;
                    }
                    i++;
                }
            }
            if (childAt != null && viewAdapterPosition != -1) {
                int iFindHeaderIndexOrBefore = findHeaderIndexOrBefore(viewAdapterPosition);
                int iIntValue = iFindHeaderIndexOrBefore != -1 ? this.headerPositions.get(iFindHeaderIndexOrBefore).intValue() : -1;
                int i2 = iFindHeaderIndexOrBefore + 1;
                int iIntValue2 = size > i2 ? this.headerPositions.get(i2).intValue() : -1;
                if (iIntValue != -1 && (iIntValue != viewAdapterPosition || isViewOnBoundary(childAt))) {
                    View view2 = this.stickyHeader;
                    if (view2 != null && getItemViewType(view2) != this.adapter.getItemViewType(iIntValue)) {
                        scrapStickyHeader(recycler);
                    }
                    if (this.stickyHeader == null) {
                        createStickyHeader(recycler, iIntValue);
                    }
                    if (layout || getPosition(this.stickyHeader) != iIntValue) {
                        bindStickyHeader(recycler, iIntValue);
                    }
                    if (iIntValue2 != -1 && (childAt2 = getChildAt(i + (iIntValue2 - viewAdapterPosition))) != this.stickyHeader) {
                        view = childAt2;
                    }
                    View view3 = this.stickyHeader;
                    view3.setTranslationX(getX(view3, view));
                    View view4 = this.stickyHeader;
                    view4.setTranslationY(getY(view4, view));
                    return;
                }
            }
        }
        if (this.stickyHeader != null) {
            scrapStickyHeader(recycler);
        }
    }

    private void createStickyHeader(RecyclerView.Recycler recycler, int position) {
        View viewForPosition = recycler.getViewForPosition(position);
        viewForPosition.setBackgroundResource(R.color.baymax_white_background);
        viewForPosition.setImportantForAccessibility(4);
        viewForPosition.setPadding(0, Utils.dpToPx(8), 0, Utils.dpToPx(8));
        addView(viewForPosition);
        measureAndLayout(viewForPosition);
        ignoreView(viewForPosition);
        this.stickyHeader = viewForPosition;
        this.stickyHeaderPosition = position;
    }

    private void bindStickyHeader(RecyclerView.Recycler recycler, int position) {
        recycler.bindViewToPosition(this.stickyHeader, position);
        this.stickyHeaderPosition = position;
        measureAndLayout(this.stickyHeader);
        if (this.pendingScrollPosition != -1) {
            final ViewTreeObserver viewTreeObserver = this.stickyHeader.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.go.disney.disneycruise.athome.views.StickyHeadersLayoutManager.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    if (StickyHeadersLayoutManager.this.pendingScrollPosition != -1) {
                        StickyHeadersLayoutManager stickyHeadersLayoutManager = StickyHeadersLayoutManager.this;
                        stickyHeadersLayoutManager.scrollToPositionWithOffset(stickyHeadersLayoutManager.pendingScrollPosition, StickyHeadersLayoutManager.this.pendingScrollOffset);
                        StickyHeadersLayoutManager.this.setPendingScroll(-1, Integer.MIN_VALUE);
                    }
                }
            });
        }
    }

    private void measureAndLayout(View stickyHeader) {
        stickyHeader.setContentDescription("");
        measureChildWithMargins(stickyHeader, 0, 0);
        if (getOrientation() == 1) {
            T t = this.adapter;
            if (t instanceof StickyHeaderNotifiers) {
                Rect rectOnHeaderMeasure = ((StickyHeaderNotifiers) t).onHeaderMeasure(stickyHeader);
                stickyHeader.layout(rectOnHeaderMeasure.left, rectOnHeaderMeasure.top, rectOnHeaderMeasure.right, rectOnHeaderMeasure.bottom);
                stickyHeader.setElevation(10.0f);
                stickyHeader.setClickable(false);
                return;
            }
            stickyHeader.layout(getPaddingLeft(), 0, getWidth() - getPaddingRight(), stickyHeader.getMeasuredHeight());
            stickyHeader.setElevation(10.0f);
            return;
        }
        stickyHeader.layout(0, getPaddingTop(), stickyHeader.getMeasuredWidth(), getHeight() - getPaddingBottom());
        stickyHeader.setElevation(10.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrapStickyHeader(RecyclerView.Recycler recycler) {
        View view = this.stickyHeader;
        this.stickyHeader = null;
        this.stickyHeaderPosition = -1;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setBackgroundResource(R$color.luxlite_background_grey);
        view.setElevation(0.0f);
        stopIgnoringView(view);
        if (recycler != null) {
            removeView(view);
            recycler.recycleView(view);
        }
    }

    private boolean isViewValidAnchor(View view, RecyclerView.LayoutParams params) {
        if (!params.isItemRemoved() && !params.isViewInvalid()) {
            if (getOrientation() == 1) {
                if (getReverseLayout()) {
                    return ((float) view.getTop()) + view.getTranslationY() <= ((float) getHeight());
                }
                return ((float) view.getBottom()) - view.getTranslationY() >= 0.0f;
            }
            if (getReverseLayout()) {
                return ((float) view.getLeft()) + view.getTranslationX() <= ((float) getWidth());
            }
            if (view.getRight() - view.getTranslationX() >= 0.0f) {
                return true;
            }
        }
        return false;
    }

    private boolean isViewOnBoundary(View view) {
        if (getOrientation() == 1) {
            if (getReverseLayout()) {
                return ((float) view.getBottom()) - view.getTranslationY() > ((float) getHeight());
            }
            return ((float) view.getTop()) + view.getTranslationY() < 0.0f;
        }
        if (getReverseLayout()) {
            return ((float) view.getRight()) - view.getTranslationX() > ((float) getWidth());
        }
        return ((float) view.getLeft()) + view.getTranslationX() < 0.0f;
    }

    private float getY(View headerView, View nextHeaderView) {
        float height = 0.0f;
        if (getOrientation() == 1) {
            height = getReverseLayout() ? 0.0f + (getHeight() - headerView.getHeight()) : 0.0f;
            if (nextHeaderView != null) {
                if (getReverseLayout()) {
                    return Math.max(nextHeaderView.getBottom(), height);
                }
                return Math.min(nextHeaderView.getTop() - headerView.getHeight(), height);
            }
        }
        return height;
    }

    private float getX(View headerView, View nextHeaderView) {
        float width = 0.0f;
        if (getOrientation() != 1) {
            width = getReverseLayout() ? 0.0f + (getWidth() - headerView.getWidth()) : 0.0f;
            if (nextHeaderView != null) {
                if (getReverseLayout()) {
                    return Math.max(nextHeaderView.getRight(), width);
                }
                return Math.min(nextHeaderView.getLeft() - headerView.getWidth(), width);
            }
        }
        return width;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int findHeaderIndex(int position) {
        int size = this.headerPositions.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) / 2;
            if (this.headerPositions.get(i2).intValue() > position) {
                size = i2 - 1;
            } else {
                if (this.headerPositions.get(i2).intValue() >= position) {
                    return i2;
                }
                i = i2 + 1;
            }
        }
        return -1;
    }

    private int findHeaderIndexOrBefore(int position) {
        int size = this.headerPositions.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) / 2;
            if (this.headerPositions.get(i2).intValue() <= position) {
                if (i2 < this.headerPositions.size() - 1) {
                    int i3 = i2 + 1;
                    if (this.headerPositions.get(i3).intValue() <= position) {
                        i = i3;
                    }
                }
                return i2;
            }
            size = i2 - 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int findHeaderIndexOrNext(int position) {
        int size = this.headerPositions.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) / 2;
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (this.headerPositions.get(i3).intValue() >= position) {
                    size = i3;
                }
            }
            if (this.headerPositions.get(i2).intValue() >= position) {
                return i2;
            }
            i = i2 + 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPendingScroll(int position, int offset) {
        this.pendingScrollPosition = position;
        this.pendingScrollOffset = offset;
    }

    private class HeaderPositionsAdapterDataObserver extends RecyclerView.AdapterDataObserver {
        private HeaderPositionsAdapterDataObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            StickyHeadersLayoutManager.this.headerPositions.clear();
            int itemCount = StickyHeadersLayoutManager.this.adapter.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                if (((StickyHeadersManager) StickyHeadersLayoutManager.this.adapter).isStickyHeader(i)) {
                    StickyHeadersLayoutManager.this.headerPositions.add(Integer.valueOf(i));
                }
            }
            if (StickyHeadersLayoutManager.this.stickyHeader == null || StickyHeadersLayoutManager.this.headerPositions.contains(Integer.valueOf(StickyHeadersLayoutManager.this.stickyHeaderPosition))) {
                return;
            }
            StickyHeadersLayoutManager.this.scrapStickyHeader(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int positionStart, int itemCount) {
            int size = StickyHeadersLayoutManager.this.headerPositions.size();
            if (size > 0) {
                for (int iFindHeaderIndexOrNext = StickyHeadersLayoutManager.this.findHeaderIndexOrNext(positionStart); iFindHeaderIndexOrNext != -1 && iFindHeaderIndexOrNext < size; iFindHeaderIndexOrNext++) {
                    StickyHeadersLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(((Integer) StickyHeadersLayoutManager.this.headerPositions.get(iFindHeaderIndexOrNext)).intValue() + itemCount));
                }
            }
            for (int i = positionStart; i < positionStart + itemCount; i++) {
                if (((StickyHeadersManager) StickyHeadersLayoutManager.this.adapter).isStickyHeader(i)) {
                    int iFindHeaderIndexOrNext2 = StickyHeadersLayoutManager.this.findHeaderIndexOrNext(i);
                    if (iFindHeaderIndexOrNext2 != -1) {
                        StickyHeadersLayoutManager.this.headerPositions.add(iFindHeaderIndexOrNext2, Integer.valueOf(i));
                    } else {
                        StickyHeadersLayoutManager.this.headerPositions.add(Integer.valueOf(i));
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int positionStart, int itemCount) {
            int size = StickyHeadersLayoutManager.this.headerPositions.size();
            if (size > 0) {
                int i = positionStart + itemCount;
                for (int i2 = i - 1; i2 >= positionStart; i2--) {
                    int iFindHeaderIndex = StickyHeadersLayoutManager.this.findHeaderIndex(i2);
                    if (iFindHeaderIndex != -1) {
                        StickyHeadersLayoutManager.this.headerPositions.remove(iFindHeaderIndex);
                        size--;
                    }
                }
                if (StickyHeadersLayoutManager.this.stickyHeader != null && !StickyHeadersLayoutManager.this.headerPositions.contains(Integer.valueOf(StickyHeadersLayoutManager.this.stickyHeaderPosition))) {
                    StickyHeadersLayoutManager.this.scrapStickyHeader(null);
                }
                for (int iFindHeaderIndexOrNext = StickyHeadersLayoutManager.this.findHeaderIndexOrNext(i); iFindHeaderIndexOrNext != -1 && iFindHeaderIndexOrNext < size; iFindHeaderIndexOrNext++) {
                    StickyHeadersLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(((Integer) StickyHeadersLayoutManager.this.headerPositions.get(iFindHeaderIndexOrNext)).intValue() - itemCount));
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int fromPosition, int toPosition, int itemCount) {
            int size = StickyHeadersLayoutManager.this.headerPositions.size();
            if (size > 0) {
                if (fromPosition < toPosition) {
                    for (int iFindHeaderIndexOrNext = StickyHeadersLayoutManager.this.findHeaderIndexOrNext(fromPosition); iFindHeaderIndexOrNext != -1 && iFindHeaderIndexOrNext < size; iFindHeaderIndexOrNext++) {
                        int iIntValue = ((Integer) StickyHeadersLayoutManager.this.headerPositions.get(iFindHeaderIndexOrNext)).intValue();
                        if (iIntValue >= fromPosition && iIntValue < fromPosition + itemCount) {
                            StickyHeadersLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(iIntValue - (toPosition - fromPosition)));
                            sortHeaderAtIndex(iFindHeaderIndexOrNext);
                        } else {
                            if (iIntValue < fromPosition + itemCount || iIntValue > toPosition) {
                                return;
                            }
                            StickyHeadersLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(iIntValue - itemCount));
                            sortHeaderAtIndex(iFindHeaderIndexOrNext);
                        }
                    }
                    return;
                }
                for (int iFindHeaderIndexOrNext2 = StickyHeadersLayoutManager.this.findHeaderIndexOrNext(toPosition); iFindHeaderIndexOrNext2 != -1 && iFindHeaderIndexOrNext2 < size; iFindHeaderIndexOrNext2++) {
                    int iIntValue2 = ((Integer) StickyHeadersLayoutManager.this.headerPositions.get(iFindHeaderIndexOrNext2)).intValue();
                    if (iIntValue2 >= fromPosition && iIntValue2 < fromPosition + itemCount) {
                        StickyHeadersLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext2, Integer.valueOf(iIntValue2 + (toPosition - fromPosition)));
                        sortHeaderAtIndex(iFindHeaderIndexOrNext2);
                    } else {
                        if (iIntValue2 < toPosition || iIntValue2 > fromPosition) {
                            return;
                        }
                        StickyHeadersLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext2, Integer.valueOf(iIntValue2 + itemCount));
                        sortHeaderAtIndex(iFindHeaderIndexOrNext2);
                    }
                }
            }
        }

        private void sortHeaderAtIndex(int index) {
            Integer num = (Integer) StickyHeadersLayoutManager.this.headerPositions.remove(index);
            int iFindHeaderIndexOrNext = StickyHeadersLayoutManager.this.findHeaderIndexOrNext(num.intValue());
            if (iFindHeaderIndexOrNext != -1) {
                StickyHeadersLayoutManager.this.headerPositions.add(iFindHeaderIndexOrNext, num);
            } else {
                StickyHeadersLayoutManager.this.headerPositions.add(num);
            }
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.go.disney.disneycruise.athome.views.StickyHeadersLayoutManager.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel in) {
                return new SavedState(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        };
        private int pendingScrollOffset;
        private int pendingScrollPosition;
        private Parcelable superState;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SavedState() {
        }

        public SavedState(Parcel in) {
            this.superState = in.readParcelable(SavedState.class.getClassLoader());
            this.pendingScrollPosition = in.readInt();
            this.pendingScrollOffset = in.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.superState, flags);
            dest.writeInt(this.pendingScrollPosition);
            dest.writeInt(this.pendingScrollOffset);
        }
    }
}
