package com.disney.wdpro.support.sticky_header;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class StickyHeadersItemDecoration extends RecyclerView.ItemDecoration {
    private final HeaderPositionCalculator headerPositionCalculator;
    private final HeaderProvider headerProvider;
    private final HeaderRenderer renderer;
    private final StickyHeadersAdapter stickyHeadersAdapter;

    public StickyHeadersItemDecoration(StickyHeadersAdapter adapter) {
        this((StickyHeadersAdapter<RecyclerView.ViewHolder>) adapter, new HeaderRenderer(), new HeaderProvider(adapter));
    }

    public StickyHeadersItemDecoration(StickyHeadersAdapter<RecyclerView.ViewHolder> adapter, HeaderRenderer headerRenderer, HeaderProvider headerProvider) {
        this(adapter, headerRenderer, new HeaderPositionCalculator(adapter, headerProvider));
    }

    @Deprecated
    public StickyHeadersItemDecoration(StickyHeadersAdapter adapter, HeaderRenderer headerRenderer, HeaderProvider headerProvider, HeaderPositionCalculator headerPositionCalculator) {
        this.stickyHeadersAdapter = adapter;
        this.headerProvider = headerProvider;
        this.renderer = headerRenderer;
        this.headerPositionCalculator = headerPositionCalculator;
    }

    public StickyHeadersItemDecoration(StickyHeadersAdapter adapter, HeaderRenderer headerRenderer, HeaderPositionCalculator headerPositionCalculator) {
        this.stickyHeadersAdapter = adapter;
        this.headerProvider = headerPositionCalculator.getHeaderProvider();
        this.renderer = headerRenderer;
        this.headerPositionCalculator = headerPositionCalculator;
    }

    public StickyHeadersItemDecoration(StickyHeadersAdapter adapter, int marginTop) {
        this(adapter, new HeaderRenderer(), new HeaderPositionCalculator(adapter, new HeaderProvider(adapter), marginTop));
    }

    public void setTopView(View topView) {
        this.headerPositionCalculator.setTopView(topView);
    }

    public void setTopViewOffset(int topViewOffset) {
        this.headerPositionCalculator.setTopViewOffset(topViewOffset);
    }

    public void onDrawOver(Canvas canvas, RecyclerView parent, RecyclerView.State state) {
        View header;
        super.onDrawOver(canvas, parent, state);
        if (parent.getChildCount() <= 0 || this.stickyHeadersAdapter.getItemCount() <= 0) {
            return;
        }
        for (int i = 0; i < parent.getChildCount(); i++) {
            View childAt = parent.getChildAt(i);
            int childAdapterPosition = parent.getChildAdapterPosition(childAt);
            if (childAdapterPosition != -1 && this.headerPositionCalculator.hasStickyHeader(parent, childAt, childAdapterPosition) && (header = this.headerProvider.getHeader(parent, childAdapterPosition)) != null) {
                this.renderer.drawHeader(parent, canvas, header, this.headerPositionCalculator.getHeaderBounds(parent, header, childAt, childAdapterPosition));
                return;
            }
        }
    }

    public void invalidateHeaders() {
        this.headerProvider.invalidate();
    }
}
