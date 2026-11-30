package com.disney.wdpro.virtualqueue.ui.sticky_headers;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.sticky_header.c;
import com.disney.wdpro.support.sticky_header.l;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class StickyHeadersItemDecoration extends RecyclerView.p {
    private final l mAdapter;
    private final HeaderPositionCalculator mHeaderPositionCalculator;
    private final c mHeaderProvider;
    private final HeaderRenderer mRenderer;

    public StickyHeadersItemDecoration(l lVar) {
        this(lVar, new DimensionCalculator());
    }

    public void invalidateHeaders() {
        this.mHeaderProvider.b();
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        View viewA;
        super.onDrawOver(canvas, recyclerView, c0Var);
        if (recyclerView.getChildCount() <= 0 || this.mAdapter.getItemCount() <= 0) {
            return;
        }
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
            if (childAdapterPosition != -1 && this.mHeaderPositionCalculator.hasStickyHeader(recyclerView, childAt, childAdapterPosition) && (viewA = this.mHeaderProvider.a(recyclerView, childAdapterPosition)) != null) {
                this.mRenderer.drawHeader(recyclerView, canvas, viewA, this.mHeaderPositionCalculator.getHeaderBounds(recyclerView, viewA, childAt, childAdapterPosition));
            }
        }
    }

    public void setTopView(View view) {
        this.mHeaderPositionCalculator.setTopView(view);
    }

    public void setTopViewOffset(int i) {
        this.mHeaderPositionCalculator.setTopViewOffset(i);
    }

    private StickyHeadersItemDecoration(l lVar, DimensionCalculator dimensionCalculator) {
        this(lVar, dimensionCalculator, new HeaderRenderer(dimensionCalculator), new c(lVar));
    }

    private StickyHeadersItemDecoration(l lVar, DimensionCalculator dimensionCalculator, HeaderRenderer headerRenderer, c cVar) {
        this(lVar, headerRenderer, cVar, new HeaderPositionCalculator(lVar, cVar, dimensionCalculator));
    }

    private StickyHeadersItemDecoration(l lVar, HeaderRenderer headerRenderer, c cVar, HeaderPositionCalculator headerPositionCalculator) {
        this.mAdapter = lVar;
        this.mHeaderProvider = cVar;
        this.mRenderer = headerRenderer;
        this.mHeaderPositionCalculator = headerPositionCalculator;
    }
}
