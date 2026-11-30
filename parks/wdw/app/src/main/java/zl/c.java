package zl;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.sticky_header.l;

/* JADX INFO: loaded from: classes33.dex */
public class c extends RecyclerView.p {
    private final l mAdapter;
    private final a mHeaderPositionCalculator;
    private final b mHeaderProvider;
    private final yl.b mRenderer;

    public c(l lVar) {
        this(lVar, new yl.a());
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
            if (childAdapterPosition != -1 && this.mHeaderPositionCalculator.e(recyclerView, childAt, childAdapterPosition) && (viewA = this.mHeaderProvider.a(recyclerView, childAdapterPosition)) != null) {
                this.mRenderer.a(recyclerView, canvas, viewA, this.mHeaderPositionCalculator.c(recyclerView, viewA, childAt, childAdapterPosition));
            }
        }
    }

    public void setTopView(View view) {
        this.mHeaderPositionCalculator.h(view);
    }

    private c(l lVar, yl.a aVar) {
        this(lVar, aVar, new yl.b(aVar), new b(lVar));
    }

    private c(l lVar, yl.a aVar, yl.b bVar, b bVar2) {
        this(lVar, bVar, bVar2, new a(lVar, bVar2, aVar));
    }

    private c(l lVar, yl.b bVar, b bVar2, a aVar) {
        this.mAdapter = lVar;
        this.mHeaderProvider = bVar2;
        this.mRenderer = bVar;
        this.mHeaderPositionCalculator = aVar;
    }
}
