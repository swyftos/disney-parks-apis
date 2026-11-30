package com.go.disney.disneycruise.onboard.feature.dashboard.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.view.SpotlightCardsCarousel;
import com.go.disney.disneycruise.onboard.feature.R;
import com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo.SpotlightSectionItem;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: classes5.dex */
public class SpotlightSectionDelegate implements Delegate<ViewHolder, SpotlightSectionItem> {
    private SpotlightCardsCarousel.OnInteractionListener listener;

    public void setOnInteractionListener(SpotlightCardsCarousel.OnInteractionListener listener) {
        this.listener = listener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, SpotlightSectionItem item) {
        holder.bind(item);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final SpotlightCardsCarousel spotlightCardsCarousel;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_dashboard_spotlight_section, parent, false));
            SpotlightCardsCarousel spotlightCardsCarousel = (SpotlightCardsCarousel) this.itemView.findViewById(R.id.spotlightCardsCarousel);
            this.spotlightCardsCarousel = spotlightCardsCarousel;
            spotlightCardsCarousel.setOnInteractionListener(SpotlightSectionDelegate.this.listener);
        }

        public void bind(SpotlightSectionItem spotlightSectionItem) {
            this.spotlightCardsCarousel.setPlaceHolderImageIdForShip(spotlightSectionItem.getPlaceHolderImageIdForShip());
            this.spotlightCardsCarousel.setSpotlightCards(spotlightSectionItem.getSpotlightItemList());
        }
    }
}
