package com.disney.wdpro.facilityui.analytics;

import com.disney.wdpro.facilityui.model.FacilityAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FinderItemTrackable {
    private final FinderItem finderItem;

    public FinderItemTrackable(FinderItem finderItem) {
        this.finderItem = (FinderItem) Preconditions.checkNotNull(finderItem);
    }

    public Map<String, String> getFinderTrackableAttributes() {
        HashMap map = new HashMap();
        map.put(AnalyticsConstants.PAGE_DETAIL_NAME, this.finderItem.getName());
        map.put("entity.type", this.finderItem.getFacilityType().name());
        map.put("onesourceid", this.finderItem.getId().split(Constants.SEMICOLON_STRING)[0]);
        map.put("link.category", "Finder");
        return map;
    }

    public Map<String, String> getTrackableAttributes() {
        HashMap map = new HashMap();
        map.put(AnalyticsConstants.PAGE_DETAIL_NAME, this.finderItem.getName());
        map.put("entity.type", this.finderItem.getFacilityType().name());
        map.put("onesourceid", this.finderItem.getId().split(Constants.SEMICOLON_STRING)[0]);
        map.put("link.category", FacilityAnalyticsConstants.ANALYTICS_FINDER_DETAIL);
        return map;
    }
}
