package com.disney.wdpro.support.recyclerview;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.AnalyticsModel;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.commons.navigation.NavigationExecutor;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface RecyclerViewClickListener extends NavigationExecutor {
    void onAnalyticsModelFired(AnalyticsModel analyticsModel);

    void onItemClicked(NavigationEntry navigationEntry, RecyclerViewType recyclerViewType);
}
