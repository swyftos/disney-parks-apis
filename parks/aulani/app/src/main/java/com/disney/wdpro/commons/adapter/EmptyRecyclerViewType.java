package com.disney.wdpro.commons.adapter;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class EmptyRecyclerViewType implements RecyclerViewType {
    private final int viewType;

    public EmptyRecyclerViewType(int i) {
        this.viewType = i;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return this.viewType;
    }
}
