package com.go.disney.disneycruise.onboard.feature.dashboard.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.view.SpotlightCardsCarousel;
import com.go.disney.disneycruise.onboard.feature.R;
import com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo.SpotlightSectionItem;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
            SpotlightCardsCarousel spotlightCardsCarousel = (SpotlightCardsCarousel) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.spotlightCardsCarousel);
            this.spotlightCardsCarousel = spotlightCardsCarousel;
            spotlightCardsCarousel.setOnInteractionListener(SpotlightSectionDelegate.this.listener);
        }

        public void bind(SpotlightSectionItem spotlightSectionItem) {
            this.spotlightCardsCarousel.setPlaceHolderImageIdForShip(spotlightSectionItem.getPlaceHolderImageIdForShip());
            this.spotlightCardsCarousel.setSpotlightCards(spotlightSectionItem.getSpotlightItemList());
        }
    }
}
