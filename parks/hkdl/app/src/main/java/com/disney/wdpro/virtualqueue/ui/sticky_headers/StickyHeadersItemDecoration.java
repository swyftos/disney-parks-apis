package com.disney.wdpro.virtualqueue.ui.sticky_headers;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import u80.c;
import u80.g;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class StickyHeadersItemDecoration extends RecyclerView.p {
    private final g mAdapter;
    private final HeaderPositionCalculator mHeaderPositionCalculator;
    private final c mHeaderProvider;
    private final HeaderRenderer mRenderer;

    public StickyHeadersItemDecoration(g gVar) {
        this(gVar, new DimensionCalculator());
    }

    public void invalidateHeaders() {
        this.mHeaderProvider.b();
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.b0 b0Var) {
        View viewA;
        super.onDrawOver(canvas, recyclerView, b0Var);
        if (recyclerView.getChildCount() <= 0 || this.mAdapter.getItemCount() <= 0) {
            return;
        }
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            int iX0 = recyclerView.x0(childAt);
            if (iX0 != -1 && this.mHeaderPositionCalculator.hasStickyHeader(recyclerView, childAt, iX0) && (viewA = this.mHeaderProvider.a(recyclerView, iX0)) != null) {
                this.mRenderer.drawHeader(recyclerView, canvas, viewA, this.mHeaderPositionCalculator.getHeaderBounds(recyclerView, viewA, childAt, iX0));
            }
        }
    }

    public void setTopView(View view) {
        this.mHeaderPositionCalculator.setTopView(view);
    }

    public void setTopViewOffset(int i) {
        this.mHeaderPositionCalculator.setTopViewOffset(i);
    }

    private StickyHeadersItemDecoration(g gVar, DimensionCalculator dimensionCalculator) {
        this(gVar, dimensionCalculator, new HeaderRenderer(dimensionCalculator), new c(gVar));
    }

    private StickyHeadersItemDecoration(g gVar, DimensionCalculator dimensionCalculator, HeaderRenderer headerRenderer, c cVar) {
        this(gVar, headerRenderer, cVar, new HeaderPositionCalculator(gVar, cVar, dimensionCalculator));
    }

    private StickyHeadersItemDecoration(g gVar, HeaderRenderer headerRenderer, c cVar, HeaderPositionCalculator headerPositionCalculator) {
        this.mAdapter = gVar;
        this.mHeaderProvider = cVar;
        this.mRenderer = headerRenderer;
        this.mHeaderPositionCalculator = headerPositionCalculator;
    }
}
