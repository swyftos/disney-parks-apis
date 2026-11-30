package com.disney.wdpro.support.recyclerview;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.AnalyticsModel;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.support.util.ViewUtil;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class RecyclerViewUtil {
    private RecyclerViewUtil() {
        throw new IllegalStateException("Utility class");
    }

    public static RecyclerViewClickListener extractRecyclerViewClickListener(final RecyclerView.ViewHolder holder) {
        return extractRecyclerViewClickListener(holder.itemView);
    }

    public static RecyclerViewClickListener extractRecyclerViewClickListener(final View view) {
        RecyclerViewClickListener recyclerViewClickListenerExtractActivityFromContext = ViewUtil.extractActivityFromContext(view.getContext());
        Preconditions.checkArgument(recyclerViewClickListenerExtractActivityFromContext instanceof RecyclerViewClickListener, "The Activity should implement RecyclerViewClickListener.");
        return recyclerViewClickListenerExtractActivityFromContext;
    }

    public static void addRecyclerViewClickListener(final View view, final RecyclerViewType recyclerViewType, final RecyclerViewNavigationEntryProvider navigationEntryProvider, final RecyclerViewAnalyticsModelProvider analyticsModelProvider, final View.OnClickListener onClickListener) {
        addRecyclerViewClickListener(view, recyclerViewType, navigationEntryProvider.getNavigationEntry(recyclerViewType), analyticsModelProvider == null ? null : analyticsModelProvider.getCardAnalyticsModel(recyclerViewType), onClickListener);
    }

    public static void addRecyclerViewClickListener(final View view, final RecyclerViewType recyclerViewType, final NavigationEntry navigationEntry, final AnalyticsModel analyticsModel, final View.OnClickListener onClickListener) {
        final RecyclerViewClickListener recyclerViewClickListenerExtractRecyclerViewClickListener = extractRecyclerViewClickListener(view);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.recyclerview.RecyclerViewUtil$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RecyclerViewUtil.lambda$addRecyclerViewClickListener$0(recyclerViewClickListenerExtractRecyclerViewClickListener, navigationEntry, recyclerViewType, analyticsModel, onClickListener, view2);
            }
        });
    }

    static /* synthetic */ void lambda$addRecyclerViewClickListener$0(RecyclerViewClickListener recyclerViewClickListener, NavigationEntry navigationEntry, RecyclerViewType recyclerViewType, AnalyticsModel analyticsModel, View.OnClickListener onClickListener, View view) {
        recyclerViewClickListener.onItemClicked(navigationEntry, recyclerViewType);
        if (analyticsModel != null) {
            recyclerViewClickListener.onAnalyticsModelFired(analyticsModel);
        }
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
