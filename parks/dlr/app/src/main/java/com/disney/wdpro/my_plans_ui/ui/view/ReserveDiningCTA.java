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
public class ReserveDiningCTA extends j {
    private final k analyticsHelper;
    private final ReserveDiningCTANavigationEntry reserveDiningCTANavigationEntry;

    public interface ReserveDiningCTANavigationEntry {
        NavigationEntry getNavigationEntry();
    }

    @Inject
    public ReserveDiningCTA(ReserveDiningCTANavigationEntry reserveDiningCTANavigationEntry, k kVar) {
        this.reserveDiningCTANavigationEntry = reserveDiningCTANavigationEntry;
        this.analyticsHelper = kVar;
    }

    public int contentDescriptionResource() {
        return R.string.accessibility_reserve_dining_cta_txt;
    }

    public NavigationEntry getNavigationEntry() {
        this.analyticsHelper.e(MyPlansAnalytics.ACTION_RESERVE_DINING_RESERVATION, new Map.Entry[]{MyPlansAnalytics.LINK_CATEGORY_MY_PLANS});
        return this.reserveDiningCTANavigationEntry.getNavigationEntry();
    }

    public int iconStringResource() {
        return R.string.icon_dining_plan;
    }

    public int textResource() {
        return R.string.reserve_dining_cta_txt;
    }
}
