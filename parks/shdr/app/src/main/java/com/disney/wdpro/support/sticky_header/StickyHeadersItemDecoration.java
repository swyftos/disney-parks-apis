package com.disney.wdpro.support.sticky_header;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class StickyHeadersItemDecoration extends RecyclerView.ItemDecoration {
    private final HeaderPositionCalculator headerPositionCalculator;
    private final HeaderProvider headerProvider;
    private boolean isOnlyFirstHasStickyHeader;
    private final HeaderRenderer renderer;
    private final StickyHeadersAdapter stickyHeadersAdapter;

    public StickyHeadersItemDecoration(StickyHeadersAdapter stickyHeadersAdapter) {
        this(stickyHeadersAdapter, new HeaderRenderer(), new HeaderProvider(stickyHeadersAdapter));
    }

    public StickyHeadersItemDecoration(StickyHeadersAdapter stickyHeadersAdapter, HeaderRenderer headerRenderer, HeaderProvider headerProvider) {
        this(stickyHeadersAdapter, headerRenderer, headerProvider, new HeaderPositionCalculator(stickyHeadersAdapter, headerProvider));
    }

    public StickyHeadersItemDecoration(StickyHeadersAdapter stickyHeadersAdapter, HeaderRenderer headerRenderer, HeaderProvider headerProvider, HeaderPositionCalculator headerPositionCalculator) {
        this.stickyHeadersAdapter = stickyHeadersAdapter;
        this.headerProvider = headerProvider;
        this.renderer = headerRenderer;
        this.headerPositionCalculator = headerPositionCalculator;
    }

    public void invalidateHeaders() {
        this.headerProvider.invalidate();
    }

    public void isOnlyFirstHasStickyHeader(boolean z) {
        this.isOnlyFirstHasStickyHeader = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        View header;
        super.onDrawOver(canvas, recyclerView, state);
        if (recyclerView.getChildCount() <= 0 || this.stickyHeadersAdapter.getItemCount() <= 0) {
            return;
        }
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
            if (childAdapterPosition != -1 && this.headerPositionCalculator.hasStickyHeader(recyclerView, childAt, childAdapterPosition) && (header = this.headerProvider.getHeader(recyclerView, childAdapterPosition)) != null) {
                this.renderer.drawHeader(recyclerView, canvas, header, this.headerPositionCalculator.getHeaderBounds(recyclerView, header, childAt, childAdapterPosition));
                if (this.isOnlyFirstHasStickyHeader) {
                    return;
                }
            }
        }
    }

    public void setTopView(View view) {
        this.headerPositionCalculator.setTopView(view);
    }

    public void setTopViewOffset(int i) {
        this.headerPositionCalculator.setTopViewOffset(i);
    }
}
