package com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.adapter;

import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class SpotlightCardsCarouselAdapter extends MultiViewTypeAdapter {
    private static final int SPOTLIGHTS_LIMIT = 8;
    private SpotlightCardDelegate spotlightCardDelegate;

    public SpotlightCardsCarouselAdapter() {
        SpotlightCardDelegate spotlightCardDelegate = new SpotlightCardDelegate();
        this.spotlightCardDelegate = spotlightCardDelegate;
        putDelegate(0, spotlightCardDelegate);
    }

    public void setSpotlightItems(List<SpotlightItem> spotlightItems) {
        if (spotlightItems.size() > 8) {
            spotlightItems = spotlightItems.subList(0, 8);
        }
        setItemList(0, spotlightItems);
    }

    public void setOnSpotlightCardClickListener(SpotlightCardDelegate.OnSpotlightCardClickListener listener) {
        this.spotlightCardDelegate.setListener(listener);
    }

    public void setPlaceHolderImageIdForShip(int placeHolderImageIdForShip) {
        this.spotlightCardDelegate.setPlaceHolderImageIdForShip(placeHolderImageIdForShip);
    }

    private static final class ViewType {
        static final int SPOTLIGHT_ITEM = 0;

        private ViewType() {
        }
    }
}
