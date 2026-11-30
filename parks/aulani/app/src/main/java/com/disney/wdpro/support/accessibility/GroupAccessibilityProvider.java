package com.disney.wdpro.support.accessibility;

import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface GroupAccessibilityProvider<I extends RecyclerViewType> {
    int positionInGroup(I recyclerViewType);

    int size(I recyclerViewType);
}
