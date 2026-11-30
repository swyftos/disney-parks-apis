package com.disney.wdpro.support.sticky_header;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class HeaderPositionCalculator {
    private final StickyHeadersAdapter adapter;
    private final HeaderProvider headerProvider;
    private final int marginTop;
    private View topView;
    private int topViewOffset;

    public HeaderPositionCalculator(StickyHeadersAdapter adapter, HeaderProvider headerProvider) {
        this(adapter, headerProvider, 0);
    }

    public HeaderPositionCalculator(StickyHeadersAdapter adapter, HeaderProvider headerProvider, int marginTop) {
        this.adapter = adapter;
        this.headerProvider = headerProvider;
        this.marginTop = marginTop;
    }

    public boolean hasStickyHeader(RecyclerView parent, View itemView, int position) {
        Rect margins = DimensionCalculator.getMargins(itemView);
        int top = itemView.getTop() - margins.top;
        int bottom = itemView.getBottom() + margins.bottom + margins.top;
        int listTop = getListTop(parent);
        if (bottom < listTop || this.adapter.getHeaderType(position) == -1) {
            return false;
        }
        if (!this.adapter.isHeader(position) || top > listTop) {
            return !this.adapter.isHeader(position) && top <= this.marginTop;
        }
        return true;
    }

    public Rect getHeaderBounds(RecyclerView recyclerView, View header, View firstView, int position) {
        Rect defaultHeaderOffset = getDefaultHeaderOffset(recyclerView, header, firstView);
        if (isStickyHeaderBeingPushedOffTheScreen(recyclerView, header)) {
            View firstViewUnObscuredByHeader = getFirstViewUnObscuredByHeader(recyclerView, header);
            if (firstViewUnObscuredByHeader == null) {
                return defaultHeaderOffset;
            }
            this.headerProvider.updateHeaderStock(position);
            return translateHeaderWithNextHeader(recyclerView, defaultHeaderOffset, header, firstViewUnObscuredByHeader);
        }
        this.headerProvider.updateHeader(position);
        return defaultHeaderOffset;
    }

    public void setTopView(View topView) {
        this.topView = topView;
    }

    public void setTopViewOffset(int topViewOffset) {
        this.topViewOffset = topViewOffset;
    }

    private Rect getDefaultHeaderOffset(RecyclerView recyclerView, View header, View firstView) {
        Rect margins = DimensionCalculator.getMargins(header);
        int iMax = Math.max((firstView.getTop() - header.getHeight()) - margins.bottom, getListTop(recyclerView) + margins.top);
        return new Rect(margins.left, iMax, margins.left + header.getWidth(), header.getHeight() + iMax);
    }

    private boolean isStickyHeaderBeingPushedOffTheScreen(RecyclerView recyclerView, View stickyHeader) {
        View firstViewUnObscuredByHeader = getFirstViewUnObscuredByHeader(recyclerView, stickyHeader);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(firstViewUnObscuredByHeader);
        if (firstViewUnObscuredByHeader != null && childAdapterPosition != -1 && this.adapter.isHeader(childAdapterPosition)) {
            RecyclerView.LayoutParams layoutParams = firstViewUnObscuredByHeader.getLayoutParams();
            Rect margins = DimensionCalculator.getMargins(stickyHeader);
            if (((stickyHeader.getBottom() + margins.bottom) + margins.top) - this.adapter.getNextHeaderOffset() > (firstViewUnObscuredByHeader.getTop() - layoutParams.topMargin) - getListTop(recyclerView)) {
                return true;
            }
        }
        return false;
    }

    private Rect translateHeaderWithNextHeader(RecyclerView recyclerView, Rect translation, View currentHeader, View nextHeader) {
        Rect rect = new Rect(translation);
        rect.top -= (((DimensionCalculator.getMargins(currentHeader).bottom + currentHeader.getHeight()) + getListTop(recyclerView)) - nextHeader.getTop()) - this.adapter.getNextHeaderOffset();
        return rect;
    }

    private View getFirstViewUnObscuredByHeader(RecyclerView parent, View firstHeader) {
        for (int i = 0; i < parent.getChildCount(); i++) {
            View childAt = parent.getChildAt(i);
            if (!isItemObscuredByHeader(parent, childAt, firstHeader)) {
                return childAt;
            }
        }
        return null;
    }

    private boolean isItemObscuredByHeader(RecyclerView parent, View item, View header) {
        RecyclerView.LayoutParams layoutParams = item.getLayoutParams();
        Rect margins = DimensionCalculator.getMargins(header);
        int childAdapterPosition = parent.getChildAdapterPosition(item);
        return childAdapterPosition != -1 && this.headerProvider.getHeader(parent, childAdapterPosition) == header && item.getTop() - layoutParams.topMargin <= (header.getBottom() + margins.bottom) + margins.top;
    }

    private int getListTop(RecyclerView view) {
        View view2 = this.topView;
        int height = view2 != null ? (int) ((view2.getHeight() + this.topView.getY()) - this.topViewOffset) : 0;
        if (view.getLayoutManager().getClipToPadding()) {
            height += view.getPaddingTop();
        }
        return Math.max(height, 0);
    }

    public HeaderProvider getHeaderProvider() {
        return this.headerProvider;
    }
}
