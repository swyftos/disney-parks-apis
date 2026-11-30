package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectBean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005¨\u0006\u0006"}, d2 = {"toViewTypeWrapper", "Lcom/disney/wdpro/facilityui/model/ViewTypeWrapper;", "", "toNavigationSelectBean", "Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectBean;", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData;", "facility-ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class NavigationRecycleViewDataKt {
    public static final NavigationSelectBean toNavigationSelectBean(NavigationRecycleViewData navigationRecycleViewData) {
        Intrinsics.checkNotNullParameter(navigationRecycleViewData, "<this>");
        if (navigationRecycleViewData instanceof NavigationRecycleViewData.MyLocationData) {
            return new NavigationSelectBean(((NavigationRecycleViewData.MyLocationData) navigationRecycleViewData).getLatLng(), null, null, 6, null);
        }
        if (navigationRecycleViewData instanceof NavigationRecycleViewData.FacilityData) {
            return new NavigationSelectBean(null, null, ((NavigationRecycleViewData.FacilityData) navigationRecycleViewData).getFinderItem(), 3, null);
        }
        if (navigationRecycleViewData instanceof NavigationRecycleViewData.SuggestionData) {
            return new NavigationSelectBean(null, ((NavigationRecycleViewData.SuggestionData) navigationRecycleViewData).getSuggestionItem(), null, 5, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
    public static final ViewTypeWrapper toViewTypeWrapper(int i) {
        for (ViewTypeWrapper viewTypeWrapper : ViewTypeWrapper.values()) {
            if (i == viewTypeWrapper.getValue()) {
                if (viewTypeWrapper == null) {
                    return ViewTypeWrapper.FacilityViewType;
                }
                return viewTypeWrapper;
            }
        }
        viewTypeWrapper = null;
        if (viewTypeWrapper == null) {
            return ViewTypeWrapper.FacilityViewType;
        }
        return viewTypeWrapper;
    }
}
