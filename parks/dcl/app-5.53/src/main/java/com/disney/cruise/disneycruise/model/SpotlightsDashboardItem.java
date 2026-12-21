package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo.SpotlightSectionItem;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class SpotlightsDashboardItem extends SpotlightSectionItem implements RecyclerViewType {
    public SpotlightsDashboardItem(List<SpotlightItem> spotlightItemList, int placeHolderImageIdForShip) {
        super(spotlightItemList, placeHolderImageIdForShip);
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return ViewType.SPOTLIGHT_DASHBOARD_ITEM.ordinal();
    }
}
