package k60;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import u80.g;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class d extends RecyclerView.p {
    private final g mAdapter;
    private final b mHeaderPositionCalculator;
    private final u80.c mHeaderProvider;
    private final c mRenderer;

    public d(g gVar) {
        this(gVar, new a());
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
            if (iX0 != -1 && this.mHeaderPositionCalculator.e(recyclerView, childAt, iX0) && (viewA = this.mHeaderProvider.a(recyclerView, iX0)) != null) {
                this.mRenderer.a(recyclerView, canvas, viewA, this.mHeaderPositionCalculator.c(recyclerView, viewA, childAt, iX0));
            }
        }
    }

    private d(g gVar, a aVar) {
        this(gVar, aVar, new c(aVar), new u80.c(gVar));
    }

    private d(g gVar, a aVar, c cVar, u80.c cVar2) {
        this(gVar, cVar, cVar2, new b(gVar, cVar2, aVar));
    }

    private d(g gVar, c cVar, u80.c cVar2, b bVar) {
        this.mAdapter = gVar;
        this.mHeaderProvider = cVar2;
        this.mRenderer = cVar;
        this.mHeaderPositionCalculator = bVar;
    }
}
