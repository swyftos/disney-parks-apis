package com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo;

import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class SpotlightSectionItem {
    private int placeHolderImageIdForShip;
    private List<SpotlightItem> spotlightItemList;

    public SpotlightSectionItem(List<SpotlightItem> spotlightItemList, int placeHolderImageIdForShip) {
        this.spotlightItemList = spotlightItemList;
        this.placeHolderImageIdForShip = placeHolderImageIdForShip;
    }

    public List<SpotlightItem> getSpotlightItemList() {
        return this.spotlightItemList;
    }

    public int getPlaceHolderImageIdForShip() {
        return this.placeHolderImageIdForShip;
    }
}
