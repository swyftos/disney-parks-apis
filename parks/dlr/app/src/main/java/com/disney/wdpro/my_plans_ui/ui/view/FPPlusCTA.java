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
public class FPPlusCTA extends j {
    private final k analyticsHelper;
    private final FPPlusCTANavigationEntry fpPlusCTANavigationEntry;

    public interface FPPlusCTANavigationEntry {
        NavigationEntry getNavigationEntry();
    }

    @Inject
    public FPPlusCTA(FPPlusCTANavigationEntry fPPlusCTANavigationEntry, k kVar) {
        this.fpPlusCTANavigationEntry = fPPlusCTANavigationEntry;
        this.analyticsHelper = kVar;
    }

    public int contentDescriptionResource() {
        return R.string.accessibility_fast_pass_plus_cta_txt;
    }

    public NavigationEntry getNavigationEntry() {
        this.analyticsHelper.e(MyPlansAnalytics.ACTION_GET_FP, new Map.Entry[]{MyPlansAnalytics.LINK_CATEGORY_MY_PLANS});
        return this.fpPlusCTANavigationEntry.getNavigationEntry();
    }

    public int iconStringResource() {
        return R.string.icon_fastpass_plus;
    }

    public int textResource() {
        return R.string.fast_pass_plus_cta_txt;
    }
}
