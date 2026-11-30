package com.disney.wdpro.support.sticky_header;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class m extends RecyclerView.p {
    private final b headerPositionCalculator;
    private final c headerProvider;
    private final d renderer;
    private final l stickyHeadersAdapter;

    public m(l lVar) {
        this((l<RecyclerView.g0>) lVar, new d(), new c(lVar));
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        View viewA;
        super.onDrawOver(canvas, recyclerView, c0Var);
        if (recyclerView.getChildCount() <= 0 || this.stickyHeadersAdapter.getItemCount() <= 0) {
            return;
        }
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
            if (childAdapterPosition != -1 && this.headerPositionCalculator.f(recyclerView, childAt, childAdapterPosition) && (viewA = this.headerProvider.a(recyclerView, childAdapterPosition)) != null) {
                this.renderer.a(recyclerView, canvas, viewA, this.headerPositionCalculator.c(recyclerView, viewA, childAt, childAdapterPosition));
                return;
            }
        }
    }

    public m(l<RecyclerView.g0> lVar, d dVar, c cVar) {
        this(lVar, dVar, new b(lVar, cVar));
    }

    public m(l lVar, d dVar, b bVar) {
        this.stickyHeadersAdapter = lVar;
        this.headerProvider = bVar.d();
        this.renderer = dVar;
        this.headerPositionCalculator = bVar;
    }

    public m(l lVar, int i) {
        this(lVar, new d(), new b(lVar, new c(lVar), i));
    }
}
