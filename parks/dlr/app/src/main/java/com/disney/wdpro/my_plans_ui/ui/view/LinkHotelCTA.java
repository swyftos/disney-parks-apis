package com.disney.wdpro.my_plans_ui.ui.view;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import com.disney.wdpro.support.views.j;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Singleton
public class LinkHotelCTA extends j {
    private final k analyticsHelper;
    private LinkHotelCTANavigationEntry linkHotelCTANavigationEntry;

    public interface LinkHotelCTANavigationEntry {
        NavigationEntry getNavigationEntry();
    }

    @Inject
    public LinkHotelCTA(LinkHotelCTANavigationEntry linkHotelCTANavigationEntry, k kVar) {
        this.linkHotelCTANavigationEntry = linkHotelCTANavigationEntry;
        this.analyticsHelper = kVar;
    }

    public int contentDescriptionResource() {
        return R.string.accessibility_link_hotel_cta_txt;
    }

    public NavigationEntry getNavigationEntry() {
        this.analyticsHelper.e(MyPlansAnalytics.ACTION_LINK_A_HOTEL, new Map.Entry[]{MyPlansAnalytics.LINK_CATEGORY_MY_PLANS});
        return this.linkHotelCTANavigationEntry.getNavigationEntry();
    }

    public int iconStringResource() {
        return R.string.icon_link_mdx_resort_reservations;
    }

    public int textResource() {
        return R.string.link_hotel_cta_txt;
    }
}
