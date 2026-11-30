package com.disney.wdpro.opp.dine.common.fade;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.recyclerview.fade.a;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class FadeRecyclerViewItems {
    private final RecyclerView.h adapter;
    protected FadeItemDecoration fadeItemDecoration;
    private a recyclerItemTouchListener;
    protected final RecyclerView recyclerView;

    public FadeRecyclerViewItems(RecyclerView recyclerView, RecyclerView.h hVar) {
        this.recyclerView = recyclerView;
        this.adapter = hVar;
    }

    public void disableItemsExcept(List<Integer> list, boolean z, boolean z2) {
        this.fadeItemDecoration = new FadeItemDecoration(this.recyclerView.getContext(), this.adapter, list);
        this.recyclerItemTouchListener = new a(z, z2);
        this.recyclerView.addItemDecoration(this.fadeItemDecoration);
        this.recyclerView.addOnItemTouchListener(this.recyclerItemTouchListener);
    }

    public void enableItems() {
        FadeItemDecoration fadeItemDecoration = this.fadeItemDecoration;
        if (fadeItemDecoration != null) {
            this.recyclerView.removeItemDecoration(fadeItemDecoration);
        }
        a aVar = this.recyclerItemTouchListener;
        if (aVar != null) {
            this.recyclerView.removeOnItemTouchListener(aVar);
        }
    }
}
