package com.disney.wdpro.opp.dine.ui.cta;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppAnalyticsHelper;
import com.disney.wdpro.support.views.j;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Singleton
public class MobileOrderCTA extends j {
    private final MobileOrderNavigationEntry mobileOrderNavigationEntry;
    private final OppAnalyticsHelper oppAnalyticsHelper;

    public interface MobileOrderNavigationEntry {
        m getAnalyticsModel();

        NavigationEntry getNavigationEntry();
    }

    @Inject
    public MobileOrderCTA(MobileOrderNavigationEntry mobileOrderNavigationEntry, OppAnalyticsHelper oppAnalyticsHelper) {
        this.mobileOrderNavigationEntry = mobileOrderNavigationEntry;
        this.oppAnalyticsHelper = oppAnalyticsHelper;
    }

    public NavigationEntry getNavigationEntry() {
        this.oppAnalyticsHelper.trackActionFromModel(this.mobileOrderNavigationEntry.getAnalyticsModel());
        return this.mobileOrderNavigationEntry.getNavigationEntry();
    }

    public int iconStringResource() {
        return R.string.icon_mobile_order_food;
    }

    public int textResource() {
        return R.string.opp_order_food;
    }
}
