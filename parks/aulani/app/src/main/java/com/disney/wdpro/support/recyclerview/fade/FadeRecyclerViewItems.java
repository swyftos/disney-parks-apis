package com.disney.wdpro.support.recyclerview.fade;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class FadeRecyclerViewItems {
    private final RecyclerView.Adapter adapter;
    protected FadeItemDecoration fadeItemDecoration;
    private ActionsItemTouchListener recyclerItemTouchListener;
    protected final RecyclerView recyclerView;

    public FadeRecyclerViewItems(RecyclerView recyclerView, RecyclerView.Adapter adapter) {
        this.recyclerView = recyclerView;
        this.adapter = adapter;
    }

    public void disableItemsExcept(List<Integer> positionsToIgnore, boolean disableClicks, boolean disableAllActions) {
        enableItems();
        this.fadeItemDecoration = new FadeItemDecoration(this.recyclerView.getContext(), this.adapter, positionsToIgnore);
        this.recyclerItemTouchListener = new ActionsItemTouchListener(disableClicks, disableAllActions);
        this.recyclerView.addItemDecoration(this.fadeItemDecoration);
        this.recyclerView.addOnItemTouchListener(this.recyclerItemTouchListener);
    }

    public void enableItems() {
        FadeItemDecoration fadeItemDecoration = this.fadeItemDecoration;
        if (fadeItemDecoration != null) {
            this.recyclerView.removeItemDecoration(fadeItemDecoration);
        }
        ActionsItemTouchListener actionsItemTouchListener = this.recyclerItemTouchListener;
        if (actionsItemTouchListener != null) {
            this.recyclerView.removeOnItemTouchListener(actionsItemTouchListener);
        }
    }
}
