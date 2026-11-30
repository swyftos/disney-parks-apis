package com.disney.wdpro.recommender.ui.sticky_headers;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.sticky_header.c;
import com.disney.wdpro.support.sticky_header.l;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
class HeaderPositionCalculator {
    private final l adapter;
    private final DimensionCalculator dimensionCalculator;
    private final c headerProvider;
    private View topView;
    private int topViewOffset;

    public HeaderPositionCalculator(l lVar, c cVar, DimensionCalculator dimensionCalculator) {
        this.adapter = lVar;
        this.headerProvider = cVar;
        this.dimensionCalculator = dimensionCalculator;
    }

    private Rect getDefaultHeaderOffset(RecyclerView recyclerView, View view, View view2) {
        Rect margins = this.dimensionCalculator.getMargins(view);
        int left = view2.getLeft() + margins.left;
        int iMax = Math.max((view2.getTop() - view.getHeight()) - margins.bottom, getListTop(recyclerView) + margins.top);
        return new Rect(left, iMax, view.getWidth() + left, view.getHeight() + iMax);
    }

    private View getFirstViewUnObscuredByHeader(RecyclerView recyclerView, View view) {
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            if (!itemIsObscuredByHeader(recyclerView, childAt, view)) {
                return childAt;
            }
        }
        return null;
    }

    private int getListTop(RecyclerView recyclerView) {
        View view = this.topView;
        int height = view != null ? (int) ((view.getHeight() + this.topView.getY()) - this.topViewOffset) : 0;
        RecyclerView.q layoutManager = recyclerView.getLayoutManager();
        Objects.requireNonNull(layoutManager);
        if (layoutManager.getClipToPadding()) {
            height += recyclerView.getPaddingTop();
        }
        return Math.max(height, 0);
    }

    private boolean isStickyHeaderBeingPushedOffTheScreen(RecyclerView recyclerView, View view) {
        int childAdapterPosition;
        View firstViewUnObscuredByHeader = getFirstViewUnObscuredByHeader(recyclerView, view);
        if (firstViewUnObscuredByHeader != null && (childAdapterPosition = recyclerView.getChildAdapterPosition(firstViewUnObscuredByHeader)) != -1 && this.adapter.isHeader(childAdapterPosition)) {
            RecyclerView.r layoutParams = firstViewUnObscuredByHeader.getLayoutParams();
            Rect margins = this.dimensionCalculator.getMargins(view);
            if (((view.getBottom() + margins.bottom) + margins.top) - this.adapter.getNextHeaderOffset() > (firstViewUnObscuredByHeader.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - getListTop(recyclerView)) {
                return true;
            }
        }
        return false;
    }

    private boolean itemIsObscuredByHeader(RecyclerView recyclerView, View view, View view2) {
        RecyclerView.r layoutParams = view.getLayoutParams();
        Rect margins = this.dimensionCalculator.getMargins(view2);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        return childAdapterPosition != -1 && this.headerProvider.a(recyclerView, childAdapterPosition) == view2 && view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin <= (view2.getBottom() + margins.bottom) + margins.top;
    }

    private Rect translateHeaderWithNextHeader(RecyclerView recyclerView, Rect rect, View view, View view2) {
        Rect rect2 = new Rect(rect);
        rect2.top -= (((this.dimensionCalculator.getMargins(view).bottom + view.getHeight()) + getListTop(recyclerView)) - view2.getTop()) - this.adapter.getNextHeaderOffset();
        return rect2;
    }

    public Rect getHeaderBounds(RecyclerView recyclerView, View view, View view2, int i) {
        Rect defaultHeaderOffset = getDefaultHeaderOffset(recyclerView, view, view2);
        if (!isStickyHeaderBeingPushedOffTheScreen(recyclerView, view)) {
            this.headerProvider.c(i);
            return defaultHeaderOffset;
        }
        View firstViewUnObscuredByHeader = getFirstViewUnObscuredByHeader(recyclerView, view);
        this.headerProvider.d(i);
        return translateHeaderWithNextHeader(recyclerView, defaultHeaderOffset, view, firstViewUnObscuredByHeader);
    }

    public boolean hasStickyHeader(RecyclerView recyclerView, View view, int i) {
        int top = view.getTop();
        int bottom = view.getBottom() + this.dimensionCalculator.getMargins(view).bottom;
        int listTop = getListTop(recyclerView);
        return bottom >= listTop && top <= listTop && this.adapter.getHeaderType(i) >= 0;
    }

    public void setTopView(View view) {
        this.topView = view;
    }

    public void setTopViewOffset(int i) {
        this.topViewOffset = i;
    }
}
