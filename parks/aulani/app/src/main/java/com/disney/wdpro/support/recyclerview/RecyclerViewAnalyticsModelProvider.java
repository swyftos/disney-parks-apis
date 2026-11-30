package com.disney.wdpro.support.recyclerview;

import com.disney.wdpro.analytics.AnalyticsModel;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface RecyclerViewAnalyticsModelProvider<T extends RecyclerViewType> {
    AnalyticsModel getCardAnalyticsModel(T model);
}
