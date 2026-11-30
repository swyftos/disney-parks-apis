package com.disney.wdpro.support.sticky_header;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class HeaderProvider {
    private final StickyHeadersAdapter adapter;
    private final SparseArray<WeakReference<RecyclerView.ViewHolder>> headerViews = new SparseArray<>();

    public HeaderProvider(StickyHeadersAdapter adapter) {
        this.adapter = adapter;
    }

    public View getHeader(RecyclerView parent, int position) {
        int headerType = this.adapter.getHeaderType(position);
        WeakReference<RecyclerView.ViewHolder> weakReference = this.headerViews.get(headerType);
        if (weakReference != null && weakReference.get() != null) {
            return weakReference.get().itemView;
        }
        if (headerType == -1) {
            return null;
        }
        RecyclerView.ViewHolder viewHolderOnCreateViewHolder = this.adapter.onCreateViewHolder(parent, headerType);
        this.adapter.onBindStickyHeaderViewHolder(viewHolderOnCreateViewHolder, headerType);
        View view = viewHolderOnCreateViewHolder.itemView;
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        }
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(parent.getWidth(), 1073741824), parent.getPaddingLeft() + parent.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(parent.getHeight(), 0), parent.getPaddingTop() + parent.getPaddingBottom(), view.getLayoutParams().height));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        this.headerViews.put(headerType, new WeakReference<>(viewHolderOnCreateViewHolder));
        return view;
    }

    public void invalidate() {
        this.headerViews.clear();
    }

    public void updateHeaderStock(int position) {
        int headerType = this.adapter.getHeaderType(position);
        WeakReference<RecyclerView.ViewHolder> weakReference = this.headerViews.get(headerType);
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.adapter.onBindHeaderViewHolder(weakReference.get(), headerType);
    }

    public void updateHeader(int position) {
        int headerType = this.adapter.getHeaderType(position);
        WeakReference<RecyclerView.ViewHolder> weakReference = this.headerViews.get(headerType);
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.adapter.onBindStickyHeaderViewHolder(weakReference.get(), headerType);
    }
}
