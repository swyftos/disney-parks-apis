package com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo;

import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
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
