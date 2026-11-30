package com.disney.wdpro.support.recyclerview;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface RecyclerViewNavigationEntryProvider<T extends RecyclerViewType> {
    NavigationEntry getNavigationEntry(T recyclerViewType);
}
