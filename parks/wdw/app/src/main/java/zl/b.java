package zl;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.sticky_header.l;

/* JADX INFO: loaded from: classes33.dex */
public class b {
    private final l adapter;
    private final SparseArray<RecyclerView.g0> headerViews = new SparseArray<>();

    public b(l lVar) {
        this.adapter = lVar;
    }

    public View a(RecyclerView recyclerView, int i) {
        int headerType = this.adapter.getHeaderType(i);
        RecyclerView.g0 g0Var = this.headerViews.get(headerType);
        if (g0Var != null) {
            return g0Var.itemView;
        }
        if (headerType == -1) {
            return null;
        }
        RecyclerView.g0 g0VarOnCreateViewHolder = this.adapter.onCreateViewHolder(recyclerView, headerType);
        this.adapter.onBindStickyHeaderViewHolder(g0VarOnCreateViewHolder, headerType);
        View view = g0VarOnCreateViewHolder.itemView;
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        }
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), recyclerView.getPaddingLeft() + recyclerView.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 0), recyclerView.getPaddingTop() + recyclerView.getPaddingBottom(), view.getLayoutParams().height));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        this.headerViews.put(headerType, g0VarOnCreateViewHolder);
        return view;
    }

    public void b(int i) {
        int headerType = this.adapter.getHeaderType(i);
        RecyclerView.g0 g0Var = this.headerViews.get(headerType);
        if (g0Var != null) {
            this.adapter.onBindStickyHeaderViewHolder(g0Var, headerType);
        }
    }

    public void c(int i) {
        int headerType = this.adapter.getHeaderType(i);
        RecyclerView.g0 g0Var = this.headerViews.get(headerType);
        if (g0Var != null) {
            this.adapter.onBindHeaderViewHolder(g0Var, headerType);
        }
    }
}
