package com.disney.wdpro.support.recyclerview;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.AnalyticsModel;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.support.views.DebouncedOnClickListener;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ClickableDelegateDecorator extends DelegateAdapterDecorator {
    private static final int DOUBLE_TAP_PROTECTION = 200;
    private final RecyclerViewNavigationEntryProvider clickNavigationEntryProvider;
    private final RecyclerViewAnalyticsModelProvider recyclerViewAnalyticsModelProvider;

    public ClickableDelegateDecorator(Builder builder) {
        super(builder.delegateAdapter);
        this.clickNavigationEntryProvider = builder.clickNavigationEntryProvider;
        this.recyclerViewAnalyticsModelProvider = builder.recyclerViewAnalyticsModelProvider;
    }

    @Override // com.disney.wdpro.support.recyclerview.DelegateAdapterDecorator
    public void onBindViewHolder(final RecyclerView.ViewHolder holder, final RecyclerViewType item) {
        super.onBindViewHolder(holder, item);
        holder.itemView.setOnClickListener(null);
        if (this.clickNavigationEntryProvider != null) {
            final RecyclerViewClickListener recyclerViewClickListenerExtractRecyclerViewClickListener = RecyclerViewUtil.extractRecyclerViewClickListener(holder);
            holder.itemView.setOnClickListener(new DebouncedOnClickListener(200L) { // from class: com.disney.wdpro.support.recyclerview.ClickableDelegateDecorator.1
                @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
                public void onDebouncedClick(View v) {
                    AnalyticsModel cardAnalyticsModel;
                    NavigationEntry navigationEntry = ClickableDelegateDecorator.this.clickNavigationEntryProvider.getNavigationEntry(item);
                    if (navigationEntry != null) {
                        recyclerViewClickListenerExtractRecyclerViewClickListener.onItemClicked(navigationEntry, item);
                        if (ClickableDelegateDecorator.this.recyclerViewAnalyticsModelProvider == null || (cardAnalyticsModel = ClickableDelegateDecorator.this.recyclerViewAnalyticsModelProvider.getCardAnalyticsModel(item)) == null) {
                            return;
                        }
                        recyclerViewClickListenerExtractRecyclerViewClickListener.onAnalyticsModelFired(cardAnalyticsModel);
                    }
                }
            });
        }
    }

    public static class Builder {
        private RecyclerViewNavigationEntryProvider clickNavigationEntryProvider;
        private final DelegateAdapter delegateAdapter;
        private RecyclerViewAnalyticsModelProvider recyclerViewAnalyticsModelProvider;

        public Builder(final DelegateAdapter delegateAdapter) {
            this.delegateAdapter = delegateAdapter;
        }

        public Builder withClickNavigationEntryProvider(RecyclerViewNavigationEntryProvider recyclerViewNavigationEntryProvider) {
            this.clickNavigationEntryProvider = recyclerViewNavigationEntryProvider;
            return this;
        }

        public Builder withAnalyticsModelProvider(RecyclerViewAnalyticsModelProvider recyclerViewAnalyticsModelProvider) {
            this.recyclerViewAnalyticsModelProvider = recyclerViewAnalyticsModelProvider;
            return this;
        }

        public ClickableDelegateDecorator build() {
            return new ClickableDelegateDecorator(this);
        }
    }
}
