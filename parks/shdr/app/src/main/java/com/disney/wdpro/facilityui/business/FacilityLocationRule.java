package com.disney.wdpro.facilityui.business;

import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.Property;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.google.common.base.Strings;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityLocationRule {
    private List<Property> themeParks;

    @Inject
    public FacilityLocationRule(List<Property> list) {
        List<Property> themeParks = PropertyUtil.getThemeParks(list);
        this.themeParks = themeParks;
        if (themeParks.isEmpty()) {
            throw new IllegalStateException("App has no theme parks");
        }
    }

    private static String getLocationForMultiParks(FinderItem finderItem, boolean z) {
        String ancestorThemePark = finderItem.getAncestorThemePark();
        if (z && !Strings.isNullOrEmpty(finderItem.getAncestorThemePark()) && !Strings.isNullOrEmpty(finderItem.getAncestorLand())) {
            ancestorThemePark = finderItem.getAncestorThemePark() + "\n" + finderItem.getAncestorLand();
        }
        return (String) FinderAdapterUtils.either(ancestorThemePark, finderItem.getAncestorResort(), finderItem.getAncestorEntertainmentVenue(), finderItem.getAncestorWaterPark(), finderItem.getAncestorResortArea(), "");
    }

    private static String getLocationForMultipleFacilities(FinderItem finderItem) {
        return (String) FinderAdapterUtils.either(finderItem.getAncestorLand(), finderItem.getAncestorThemePark(), finderItem.getAncestorWaterPark(), finderItem.getAncestorResort(), finderItem.getAncestorEntertainmentVenue(), finderItem.getAncestorDestination(), "");
    }

    private static String getLocationForSinglePark(FinderItem finderItem) {
        return (String) FinderAdapterUtils.either(finderItem.getAncestorLand(), finderItem.getAncestorEntertainmentVenue(), finderItem.getAncestorResort(), finderItem.getAncestorThemePark(), finderItem.getAncestorDestination(), "");
    }

    public String getLocationString(FinderItem finderItem) {
        return this.themeParks.size() == 1 ? getLocationForSinglePark(finderItem) : getLocationForMultiParks(finderItem, false);
    }

    public String getLocationString(FinderItem finderItem, boolean z) {
        if (finderItem.getFacilityType().getType() == FacilityType.FacilityTypes.GUEST_SERVICES) {
            return "";
        }
        if (z) {
            return getLocationForMultipleFacilities(finderItem);
        }
        return this.themeParks.size() > 1 ? getLocationForMultiParks(finderItem, true) : getLocationForSinglePark(finderItem);
    }
}
