package u80;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class c {
    private final g adapter;
    private final SparseArray<WeakReference<RecyclerView.f0>> headerViews = new SparseArray<>();

    public c(g gVar) {
        this.adapter = gVar;
    }

    public View a(RecyclerView recyclerView, int i) {
        int headerType = this.adapter.getHeaderType(i);
        WeakReference<RecyclerView.f0> weakReference = this.headerViews.get(headerType);
        if (weakReference != null && weakReference.get() != null) {
            return weakReference.get().itemView;
        }
        if (headerType == -1) {
            return null;
        }
        RecyclerView.f0 f0VarOnCreateViewHolder = this.adapter.onCreateViewHolder(recyclerView, headerType);
        this.adapter.onBindStickyHeaderViewHolder(f0VarOnCreateViewHolder, headerType);
        View view = f0VarOnCreateViewHolder.itemView;
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        }
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), recyclerView.getPaddingLeft() + recyclerView.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 0), recyclerView.getPaddingTop() + recyclerView.getPaddingBottom(), view.getLayoutParams().height));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        this.headerViews.put(headerType, new WeakReference<>(f0VarOnCreateViewHolder));
        return view;
    }

    public void b() {
        this.headerViews.clear();
    }

    public void c(int i) {
        int headerType = this.adapter.getHeaderType(i);
        WeakReference<RecyclerView.f0> weakReference = this.headerViews.get(headerType);
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.adapter.onBindStickyHeaderViewHolder(weakReference.get(), headerType);
    }

    public void d(int i) {
        int headerType = this.adapter.getHeaderType(i);
        WeakReference<RecyclerView.f0> weakReference = this.headerViews.get(headerType);
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.adapter.onBindHeaderViewHolder(weakReference.get(), headerType);
    }
}
