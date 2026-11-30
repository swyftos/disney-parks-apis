package u80;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class h extends RecyclerView.p {
    private final b headerPositionCalculator;
    private final c headerProvider;
    private final d renderer;
    private final g stickyHeadersAdapter;

    public h(g gVar) {
        this((g<RecyclerView.f0>) gVar, new d(), new c(gVar));
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.b0 b0Var) {
        View viewA;
        super.onDrawOver(canvas, recyclerView, b0Var);
        if (recyclerView.getChildCount() <= 0 || this.stickyHeadersAdapter.getItemCount() <= 0) {
            return;
        }
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            int iX0 = recyclerView.x0(childAt);
            if (iX0 != -1 && this.headerPositionCalculator.f(recyclerView, childAt, iX0) && (viewA = this.headerProvider.a(recyclerView, iX0)) != null) {
                this.renderer.a(recyclerView, canvas, viewA, this.headerPositionCalculator.c(recyclerView, viewA, childAt, iX0));
                return;
            }
        }
    }

    public h(g<RecyclerView.f0> gVar, d dVar, c cVar) {
        this(gVar, dVar, new b(gVar, cVar));
    }

    public h(g gVar, d dVar, b bVar) {
        this.stickyHeadersAdapter = gVar;
        this.headerProvider = bVar.d();
        this.renderer = dVar;
        this.headerPositionCalculator = bVar;
    }
}
