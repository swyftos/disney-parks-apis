package com.go.disney.disneycruise.widget.adapter.stickyheader;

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
import com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeaders;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class StickyHeadersLinearLayoutManager<T extends RecyclerView.Adapter & StickyHeaders> extends LinearLayoutManager {
    private T adapter;
    private List<Integer> headerPositions;
    private RecyclerView.AdapterDataObserver headerPositionsObserver;
    private int pendingScrollOffset;
    private int pendingScrollPosition;
    private View stickyHeader;
    private int stickyHeaderPosition;

    public StickyHeadersLinearLayoutManager(Context context) {
        super(context);
        this.headerPositions = new ArrayList(0);
        this.headerPositionsObserver = new HeaderPositionsAdapterDataObserver();
        this.stickyHeaderPosition = -1;
        this.pendingScrollPosition = -1;
        this.pendingScrollOffset = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        setAdapter(recyclerView.getAdapter());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        setAdapter(adapter2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setAdapter(RecyclerView.Adapter adapter) {
        T t = this.adapter;
        if (t != null) {
            t.unregisterAdapterDataObserver(this.headerPositionsObserver);
        }
        if (adapter instanceof StickyHeaders) {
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
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.pendingScrollPosition = savedState.pendingScrollPosition;
            this.pendingScrollOffset = savedState.pendingScrollOffset;
            parcelable = savedState.superState;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        detachStickyHeader();
        int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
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
    public void scrollToPosition(int i) {
        scrollToPositionWithOffset(i, Integer.MIN_VALUE);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void scrollToPositionWithOffset(int i, int i2) {
        scrollToPositionWithOffset(i, i2, true);
    }

    private void scrollToPositionWithOffset(int i, int i2, boolean z) {
        setPendingScroll(-1, Integer.MIN_VALUE);
        if (!z) {
            super.scrollToPositionWithOffset(i, i2);
            return;
        }
        int iFindHeaderIndexOrBefore = findHeaderIndexOrBefore(i);
        if (iFindHeaderIndexOrBefore == -1 || findHeaderIndex(i) != -1) {
            super.scrollToPositionWithOffset(i, i2);
            return;
        }
        int i3 = i - 1;
        if (findHeaderIndex(i3) != -1) {
            super.scrollToPositionWithOffset(i3, i2);
            return;
        }
        if (this.stickyHeader != null && iFindHeaderIndexOrBefore == findHeaderIndex(this.stickyHeaderPosition)) {
            if (i2 == Integer.MIN_VALUE) {
                i2 = 0;
            }
            super.scrollToPositionWithOffset(i, i2 + this.stickyHeader.getHeight());
        } else {
            setPendingScroll(i, i2);
            super.scrollToPositionWithOffset(i, i2);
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
    public PointF computeScrollVectorForPosition(int i) {
        detachStickyHeader();
        PointF pointFComputeScrollVectorForPosition = super.computeScrollVectorForPosition(i);
        attachStickyHeader();
        return pointFComputeScrollVectorForPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        detachStickyHeader();
        View viewOnFocusSearchFailed = super.onFocusSearchFailed(view, i, recycler, state);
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

    private void updateStickyHeader(RecyclerView.Recycler recycler, boolean z) {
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
                    if (z || getPosition(this.stickyHeader) != iIntValue) {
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

    private void createStickyHeader(RecyclerView.Recycler recycler, int i) {
        View viewForPosition = recycler.getViewForPosition(i);
        addView(viewForPosition);
        measureAndLayout(viewForPosition);
        ignoreView(viewForPosition);
        this.stickyHeader = viewForPosition;
        this.stickyHeaderPosition = i;
    }

    private void bindStickyHeader(RecyclerView.Recycler recycler, int i) {
        recycler.bindViewToPosition(this.stickyHeader, i);
        this.stickyHeaderPosition = i;
        measureAndLayout(this.stickyHeader);
        if (this.pendingScrollPosition != -1) {
            final ViewTreeObserver viewTreeObserver = this.stickyHeader.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeadersLinearLayoutManager.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    if (StickyHeadersLinearLayoutManager.this.pendingScrollPosition != -1) {
                        StickyHeadersLinearLayoutManager stickyHeadersLinearLayoutManager = StickyHeadersLinearLayoutManager.this;
                        stickyHeadersLinearLayoutManager.scrollToPositionWithOffset(stickyHeadersLinearLayoutManager.pendingScrollPosition, StickyHeadersLinearLayoutManager.this.pendingScrollOffset);
                        StickyHeadersLinearLayoutManager.this.setPendingScroll(-1, Integer.MIN_VALUE);
                    }
                }
            });
        }
    }

    private void measureAndLayout(View view) {
        view.setContentDescription("");
        measureChildWithMargins(view, 0, 0);
        if (getOrientation() == 1) {
            T t = this.adapter;
            if (t instanceof StickyHeaderNotifier) {
                Rect rectOnHeaderMeasure = ((StickyHeaderNotifier) t).onHeaderMeasure(view);
                view.layout(rectOnHeaderMeasure.left, rectOnHeaderMeasure.top, rectOnHeaderMeasure.right, rectOnHeaderMeasure.bottom);
                view.setClickable(false);
                return;
            }
            view.layout(getPaddingLeft(), 0, getWidth() - getPaddingRight(), view.getMeasuredHeight());
            return;
        }
        view.layout(0, getPaddingTop(), view.getMeasuredWidth(), getHeight() - getPaddingBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrapStickyHeader(RecyclerView.Recycler recycler) {
        View view = this.stickyHeader;
        this.stickyHeader = null;
        this.stickyHeaderPosition = -1;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        stopIgnoringView(view);
        if (recycler != null) {
            removeView(view);
            recycler.recycleView(view);
        }
    }

    private boolean isViewValidAnchor(View view, RecyclerView.LayoutParams layoutParams) {
        if (!layoutParams.isItemRemoved() && !layoutParams.isViewInvalid()) {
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

    private float getY(View view, View view2) {
        float height = 0.0f;
        if (getOrientation() == 1) {
            height = getReverseLayout() ? 0.0f + (getHeight() - view.getHeight()) : 0.0f;
            if (view2 != null) {
                if (getReverseLayout()) {
                    return Math.max(view2.getBottom(), height);
                }
                return Math.min(view2.getTop() - view.getHeight(), height);
            }
        }
        return height;
    }

    private float getX(View view, View view2) {
        float width = 0.0f;
        if (getOrientation() != 1) {
            width = getReverseLayout() ? 0.0f + (getWidth() - view.getWidth()) : 0.0f;
            if (view2 != null) {
                if (getReverseLayout()) {
                    return Math.max(view2.getRight(), width);
                }
                return Math.min(view2.getLeft() - view.getWidth(), width);
            }
        }
        return width;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int findHeaderIndex(int i) {
        int size = this.headerPositions.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) / 2;
            if (this.headerPositions.get(i3).intValue() > i) {
                size = i3 - 1;
            } else {
                if (this.headerPositions.get(i3).intValue() >= i) {
                    return i3;
                }
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private int findHeaderIndexOrBefore(int i) {
        int size = this.headerPositions.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) / 2;
            if (this.headerPositions.get(i3).intValue() <= i) {
                if (i3 < this.headerPositions.size() - 1) {
                    int i4 = i3 + 1;
                    if (this.headerPositions.get(i4).intValue() <= i) {
                        i2 = i4;
                    }
                }
                return i3;
            }
            size = i3 - 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int findHeaderIndexOrNext(int i) {
        int size = this.headerPositions.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) / 2;
            if (i3 > 0) {
                int i4 = i3 - 1;
                if (this.headerPositions.get(i4).intValue() >= i) {
                    size = i4;
                }
            }
            if (this.headerPositions.get(i3).intValue() >= i) {
                return i3;
            }
            i2 = i3 + 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPendingScroll(int i, int i2) {
        this.pendingScrollPosition = i;
        this.pendingScrollOffset = i2;
    }

    private class HeaderPositionsAdapterDataObserver extends RecyclerView.AdapterDataObserver {
        private HeaderPositionsAdapterDataObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            StickyHeadersLinearLayoutManager.this.headerPositions.clear();
            int itemCount = StickyHeadersLinearLayoutManager.this.adapter.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                if (((StickyHeaders) StickyHeadersLinearLayoutManager.this.adapter).isStickyHeader(i)) {
                    StickyHeadersLinearLayoutManager.this.headerPositions.add(Integer.valueOf(i));
                }
            }
            if (StickyHeadersLinearLayoutManager.this.stickyHeader == null || StickyHeadersLinearLayoutManager.this.headerPositions.contains(Integer.valueOf(StickyHeadersLinearLayoutManager.this.stickyHeaderPosition))) {
                return;
            }
            StickyHeadersLinearLayoutManager.this.scrapStickyHeader(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            int size = StickyHeadersLinearLayoutManager.this.headerPositions.size();
            if (size > 0) {
                for (int iFindHeaderIndexOrNext = StickyHeadersLinearLayoutManager.this.findHeaderIndexOrNext(i); iFindHeaderIndexOrNext != -1 && iFindHeaderIndexOrNext < size; iFindHeaderIndexOrNext++) {
                    StickyHeadersLinearLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(((Integer) StickyHeadersLinearLayoutManager.this.headerPositions.get(iFindHeaderIndexOrNext)).intValue() + i2));
                }
            }
            for (int i3 = i; i3 < i + i2; i3++) {
                if (((StickyHeaders) StickyHeadersLinearLayoutManager.this.adapter).isStickyHeader(i3)) {
                    int iFindHeaderIndexOrNext2 = StickyHeadersLinearLayoutManager.this.findHeaderIndexOrNext(i3);
                    if (iFindHeaderIndexOrNext2 != -1) {
                        StickyHeadersLinearLayoutManager.this.headerPositions.add(iFindHeaderIndexOrNext2, Integer.valueOf(i3));
                    } else {
                        StickyHeadersLinearLayoutManager.this.headerPositions.add(Integer.valueOf(i3));
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            int size = StickyHeadersLinearLayoutManager.this.headerPositions.size();
            if (size > 0) {
                int i3 = i + i2;
                for (int i4 = i3 - 1; i4 >= i; i4--) {
                    int iFindHeaderIndex = StickyHeadersLinearLayoutManager.this.findHeaderIndex(i4);
                    if (iFindHeaderIndex != -1) {
                        StickyHeadersLinearLayoutManager.this.headerPositions.remove(iFindHeaderIndex);
                        size--;
                    }
                }
                if (StickyHeadersLinearLayoutManager.this.stickyHeader != null && !StickyHeadersLinearLayoutManager.this.headerPositions.contains(Integer.valueOf(StickyHeadersLinearLayoutManager.this.stickyHeaderPosition))) {
                    StickyHeadersLinearLayoutManager.this.scrapStickyHeader(null);
                }
                for (int iFindHeaderIndexOrNext = StickyHeadersLinearLayoutManager.this.findHeaderIndexOrNext(i3); iFindHeaderIndexOrNext != -1 && iFindHeaderIndexOrNext < size; iFindHeaderIndexOrNext++) {
                    StickyHeadersLinearLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(((Integer) StickyHeadersLinearLayoutManager.this.headerPositions.get(iFindHeaderIndexOrNext)).intValue() - i2));
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            int size = StickyHeadersLinearLayoutManager.this.headerPositions.size();
            if (size > 0) {
                if (i < i2) {
                    for (int iFindHeaderIndexOrNext = StickyHeadersLinearLayoutManager.this.findHeaderIndexOrNext(i); iFindHeaderIndexOrNext != -1 && iFindHeaderIndexOrNext < size; iFindHeaderIndexOrNext++) {
                        int iIntValue = ((Integer) StickyHeadersLinearLayoutManager.this.headerPositions.get(iFindHeaderIndexOrNext)).intValue();
                        if (iIntValue >= i && iIntValue < i + i3) {
                            StickyHeadersLinearLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(iIntValue - (i2 - i)));
                            sortHeaderAtIndex(iFindHeaderIndexOrNext);
                        } else {
                            if (iIntValue < i + i3 || iIntValue > i2) {
                                return;
                            }
                            StickyHeadersLinearLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext, Integer.valueOf(iIntValue - i3));
                            sortHeaderAtIndex(iFindHeaderIndexOrNext);
                        }
                    }
                    return;
                }
                for (int iFindHeaderIndexOrNext2 = StickyHeadersLinearLayoutManager.this.findHeaderIndexOrNext(i2); iFindHeaderIndexOrNext2 != -1 && iFindHeaderIndexOrNext2 < size; iFindHeaderIndexOrNext2++) {
                    int iIntValue2 = ((Integer) StickyHeadersLinearLayoutManager.this.headerPositions.get(iFindHeaderIndexOrNext2)).intValue();
                    if (iIntValue2 >= i && iIntValue2 < i + i3) {
                        StickyHeadersLinearLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext2, Integer.valueOf(iIntValue2 + (i2 - i)));
                        sortHeaderAtIndex(iFindHeaderIndexOrNext2);
                    } else {
                        if (iIntValue2 < i2 || iIntValue2 > i) {
                            return;
                        }
                        StickyHeadersLinearLayoutManager.this.headerPositions.set(iFindHeaderIndexOrNext2, Integer.valueOf(iIntValue2 + i3));
                        sortHeaderAtIndex(iFindHeaderIndexOrNext2);
                    }
                }
            }
        }

        private void sortHeaderAtIndex(int i) {
            Integer num = (Integer) StickyHeadersLinearLayoutManager.this.headerPositions.remove(i);
            int iFindHeaderIndexOrNext = StickyHeadersLinearLayoutManager.this.findHeaderIndexOrNext(num.intValue());
            if (iFindHeaderIndexOrNext != -1) {
                StickyHeadersLinearLayoutManager.this.headerPositions.add(iFindHeaderIndexOrNext, num);
            } else {
                StickyHeadersLinearLayoutManager.this.headerPositions.add(num);
            }
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeadersLinearLayoutManager.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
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

        public SavedState(Parcel parcel) {
            this.superState = parcel.readParcelable(SavedState.class.getClassLoader());
            this.pendingScrollPosition = parcel.readInt();
            this.pendingScrollOffset = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.superState, i);
            parcel.writeInt(this.pendingScrollPosition);
            parcel.writeInt(this.pendingScrollOffset);
        }
    }
}
