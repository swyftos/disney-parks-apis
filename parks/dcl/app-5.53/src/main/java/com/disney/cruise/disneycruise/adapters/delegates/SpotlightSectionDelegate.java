package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.model.SpotlightsDashboardItem;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.view.SpotlightCardsCarousel;
import com.go.disney.disneycruise.onboard.feature.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class SpotlightSectionDelegate implements DelegateAdapter<ViewHolder, SpotlightsDashboardItem> {
    private SpotlightCardsCarousel.OnInteractionListener listener;
    private int position = -1;

    public SpotlightSectionDelegate(SpotlightCardsCarousel.OnInteractionListener listener) {
        this.listener = listener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, SpotlightsDashboardItem item) {
        holder.bind(item);
    }

    public void setSpotLightPosition(int position) {
        this.position = position;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final SpotlightCardsCarousel spotlightCardsCarousel;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_dashboard_spotlight_section, parent, false));
            SpotlightCardsCarousel spotlightCardsCarouselFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.spotlightCardsCarousel);
            this.spotlightCardsCarousel = spotlightCardsCarouselFindViewById;
            spotlightCardsCarouselFindViewById.setOnInteractionListener(SpotlightSectionDelegate.this.listener);
        }

        public void bind(SpotlightsDashboardItem spotlightsDashboardItem) {
            this.spotlightCardsCarousel.setPlaceHolderImageIdForShip(spotlightsDashboardItem.getPlaceHolderImageIdForShip());
            this.spotlightCardsCarousel.setSpotlightCards(spotlightsDashboardItem.getSpotlightItemList());
            this.spotlightCardsCarousel.setSpotlightPosition(SpotlightSectionDelegate.this.position);
        }
    }
}
