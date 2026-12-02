package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo.SpotlightSectionItem;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class SpotlightsDashboardItem extends SpotlightSectionItem implements RecyclerViewType {
    public SpotlightsDashboardItem(List<SpotlightItem> spotlightItemList, int placeHolderImageIdForShip) {
        super(spotlightItemList, placeHolderImageIdForShip);
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return ViewType.SPOTLIGHT_DASHBOARD_ITEM.ordinal();
    }
}
